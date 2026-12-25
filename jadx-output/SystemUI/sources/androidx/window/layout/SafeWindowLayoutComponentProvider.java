package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.SafeWindowExtensionsProvider;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.ExtensionsUtil;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.reflection.ReflectionUtils;
import androidx.window.reflection.WindowExtensionsConstants;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SafeWindowLayoutComponentProvider {
    private final ConsumerAdapter consumerAdapter;
    private final ClassLoader loader;
    private final SafeWindowExtensionsProvider safeWindowExtensionsProvider;

    /* renamed from: $r8$lambda$0xhoP646KygiN_J-7fK_3eJLcCg, reason: not valid java name */
    public static boolean m4812$r8$lambda$0xhoP646KygiN_J7fK_3eJLcCg(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) throws NoSuchMethodException, SecurityException {
        Class<?> windowLayoutInfoClass = safeWindowLayoutComponentProvider.getWindowLayoutInfoClass();
        Class[] clsArr = new Class[0];
        Method method = windowLayoutInfoClass.getMethod("getEngagementModeFlags", null);
        Class<?> cls = Integer.TYPE;
        Method method2 = windowLayoutInfoClass.getMethod("hasEngagementModeFlag", cls);
        Class<?> windowLayoutInfoBuilderClass = safeWindowLayoutComponentProvider.getWindowLayoutInfoBuilderClass();
        Method method3 = windowLayoutInfoBuilderClass.getMethod("setEngagementModeFlags", cls);
        Class[] clsArr2 = new Class[0];
        Method method4 = windowLayoutInfoBuilderClass.getMethod("build", null);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        if (reflectionUtils.isPublic$window(method) && reflectionUtils.doesReturn$window(method, Reflection.getOrCreateKotlinClass(cls))) {
            method2.getClass();
            if (reflectionUtils.isPublic$window(method2) && reflectionUtils.doesReturn$window(method2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                method3.getClass();
                if (reflectionUtils.isPublic$window(method3)) {
                    method4.getClass();
                    if (reflectionUtils.isPublic$window(method4) && reflectionUtils.doesReturn$window(method4, windowLayoutInfoClass)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean $r8$lambda$JKL5Cg8Yg1MMdcNbJTk_iZPF6BA(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) throws NoSuchMethodException, SecurityException {
        Class[] clsArr = new Class[0];
        Method method = safeWindowLayoutComponentProvider.safeWindowExtensionsProvider.getWindowExtensionsClass$window().getMethod("getWindowLayoutComponent", null);
        Class<?> windowLayoutComponentClass = safeWindowLayoutComponentProvider.getWindowLayoutComponentClass();
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method) && reflectionUtils.doesReturn$window(method, windowLayoutComponentClass);
    }

    public static boolean $r8$lambda$NQ07xnbEfs0DVtsuhRkVqFZ4lj8(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) throws NoSuchMethodException, SecurityException {
        Class<?> displayFoldFeatureClass = safeWindowLayoutComponentProvider.getDisplayFoldFeatureClass();
        Class[] clsArr = new Class[0];
        Method method = displayFoldFeatureClass.getMethod("getType", null);
        Class<?> cls = Integer.TYPE;
        Method method2 = displayFoldFeatureClass.getMethod("hasProperty", cls);
        Method method3 = displayFoldFeatureClass.getMethod("hasProperties", int[].class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        if (reflectionUtils.isPublic$window(method) && reflectionUtils.doesReturn$window(method, cls)) {
            method2.getClass();
            if (reflectionUtils.isPublic$window(method2)) {
                Class<?> cls2 = Boolean.TYPE;
                if (reflectionUtils.doesReturn$window(method2, cls2)) {
                    method3.getClass();
                    if (reflectionUtils.isPublic$window(method3) && reflectionUtils.doesReturn$window(method3, cls2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: $r8$lambda$WLzAowJQ1OMWwd8abtGC-UG1Jpw, reason: not valid java name */
    public static boolean m4813$r8$lambda$WLzAowJQ1OMWwd8abtGCUG1Jpw(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) throws NoSuchMethodException, SecurityException {
        Class<?> windowLayoutComponentClass = safeWindowLayoutComponentProvider.getWindowLayoutComponentClass();
        Method method = windowLayoutComponentClass.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
        Method method2 = windowLayoutComponentClass.getMethod("removeWindowLayoutInfoListener", Consumer.class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        if (reflectionUtils.isPublic$window(method)) {
            method2.getClass();
            if (reflectionUtils.isPublic$window(method2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean $r8$lambda$cvfqXh2BsPxRt8fYPSyMMjbLILg(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) throws NoSuchMethodException, SecurityException {
        Class[] clsArr = new Class[0];
        Method method = safeWindowLayoutComponentProvider.getSupportedWindowFeaturesClass().getMethod("getDisplayFoldFeatures", null);
        Class cls = (Class) ((ParameterizedType) method.getGenericReturnType()).getActualTypeArguments()[0];
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        return reflectionUtils.isPublic$window(method) && reflectionUtils.doesReturn$window(method, List.class) && Intrinsics.areEqual(cls, safeWindowLayoutComponentProvider.getDisplayFoldFeatureClass());
    }

    /* renamed from: $r8$lambda$hqcleuzhTld9kzjKwf9_k8-iWKM, reason: not valid java name */
    public static boolean m4814$r8$lambda$hqcleuzhTld9kzjKwf9_k8iWKM(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) throws NoSuchMethodException, SecurityException {
        Class<?> clsConsumerClassOrNull$window = safeWindowLayoutComponentProvider.consumerAdapter.consumerClassOrNull$window();
        if (clsConsumerClassOrNull$window != null) {
            Class<?> windowLayoutComponentClass = safeWindowLayoutComponentProvider.getWindowLayoutComponentClass();
            Method method = windowLayoutComponentClass.getMethod("addWindowLayoutInfoListener", Activity.class, clsConsumerClassOrNull$window);
            Method method2 = windowLayoutComponentClass.getMethod("removeWindowLayoutInfoListener", clsConsumerClassOrNull$window);
            ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
            method.getClass();
            if (reflectionUtils.isPublic$window(method)) {
                method2.getClass();
                if (reflectionUtils.isPublic$window(method2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean $r8$lambda$kwIbD_7KdiUgP_TqKJiKQmtdzb0(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) throws NoSuchMethodException, SecurityException {
        Class[] clsArr = new Class[0];
        Method method = safeWindowLayoutComponentProvider.getWindowLayoutComponentClass().getMethod("getSupportedWindowFeatures", null);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method) && reflectionUtils.doesReturn$window(method, safeWindowLayoutComponentProvider.getSupportedWindowFeaturesClass());
    }

    /* renamed from: $r8$lambda$x-y1qSoyuJigxRxA8k9rj7rZK3A, reason: not valid java name */
    public static boolean m4815$r8$lambda$xy1qSoyuJigxRxA8k9rj7rZK3A(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) throws NoSuchMethodException, SecurityException {
        Class<?> foldingFeatureClass = safeWindowLayoutComponentProvider.getFoldingFeatureClass();
        Class[] clsArr = new Class[0];
        Method method = foldingFeatureClass.getMethod("getBounds", null);
        Class[] clsArr2 = new Class[0];
        Method method2 = foldingFeatureClass.getMethod("getType", null);
        Class[] clsArr3 = new Class[0];
        Method method3 = foldingFeatureClass.getMethod("getState", null);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        if (reflectionUtils.doesReturn$window(method, Reflection.getOrCreateKotlinClass(Rect.class)) && reflectionUtils.isPublic$window(method)) {
            method2.getClass();
            Class cls = Integer.TYPE;
            if (reflectionUtils.doesReturn$window(method2, Reflection.getOrCreateKotlinClass(cls)) && reflectionUtils.isPublic$window(method2)) {
                method3.getClass();
                if (reflectionUtils.doesReturn$window(method3, Reflection.getOrCreateKotlinClass(cls)) && reflectionUtils.isPublic$window(method3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public SafeWindowLayoutComponentProvider(ClassLoader classLoader, ConsumerAdapter consumerAdapter) {
        this.loader = classLoader;
        this.consumerAdapter = consumerAdapter;
        this.safeWindowExtensionsProvider = new SafeWindowExtensionsProvider(classLoader);
    }

    private final Class<?> getDisplayFoldFeatureClass() {
        return this.loader.loadClass(WindowExtensionsConstants.DISPLAY_FOLD_FEATURE_CLASS);
    }

    private final Class<?> getFoldingFeatureClass() {
        return this.loader.loadClass(WindowExtensionsConstants.FOLDING_FEATURE_CLASS);
    }

    private final Class<?> getSupportedWindowFeaturesClass() {
        return this.loader.loadClass(WindowExtensionsConstants.SUPPORTED_WINDOW_FEATURES_CLASS);
    }

    private final Class<?> getWindowLayoutComponentClass() {
        return this.loader.loadClass(WindowExtensionsConstants.WINDOW_LAYOUT_COMPONENT_CLASS);
    }

    private final Class<?> getWindowLayoutInfoBuilderClass() {
        return this.loader.loadClass("androidx.window.extensions.layout.WindowLayoutInfo$Builder");
    }

    private final Class<?> getWindowLayoutInfoClass() {
        return this.loader.loadClass(WindowExtensionsConstants.WINDOW_LAYOUT_CLASS);
    }

    public final WindowLayoutComponent getWindowLayoutComponent() {
        int safeVendorApiLevel;
        boolean zHasValidVendorApiLevel6$window = false;
        zHasValidVendorApiLevel6$window = false;
        zHasValidVendorApiLevel6$window = false;
        zHasValidVendorApiLevel6$window = false;
        zHasValidVendorApiLevel6$window = false;
        zHasValidVendorApiLevel6$window = false;
        if (this.safeWindowExtensionsProvider.isWindowExtensionsValid$window()) {
            SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 = new SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0(zHasValidVendorApiLevel6$window ? 1 : 0);
            safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            if (ReflectionUtils.validateReflection$window("WindowExtensions#getWindowLayoutComponent is not valid", safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0)) {
                SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 safeWindowLayoutComponentProvider$$ExternalSyntheticLambda02 = new SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0(1);
                safeWindowLayoutComponentProvider$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                if (ReflectionUtils.validateReflection$window("FoldingFeature class is not valid", safeWindowLayoutComponentProvider$$ExternalSyntheticLambda02) && (safeVendorApiLevel = ExtensionsUtil.INSTANCE.getSafeVendorApiLevel()) >= 1) {
                    if (safeVendorApiLevel == 1) {
                        zHasValidVendorApiLevel6$window = hasValidVendorApiLevel1$window();
                    } else if (safeVendorApiLevel < 5) {
                        zHasValidVendorApiLevel6$window = hasValidVendorApiLevel2$window();
                    } else if (safeVendorApiLevel < 10) {
                        zHasValidVendorApiLevel6$window = hasValidVendorApiLevel6$window();
                    } else if (hasValidVendorApiLevel6$window()) {
                        SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 safeWindowLayoutComponentProvider$$ExternalSyntheticLambda03 = new SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0(6);
                        safeWindowLayoutComponentProvider$$ExternalSyntheticLambda03.f$0 = this;
                        VarHandle.storeStoreFence();
                        if (ReflectionUtils.validateReflection$window("WindowLayoutInfo#engagementMode is not valid", safeWindowLayoutComponentProvider$$ExternalSyntheticLambda03)) {
                            zHasValidVendorApiLevel6$window = true;
                        }
                    }
                }
            }
        }
        if (!zHasValidVendorApiLevel6$window) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean hasValidVendorApiLevel1$window() {
        String str = "WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid";
        SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 = new SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0(5);
        safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return ReflectionUtils.validateReflection$window(str, safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0);
    }

    public final boolean hasValidVendorApiLevel2$window() {
        if (!hasValidVendorApiLevel1$window()) {
            return false;
        }
        String str = "WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid";
        SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 = new SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0(7);
        safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return ReflectionUtils.validateReflection$window(str, safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0);
    }

    public final boolean hasValidVendorApiLevel6$window() {
        if (!hasValidVendorApiLevel2$window()) {
            return false;
        }
        SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 = new SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0(3);
        safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window("DisplayFoldFeature is not valid", safeWindowLayoutComponentProvider$$ExternalSyntheticLambda0)) {
            return false;
        }
        SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 safeWindowLayoutComponentProvider$$ExternalSyntheticLambda02 = new SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0(2);
        safeWindowLayoutComponentProvider$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window("SupportedWindowFeatures is not valid", safeWindowLayoutComponentProvider$$ExternalSyntheticLambda02)) {
            return false;
        }
        SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0 safeWindowLayoutComponentProvider$$ExternalSyntheticLambda03 = new SafeWindowLayoutComponentProvider$$ExternalSyntheticLambda0(4);
        safeWindowLayoutComponentProvider$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        return ReflectionUtils.validateReflection$window("WindowLayoutComponent#getSupportedWindowFeatures is not valid", safeWindowLayoutComponentProvider$$ExternalSyntheticLambda03);
    }
}
