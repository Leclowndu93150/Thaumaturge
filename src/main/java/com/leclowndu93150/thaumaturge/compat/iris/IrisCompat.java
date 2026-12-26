package com.leclowndu93150.thaumaturge.compat.iris;

import com.leclowndu93150.thaumaturge.TTIds;
import java.lang.reflect.Method;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ShaderInstance;
import net.neoforged.fml.ModList;
import org.jspecify.annotations.Nullable;

public final class IrisCompat {
    private static final String IMPLEMENTATION = IrisCompat.class.getName() + "Impl";
    private static final Class<?>[] NO_ARGUMENTS = new Class<?>[0];
    private static final Object[] NO_VALUES = new Object[0];

    private static @Nullable Class<?> implementation;
    private static boolean unavailable;

    private IrisCompat() {}

    public static boolean shadersActive() {
        return invokeBoolean("shadersActive", NO_ARGUMENTS, NO_VALUES);
    }

    public static boolean overridesShaders() {
        return invokeBoolean("overridesShaders", NO_ARGUMENTS, NO_VALUES);
    }

    public static boolean isShadowPass() {
        return invokeBoolean("isShadowPass", NO_ARGUMENTS, NO_VALUES);
    }

    public static boolean isSolidHandPass() {
        return invokeBoolean("isSolidHandPass", NO_ARGUMENTS, NO_VALUES);
    }

    public static ShaderInstance particleTranslucentShader() {
        return invoke("particleTranslucentShader", NO_ARGUMENTS, NO_VALUES, ShaderInstance.class);
    }

    public static boolean isNodeParticleShaderPass(Object shader) {
        return invokeBoolean("isNodeParticleShaderPass", new Class<?>[] {Object.class}, new Object[] {shader});
    }

    public static boolean isNodeTextureBound() {
        return invokeBoolean("isNodeTextureBound", NO_ARGUMENTS, NO_VALUES);
    }

    public static void setParticleAlphaTest(float threshold) {
        invoke("setParticleAlphaTest", new Class<?>[] {float.class}, new Object[] {threshold}, Void.class);
    }

    public static MultiBufferSource entityEffectBuffers(MultiBufferSource buffers) {
        return shadersActive()
                ? invoke(
                        "entityEffectBuffers",
                        new Class<?>[] {MultiBufferSource.class},
                        new Object[] {buffers},
                        MultiBufferSource.class)
                : buffers;
    }

    public static MultiBufferSource blockEntityEffectBuffers(MultiBufferSource buffers) {
        return shadersActive()
                ? invoke(
                        "blockEntityEffectBuffers",
                        new Class<?>[] {MultiBufferSource.class},
                        new Object[] {buffers},
                        MultiBufferSource.class)
                : buffers;
    }

    private static boolean invokeBoolean(String method, Class<?>[] parameterTypes, Object[] arguments) {
        return invoke(method, parameterTypes, arguments, Boolean.class);
    }

    private static <T> T invoke(String method, Class<?>[] parameterTypes, Object[] arguments, Class<T> resultType) {
        Class<?> impl = implementation();
        if (impl == null) {
            return resultType == Boolean.class ? resultType.cast(false) : null;
        }
        try {
            Method target = impl.getMethod(method, parameterTypes);
            Object result = target.invoke(null, arguments);
            return resultType == Void.class ? null : resultType.cast(result);
        } catch (ReflectiveOperationException | LinkageError exception) {
            unavailable = true;
            return resultType == Boolean.class ? resultType.cast(false) : null;
        }
    }

    private static @Nullable Class<?> implementation() {
        if (unavailable || !ModList.get().isLoaded(TTIds.IRIS)) {
            return null;
        }
        if (implementation != null) {
            return implementation;
        }
        try {
            implementation = Class.forName(IMPLEMENTATION);
            return implementation;
        } catch (ClassNotFoundException | LinkageError exception) {
            unavailable = true;
            return null;
        }
    }
}
