package androidx.window.embedding;

import android.app.Activity;
import android.os.IBinder;
import androidx.window.SafeWindowExtensionsProvider;
import androidx.window.WindowSdkExtensions;
import androidx.window.core.ConsumerAdapter;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.core.util.function.Function;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.embedding.SplitInfo;
import androidx.window.reflection.ReflectionUtils;
import androidx.window.reflection.WindowExtensionsConstants;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SafeActivityEmbeddingComponentProvider {
    private final ConsumerAdapter consumerAdapter;
    private final ClassLoader loader;
    private final SafeWindowExtensionsProvider safeWindowExtensionsProvider;
    private final WindowExtensions windowExtensions;

    public static boolean $r8$lambda$5Q10L1TQ3Lj4N_BnoW7Bon6H4V0(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("isActivityEmbedded", Activity.class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method) && reflectionUtils.doesReturn$window(method, Boolean.TYPE);
    }

    /* renamed from: $r8$lambda$Cjk1dS4OxDwCDcxb5KZDAREJ-nw, reason: not valid java name */
    public static boolean m4809$r8$lambda$Cjk1dS4OxDwCDcxb5KZDAREJnw(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Class[] clsArr = new Class[0];
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("invalidateTopVisibleSplitAttributes", null);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    public static boolean $r8$lambda$GqVubqbTA3KRhYHmacYglt_yTCw(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("setSplitInfoCallback", Consumer.class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    public static boolean $r8$lambda$HihvsFlouJ1RwrFWPt9Iyp9U3rY(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Class[] clsArr = new Class[0];
        Method method = safeActivityEmbeddingComponentProvider.safeWindowExtensionsProvider.getWindowExtensionsClass$window().getMethod("getActivityEmbeddingComponent", null);
        Class<?> activityEmbeddingComponentClass = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass();
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method) && reflectionUtils.doesReturn$window(method, activityEmbeddingComponentClass);
    }

    public static boolean $r8$lambda$KIr34hllT13ctEWlVEP9U9Xk85g(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("setEmbeddedActivityWindowInfoCallback", Executor.class, Consumer.class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    public static boolean $r8$lambda$QQGtKb015i1jQGrLiwI65i0d4z8(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("setSplitAttributesCalculator", Function.class);
        Class[] clsArr = new Class[0];
        Method method2 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("clearSplitAttributesCalculator", null);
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

    public static boolean $r8$lambda$R5gyVWfwqC85xI1qYxewLLrj1ck(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Class[] clsArr = new Class[0];
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("clearEmbeddedActivityWindowInfoCallback", null);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    /* renamed from: $r8$lambda$WKlX3Yi-2Pxmt7g0e4MBBgVUOZY, reason: not valid java name */
    public static boolean m4810$r8$lambda$WKlX3Yi2Pxmt7g0e4MBBgVUOZY(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("updateSplitAttributes", IBinder.class, androidx.window.extensions.embedding.SplitAttributes.class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    public static boolean $r8$lambda$WQlQrFrHfhwQyDY55uPwqTmD5fs(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Class[] clsArr = new Class[0];
        Method method = androidx.window.extensions.embedding.SplitPinRule.class.getMethod("isSticky", null);
        Class<?> activityEmbeddingComponentClass = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass();
        Class<?> cls = Integer.TYPE;
        Method method2 = activityEmbeddingComponentClass.getMethod("pinTopActivityStack", cls, androidx.window.extensions.embedding.SplitPinRule.class);
        Method method3 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("unpinTopActivityStack", cls);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        if (reflectionUtils.isPublic$window(method)) {
            Class<?> cls2 = Boolean.TYPE;
            if (reflectionUtils.doesReturn$window(method, cls2)) {
                method2.getClass();
                if (reflectionUtils.isPublic$window(method2) && reflectionUtils.doesReturn$window(method2, cls2)) {
                    method3.getClass();
                    if (reflectionUtils.isPublic$window(method3)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean $r8$lambda$Xjcg9mN3ogCt9MfAlhJW6y5Rn8c(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("registerActivityStackCallback", Executor.class, Consumer.class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    /* renamed from: $r8$lambda$YXpGw8-aXH19bBM0Zf7-fdgyomA, reason: not valid java name */
    public static boolean m4811$r8$lambda$YXpGw8aXH19bBM0Zf7fdgyomA(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Class<?> clsConsumerClassOrNull$window = safeActivityEmbeddingComponentProvider.consumerAdapter.consumerClassOrNull$window();
        if (clsConsumerClassOrNull$window == null) {
            return false;
        }
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("setSplitInfoCallback", clsConsumerClassOrNull$window);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    public static boolean $r8$lambda$cfipD90Pgu75j7SGnCHu3XKDiKg(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("setEmbeddingRules", Set.class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    public static boolean $r8$lambda$cicH5LyTxpHK43GCcsMPKIdz03E(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Class[] clsArr = new Class[0];
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("clearSplitInfoCallback", null);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    public static boolean $r8$lambda$iQ4vGqdnMoFpdMkBvwP1VFtw2sw(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("unregisterActivityStackCallback", Consumer.class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    public static boolean $r8$lambda$x7Uu4sTeKJpp9iNVRpdbvh47oY0(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("getEmbeddedActivityWindowInfo", Activity.class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method) && reflectionUtils.doesReturn$window(method, androidx.window.extensions.embedding.EmbeddedActivityWindowInfo.class);
    }

    public static boolean $r8$lambda$yyvjqAXkIUkUBAIksMu3jLypWdM(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws NoSuchMethodException, SecurityException {
        Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("updateSplitAttributes", SplitInfo.Token.class, androidx.window.extensions.embedding.SplitAttributes.class);
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        method.getClass();
        return reflectionUtils.isPublic$window(method);
    }

    public SafeActivityEmbeddingComponentProvider(ClassLoader classLoader, ConsumerAdapter consumerAdapter, WindowExtensions windowExtensions) {
        this.loader = classLoader;
        this.consumerAdapter = consumerAdapter;
        this.windowExtensions = windowExtensions;
        this.safeWindowExtensionsProvider = new SafeWindowExtensionsProvider(classLoader);
    }

    private final Class<?> getActivityEmbeddingComponentClass() {
        return this.loader.loadClass(WindowExtensionsConstants.ACTIVITY_EMBEDDING_COMPONENT_CLASS);
    }

    public final ActivityEmbeddingComponent getActivityEmbeddingComponent() {
        boolean zHasValidVendorApiLevel7$window = false;
        if (this.safeWindowExtensionsProvider.isWindowExtensionsValid$window()) {
            SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(13);
            safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            if (ReflectionUtils.validateReflection$window("WindowExtensions#getActivityEmbeddingComponent is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2)) {
                int extensionVersion = WindowSdkExtensions.Companion.getInstance().getExtensionVersion();
                if (extensionVersion == 1) {
                    zHasValidVendorApiLevel7$window = hasValidVendorApiLevel1$window();
                } else if (extensionVersion == 2) {
                    zHasValidVendorApiLevel7$window = hasValidVendorApiLevel2$window();
                } else if (3 <= extensionVersion && extensionVersion < 5) {
                    zHasValidVendorApiLevel7$window = hasValidVendorApiLevel3$window();
                } else if (extensionVersion == 5) {
                    zHasValidVendorApiLevel7$window = hasValidVendorApiLevel5$window();
                } else if (extensionVersion == 6) {
                    zHasValidVendorApiLevel7$window = hasValidVendorApiLevel6$window();
                } else if (extensionVersion == 7) {
                    zHasValidVendorApiLevel7$window = hasValidVendorApiLevel7$window();
                } else if (8 <= extensionVersion && extensionVersion <= Integer.MAX_VALUE) {
                    zHasValidVendorApiLevel7$window = hasValidVendorApiLevel7$window();
                }
            }
        }
        if (!zHasValidVendorApiLevel7$window) {
            return null;
        }
        try {
            return this.windowExtensions.getActivityEmbeddingComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean hasValidVendorApiLevel1$window() {
        int i = 10;
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(i);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        int i2 = 0;
        if (ReflectionUtils.validateReflection$window("ActivityEmbeddingComponent#setEmbeddingRules is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2)) {
            SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(7);
            safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22.f$0 = this;
            VarHandle.storeStoreFence();
            if (ReflectionUtils.validateReflection$window("ActivityEmbeddingComponent#isActivityEmbedded is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22)) {
                int i3 = 8;
                SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(i3);
                safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23.f$0 = this;
                VarHandle.storeStoreFence();
                if (ReflectionUtils.validateReflection$window("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23) && ReflectionUtils.validateReflection$window("SplitRule#getSplitRatio is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(22))) {
                    int i4 = 1;
                    if (ReflectionUtils.validateReflection$window("SplitRule#getLayoutDirection is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(i4)) && ReflectionUtils.validateReflection$window("Class ActivityRule is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(i3)) && ReflectionUtils.validateReflection$window("Class ActivityRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(14)) && ReflectionUtils.validateReflection$window("Class SplitInfo is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(i)) && ReflectionUtils.validateReflection$window("Class SplitPairRule is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(4)) && ReflectionUtils.validateReflection$window("Class SplitPairRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(i4)) && ReflectionUtils.validateReflection$window("Class SplitPlaceholderRule is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(i2)) && ReflectionUtils.validateReflection$window("Class SplitPlaceholderRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(6))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean hasValidVendorApiLevel2$window() {
        int i = 0;
        if (hasValidVendorApiLevel1$window()) {
            SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(9);
            safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            if (ReflectionUtils.validateReflection$window("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2)) {
                int i2 = 5;
                SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(i2);
                safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22.f$0 = this;
                VarHandle.storeStoreFence();
                if (ReflectionUtils.validateReflection$window("ActivityEmbeddingComponent#clearSplitInfoCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22)) {
                    int i3 = 11;
                    SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(i3);
                    safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23.f$0 = this;
                    VarHandle.storeStoreFence();
                    if (ReflectionUtils.validateReflection$window("ActivityEmbeddingComponent#setSplitAttributesCalculator is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23) && ReflectionUtils.validateReflection$window("SplitInfo#getSplitAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(i2)) && ReflectionUtils.validateReflection$window("SplitPlaceholderRule#getFinishPrimaryWithPlaceholder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(i2)) && ReflectionUtils.validateReflection$window("SplitRule#getDefaultSplitAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(23)) && ReflectionUtils.validateReflection$window("Class ActivityRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(24)) && ReflectionUtils.validateReflection$window("Class EmbeddingRule is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(3)) && ReflectionUtils.validateReflection$window("Class SplitAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(20)) && ReflectionUtils.validateReflection$window("Class SplitAttributesCalculatorParams is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(i3)) && ReflectionUtils.validateReflection$window("Class SplitAttributes.SplitType is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(21)) && ReflectionUtils.validateReflection$window("Class SplitPairRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(i)) && ReflectionUtils.validateReflection$window("Class SplitPlaceholderRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(28))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean hasValidVendorApiLevel3$window() {
        int i = 0;
        if (hasValidVendorApiLevel2$window()) {
            SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(6);
            safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            if (ReflectionUtils.validateReflection$window("#invalidateTopVisibleSplitAttributes is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2)) {
                SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(i);
                safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22.f$0 = this;
                VarHandle.storeStoreFence();
                if (ReflectionUtils.validateReflection$window("#updateSplitAttributes is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22) && ReflectionUtils.validateReflection$window("SplitInfo#getToken is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(4))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean hasValidVendorApiLevel5$window() {
        if (!hasValidVendorApiLevel3$window() || !ReflectionUtils.validateReflection$window("ActivityStack#getActivityToken is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(25))) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(14);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window("registerActivityStackCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2)) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(15);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window("unregisterActivityStackCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22)) {
            return false;
        }
        int i = 2;
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(i);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window("#pin(unPin)TopActivityStack is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23)) {
            return false;
        }
        int i2 = 12;
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda24 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(i2);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        return ReflectionUtils.validateReflection$window("updateSplitAttributes is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda24) && ReflectionUtils.validateReflection$window("SplitInfo#getSplitInfoToken is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(i)) && ReflectionUtils.validateReflection$window("Class AnimationBackground is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(18)) && ReflectionUtils.validateReflection$window("Class ActivityStack.Token is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(6)) && ReflectionUtils.validateReflection$window("Class WindowAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(i2)) && ReflectionUtils.validateReflection$window("SplitInfo.Token is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(13));
    }

    public final boolean hasValidVendorApiLevel6$window() {
        if (!hasValidVendorApiLevel5$window()) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(4);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window("ActivityEmbeddingComponent#getEmbeddedActivityWindowInfo is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2)) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(1);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window("ActivityEmbeddingComponent#setEmbeddedActivityWindowInfoCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda22)) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda2(3);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        return ReflectionUtils.validateReflection$window("ActivityEmbeddingComponent#clearEmbeddedActivityWindowInfoCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda23) && ReflectionUtils.validateReflection$window("SplitAttributes#getDividerAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(29)) && ReflectionUtils.validateReflection$window("SplitAttributes#setDividerAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(16)) && ReflectionUtils.validateReflection$window("Class EmbeddedActivityWindowInfo is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(27)) && ReflectionUtils.validateReflection$window("Class DividerAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(2)) && ReflectionUtils.validateReflection$window("Class DividerAttributes.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(15));
    }

    public final boolean hasValidVendorApiLevel7$window() {
        return hasValidVendorApiLevel6$window() && ReflectionUtils.validateReflection$window("SplitAttributes#getAnimationParams is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(7)) && ReflectionUtils.validateReflection$window("SplitAttributes#setAnimationParams is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(3)) && ReflectionUtils.validateReflection$window("DividerAttributes#isDraggingToFullscreenAllowed is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(26)) && ReflectionUtils.validateReflection$window("DividerAttributes.Builder#setDraggingToFullscreenAllowed is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(9)) && ReflectionUtils.validateReflection$window("Class AnimationParams is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(19)) && ReflectionUtils.validateReflection$window("Class AnimationParams.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda0(17));
    }
}
