package androidx.window;

import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.reflection.ReflectionUtils;
import androidx.window.reflection.WindowExtensionsConstants;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SafeWindowExtensionsProvider {
    private final ClassLoader loader;

    /* renamed from: $r8$lambda$Y7XkopevcJR3-CgF4t40u1o9YO4, reason: not valid java name */
    public static boolean m4804$r8$lambda$Y7XkopevcJR3CgF4t40u1o9YO4(SafeWindowExtensionsProvider safeWindowExtensionsProvider) throws NoSuchMethodException, SecurityException {
        Class[] clsArr = new Class[0];
        Method declaredMethod = safeWindowExtensionsProvider.getWindowExtensionsProviderClass().getDeclaredMethod("getWindowExtensions", null);
        Class<?> windowExtensionsClass$window = safeWindowExtensionsProvider.getWindowExtensionsClass$window();
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        declaredMethod.getClass();
        return reflectionUtils.doesReturn$window(declaredMethod, windowExtensionsClass$window) && reflectionUtils.isPublic$window(declaredMethod);
    }

    public SafeWindowExtensionsProvider(ClassLoader classLoader) {
        this.loader = classLoader;
    }

    private final Class<?> getWindowExtensionsProviderClass() {
        return this.loader.loadClass(WindowExtensionsConstants.WINDOW_EXTENSIONS_PROVIDER_CLASS);
    }

    public final WindowExtensions getWindowExtensions() {
        try {
            ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
            SafeWindowExtensionsProvider$$ExternalSyntheticLambda0 safeWindowExtensionsProvider$$ExternalSyntheticLambda0 = new SafeWindowExtensionsProvider$$ExternalSyntheticLambda0(0);
            safeWindowExtensionsProvider$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            if (reflectionUtils.checkIsPresent$window(safeWindowExtensionsProvider$$ExternalSyntheticLambda0) && isWindowExtensionsValid$window()) {
                return WindowExtensionsProvider.getWindowExtensions();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Class<?> getWindowExtensionsClass$window() {
        return this.loader.loadClass(WindowExtensionsConstants.WINDOW_EXTENSIONS_CLASS);
    }

    public final boolean isWindowExtensionsValid$window() {
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        SafeWindowExtensionsProvider$$ExternalSyntheticLambda0 safeWindowExtensionsProvider$$ExternalSyntheticLambda0 = new SafeWindowExtensionsProvider$$ExternalSyntheticLambda0(0);
        safeWindowExtensionsProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (reflectionUtils.checkIsPresent$window(safeWindowExtensionsProvider$$ExternalSyntheticLambda0)) {
            SafeWindowExtensionsProvider$$ExternalSyntheticLambda0 safeWindowExtensionsProvider$$ExternalSyntheticLambda02 = new SafeWindowExtensionsProvider$$ExternalSyntheticLambda0(1);
            safeWindowExtensionsProvider$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            if (ReflectionUtils.validateReflection$window("WindowExtensionsProvider#getWindowExtensions is not valid", safeWindowExtensionsProvider$$ExternalSyntheticLambda02)) {
                return true;
            }
        }
        return false;
    }
}
