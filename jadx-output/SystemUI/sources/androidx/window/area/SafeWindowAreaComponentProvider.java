package androidx.window.area;

import androidx.window.SafeWindowExtensionsProvider;
import androidx.window.area.reflectionguard.WindowAreaComponentValidator;
import androidx.window.core.ExtensionsUtil;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.area.WindowAreaComponent;
import androidx.window.reflection.ReflectionUtils;
import androidx.window.reflection.WindowExtensionsConstants;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SafeWindowAreaComponentProvider {
    private final ClassLoader loader;
    private final WindowExtensions windowExtensions;

    public static boolean $r8$lambda$hHAFXi5E0P336uG0h13Jz7fHMQY(Object obj, SafeWindowAreaComponentProvider safeWindowAreaComponentProvider) throws NoSuchMethodException, SecurityException {
        Class[] clsArr = new Class[0];
        Method method = obj.getClass().getMethod("getWindowAreaComponent", null);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method) && reflectionUtils.doesReturn$window(method, safeWindowAreaComponentProvider.getWindowAreaComponentClass());
    }

    public SafeWindowAreaComponentProvider(ClassLoader classLoader) {
        this.loader = classLoader;
        this.windowExtensions = new SafeWindowExtensionsProvider(classLoader).getWindowExtensions();
    }

    private final Class<?> getExtensionWindowAreaPresentationClass() {
        return this.loader.loadClass(WindowExtensionsConstants.EXTENSION_WINDOW_AREA_PRESENTATION_CLASS);
    }

    private final Class<?> getExtensionWindowAreaStatusClass() {
        return this.loader.loadClass(WindowExtensionsConstants.EXTENSION_WINDOW_AREA_STATUS_CLASS);
    }

    private final Class<?> getWindowAreaComponentClass() {
        return this.loader.loadClass(WindowExtensionsConstants.WINDOW_AREA_COMPONENT_CLASS);
    }

    public final WindowAreaComponent getWindowAreaComponent() {
        try {
            WindowExtensions windowExtensions = this.windowExtensions;
            if (windowExtensions != null) {
                SafeWindowAreaComponentProvider$$ExternalSyntheticLambda0 safeWindowAreaComponentProvider$$ExternalSyntheticLambda0 = new SafeWindowAreaComponentProvider$$ExternalSyntheticLambda0();
                safeWindowAreaComponentProvider$$ExternalSyntheticLambda0.f$0 = windowExtensions;
                safeWindowAreaComponentProvider$$ExternalSyntheticLambda0.f$1 = this;
                VarHandle.storeStoreFence();
                if (ReflectionUtils.validateReflection$window("WindowExtensions#getWindowAreaComponent is not valid", safeWindowAreaComponentProvider$$ExternalSyntheticLambda0)) {
                    WindowAreaComponentValidator windowAreaComponentValidator = WindowAreaComponentValidator.INSTANCE;
                    Class<?> windowAreaComponentClass = getWindowAreaComponentClass();
                    ExtensionsUtil extensionsUtil = ExtensionsUtil.INSTANCE;
                    if (windowAreaComponentValidator.isWindowAreaComponentValid$window(windowAreaComponentClass, extensionsUtil.getSafeVendorApiLevel()) && windowAreaComponentValidator.isExtensionWindowAreaStatusValid$window(getExtensionWindowAreaStatusClass(), extensionsUtil.getSafeVendorApiLevel()) && windowAreaComponentValidator.isExtensionWindowAreaPresentationValid$window(getExtensionWindowAreaPresentationClass(), extensionsUtil.getSafeVendorApiLevel())) {
                        return this.windowExtensions.getWindowAreaComponent();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
