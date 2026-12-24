package com.leclowndu93150.thaumaturge.content.golem.ai;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.server.level.ServerLevel;

final class GolemPathSearchBudget {
    private static final int SEARCHES_PER_TICK = 2;
    private static final int WAIT_TIMEOUT_TICKS = 20;
    private static final long MAX_WORK_NANOS = 4_000_000L;
    private static final long MAX_GOLEM_WORK_NANOS = 2_000_000L;
    private static final Map<ServerLevel, Usage> USE = new WeakHashMap<>();

    private GolemPathSearchBudget() {}

    static boolean tryAcquire(ServerLevel level, UUID requester) {
        long tick = level.getGameTime();
        Usage usage = USE.computeIfAbsent(level, ignored -> new Usage());
        usage.advance(tick);

        if (usage.granted.containsKey(requester)) return true;
        UUID oldestWaiting = usage.waiting.isEmpty()
                ? null
                : usage.waiting.keySet().iterator().next();
        boolean reservedForAnother = oldestWaiting != null && !oldestWaiting.equals(requester);
        int availableSlots = reservedForAnother ? SEARCHES_PER_TICK - 1 : SEARCHES_PER_TICK;
        if (usage.count >= availableSlots || usage.workNanos >= MAX_WORK_NANOS) {
            usage.waiting.put(requester, tick);
            usage.deferredThisTick.put(requester, tick);
            return false;
        }
        usage.count++;
        usage.granted.put(requester, tick);
        usage.waiting.remove(requester);
        usage.deferredThisTick.remove(requester);
        return true;
    }

    static void markDeferred(ServerLevel level, UUID requester) {
        Usage usage = USE.computeIfAbsent(level, ignored -> new Usage());
        usage.advance(level.getGameTime());
        usage.deferredThisTick.put(requester, usage.tick);
    }

    static long availableNanos(ServerLevel level) {
        Usage usage = USE.computeIfAbsent(level, ignored -> new Usage());
        usage.advance(level.getGameTime());
        long perGolem = usage.waiting.isEmpty() ? MAX_WORK_NANOS : MAX_GOLEM_WORK_NANOS;
        return Math.max(0L, Math.min(perGolem, MAX_WORK_NANOS - usage.workNanos));
    }

    static void recordWork(ServerLevel level, long nanos) {
        Usage usage = USE.get(level);
        if (usage != null) usage.workNanos += Math.max(0L, nanos);
    }

    static boolean wasDeferred(ServerLevel level, UUID requester) {
        Usage usage = USE.get(level);
        return usage != null
                && usage.tick == level.getGameTime()
                && usage.deferredThisTick.getOrDefault(requester, Long.MIN_VALUE) == usage.tick;
    }

    private static final class Usage {
        long tick = Long.MIN_VALUE;
        int count;
        long workNanos;
        final Map<UUID, Long> granted = new HashMap<>();
        final Map<UUID, Long> waiting = new LinkedHashMap<>();
        final Map<UUID, Long> deferredThisTick = new HashMap<>();

        void advance(long now) {
            if (tick == now) return;
            tick = now;
            count = 0;
            workNanos = 0;
            granted.clear();
            deferredThisTick.clear();
            Iterator<Map.Entry<UUID, Long>> entries = waiting.entrySet().iterator();
            while (entries.hasNext()) {
                if (now - entries.next().getValue() > WAIT_TIMEOUT_TICKS) entries.remove();
            }
        }
    }
}
