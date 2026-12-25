package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.core.util.Consumer;
import androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda0;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.WindowSdkExtensions;
import androidx.window.core.BuildConfig;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.VerificationMode;
import androidx.window.embedding.EmbeddingInterfaceCompat;
import androidx.window.embedding.SplitAttributes;
import androidx.window.embedding.SplitController;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmbeddingCompat implements EmbeddingInterfaceCompat {
    public static final Companion Companion = new Companion(0);
    private static final String TAG = "EmbeddingCompat";
    private final ActivityWindowInfoCallbackController activityWindowInfoCallbackController;
    private final EmbeddingAdapter adapter;
    private final Context applicationContext;
    private final ConsumerAdapter consumerAdapter;
    private final ActivityEmbeddingComponent embeddingExtension;
    public boolean isCustomSplitAttributeCalculatorSet;
    private final OverlayControllerImpl overlayController;
    private final WindowSdkExtensions windowSdkExtensions = WindowSdkExtensions.Companion.getInstance();

    public static androidx.window.extensions.embedding.SplitAttributes $r8$lambda$F0odf3MmKNuaukP6p9Y9sg3cZvc(EmbeddingCompat embeddingCompat, androidx.window.extensions.embedding.SplitAttributesCalculatorParams splitAttributesCalculatorParams) {
        boolean zAreDefaultConstraintsSatisfied = splitAttributesCalculatorParams.areDefaultConstraintsSatisfied();
        EmbeddingAdapter embeddingAdapter = embeddingCompat.adapter;
        return zAreDefaultConstraintsSatisfied ? embeddingAdapter.translateSplitAttributes(embeddingAdapter.translate$window(splitAttributesCalculatorParams.getDefaultSplitAttributes())) : embeddingAdapter.translateSplitAttributes(new SplitAttributes.Builder().setSplitType(SplitAttributes.SplitType.SPLIT_TYPE_EXPAND).build());
    }

    /* renamed from: $r8$lambda$M-luIKT7CcVvJI4JUKPl7UCUCBQ, reason: not valid java name */
    public static Unit m4807$r8$lambda$MluIKT7CcVvJI4JUKPl7UCUCBQ(EmbeddingInterfaceCompat.EmbeddingCallbackInterface embeddingCallbackInterface, EmbeddingCompat embeddingCompat, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof androidx.window.extensions.embedding.SplitInfo) {
                arrayList.add(obj);
            }
        }
        embeddingCallbackInterface.onSplitInfoChanged(embeddingCompat.adapter.translate(arrayList));
        return Unit.INSTANCE;
    }

    public EmbeddingCompat(ActivityEmbeddingComponent activityEmbeddingComponent, EmbeddingAdapter embeddingAdapter, ConsumerAdapter consumerAdapter, Context context, OverlayControllerImpl overlayControllerImpl, ActivityWindowInfoCallbackController activityWindowInfoCallbackController) {
        this.embeddingExtension = activityEmbeddingComponent;
        this.adapter = embeddingAdapter;
        this.consumerAdapter = consumerAdapter;
        this.applicationContext = context;
        this.overlayController = overlayControllerImpl;
        this.activityWindowInfoCallbackController = activityWindowInfoCallbackController;
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public void addEmbeddedActivityWindowInfoCallbackForActivity(Activity activity, Consumer consumer) {
        ActivityWindowInfoCallbackController activityWindowInfoCallbackController = this.activityWindowInfoCallbackController;
        if (activityWindowInfoCallbackController != null) {
            activityWindowInfoCallbackController.addCallback(activity, consumer);
        } else {
            Log.w(TAG, "EmbeddedActivityWindowInfo is not supported on device less than version 6");
        }
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public void addOverlayInfoCallback(String str, Executor executor, Consumer consumer) {
        OverlayControllerImpl overlayControllerImpl = this.overlayController;
        if (overlayControllerImpl != null) {
            overlayControllerImpl.addOverlayInfoCallback(str, executor, consumer);
        } else {
            Log.w(TAG, "overlayInfo is not supported on device less than version 5");
            consumer.accept(new OverlayInfo(str, null, null));
        }
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public void finishActivityStacks(Set<ActivityStack> set) {
        this.windowSdkExtensions.requireExtensionVersion$window(5);
        ActivityEmbeddingComponent activityEmbeddingComponent = this.embeddingExtension;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((ActivityStack) it.next()).getToken$window());
        }
        activityEmbeddingComponent.finishActivityStacksWithTokens(linkedHashSet);
    }

    public final OverlayControllerImpl getOverlayController$window() {
        return this.overlayController;
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    public boolean isActivityEmbedded(Activity activity) {
        return this.embeddingExtension.isActivityEmbedded(activity);
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public boolean pinTopActivityStack(int i, SplitPinRule splitPinRule) {
        this.windowSdkExtensions.requireExtensionVersion$window(5);
        return this.embeddingExtension.pinTopActivityStack(i, this.adapter.translateSplitPinRule(this.applicationContext, splitPinRule));
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public void removeEmbeddedActivityWindowInfoCallbackForActivity(Consumer consumer) {
        ActivityWindowInfoCallbackController activityWindowInfoCallbackController = this.activityWindowInfoCallbackController;
        if (activityWindowInfoCallbackController != null) {
            activityWindowInfoCallbackController.removeCallback(consumer);
        }
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public void removeOverlayInfoCallback(Consumer consumer) {
        OverlayControllerImpl overlayControllerImpl = this.overlayController;
        if (overlayControllerImpl != null) {
            overlayControllerImpl.removeOverlayInfoCallback(consumer);
        }
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    public void setEmbeddingCallback(EmbeddingInterfaceCompat.EmbeddingCallbackInterface embeddingCallbackInterface) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int extensionVersion = this.windowSdkExtensions.getExtensionVersion();
        if (extensionVersion == 1) {
            ConsumerAdapter consumerAdapter = this.consumerAdapter;
            ActivityEmbeddingComponent activityEmbeddingComponent = this.embeddingExtension;
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
            EmbeddingCompat$$ExternalSyntheticLambda0 embeddingCompat$$ExternalSyntheticLambda0 = new EmbeddingCompat$$ExternalSyntheticLambda0();
            embeddingCompat$$ExternalSyntheticLambda0.f$0 = embeddingCallbackInterface;
            embeddingCompat$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            consumerAdapter.addConsumer(activityEmbeddingComponent, orCreateKotlinClass, "setSplitInfoCallback", embeddingCompat$$ExternalSyntheticLambda0);
            return;
        }
        if (2 <= extensionVersion && extensionVersion < 5) {
            EmbeddingCompat$$ExternalSyntheticLambda2 embeddingCompat$$ExternalSyntheticLambda2 = new EmbeddingCompat$$ExternalSyntheticLambda2();
            embeddingCompat$$ExternalSyntheticLambda2.f$0 = embeddingCallbackInterface;
            embeddingCompat$$ExternalSyntheticLambda2.f$1 = this;
            VarHandle.storeStoreFence();
            this.embeddingExtension.setSplitInfoCallback(embeddingCompat$$ExternalSyntheticLambda2);
            return;
        }
        if (5 > extensionVersion || extensionVersion > Integer.MAX_VALUE) {
            return;
        }
        EmbeddingCompat$$ExternalSyntheticLambda2 embeddingCompat$$ExternalSyntheticLambda22 = new EmbeddingCompat$$ExternalSyntheticLambda2();
        embeddingCompat$$ExternalSyntheticLambda22.f$0 = embeddingCallbackInterface;
        embeddingCompat$$ExternalSyntheticLambda22.f$1 = this;
        VarHandle.storeStoreFence();
        this.embeddingExtension.setSplitInfoCallback(embeddingCompat$$ExternalSyntheticLambda22);
        this.embeddingExtension.registerActivityStackCallback(new ProfileInstaller$$ExternalSyntheticLambda0(), new ActivityStackConsumer(embeddingCallbackInterface, this.adapter));
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public void setEmbeddingConfiguration(EmbeddingConfiguration embeddingConfiguration) {
        this.windowSdkExtensions.requireExtensionVersion$window(5);
        this.adapter.setEmbeddingConfiguration(embeddingConfiguration);
        if (this.windowSdkExtensions.getExtensionVersion() >= 5 && !this.isCustomSplitAttributeCalculatorSet && this.adapter.getEmbeddingConfiguration() != null) {
            ActivityEmbeddingComponent activityEmbeddingComponent = this.embeddingExtension;
            EmbeddingCompat$$ExternalSyntheticLambda1 embeddingCompat$$ExternalSyntheticLambda1 = new EmbeddingCompat$$ExternalSyntheticLambda1();
            embeddingCompat$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            activityEmbeddingComponent.setSplitAttributesCalculator(embeddingCompat$$ExternalSyntheticLambda1);
        }
        if (this.windowSdkExtensions.getExtensionVersion() >= 8) {
            this.embeddingExtension.setAutoSaveEmbeddingState(embeddingConfiguration.isAutoSaveEmbeddingState);
        }
        this.embeddingExtension.invalidateTopVisibleSplitAttributes();
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public Bundle setLaunchingActivityStack(Bundle bundle, ActivityStack activityStack) {
        this.windowSdkExtensions.requireExtensionVersion$window(5);
        ActivityEmbeddingOptionsImpl.INSTANCE.setActivityStackToken$window(bundle, activityStack.getToken$window());
        return bundle;
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public void setOverlayAttributesCalculator(Function1 function1) {
        this.windowSdkExtensions.requireExtensionVersion$window(8);
        OverlayControllerImpl overlayControllerImpl = this.overlayController;
        overlayControllerImpl.getClass();
        overlayControllerImpl.setOverlayAttributesCalculator$window(function1);
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public Bundle setOverlayCreateParams(Bundle bundle, OverlayCreateParams overlayCreateParams) {
        ActivityEmbeddingOptionsImpl.INSTANCE.setOverlayCreateParams$window(bundle, overlayCreateParams);
        return bundle;
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    public void setRules(Set<? extends EmbeddingRule> set) throws NoSuchMethodException, SecurityException {
        Iterator<? extends EmbeddingRule> it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (it.next() instanceof SplitRule) {
                if (!Intrinsics.areEqual(SplitController.Companion.getInstance(this.applicationContext).getSplitSupportStatus(), SplitController.SplitSupportStatus.SPLIT_AVAILABLE)) {
                    if (BuildConfig.INSTANCE.getVerificationMode() == VerificationMode.LOG) {
                        Log.w(TAG, "Cannot set SplitRule because ActivityEmbedding Split is not supported or PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED is not set.");
                        return;
                    }
                    return;
                }
            }
        }
        this.embeddingExtension.setEmbeddingRules(this.adapter.translate(this.applicationContext, set));
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public void setSplitAttributesCalculator(Function1 function1) {
        this.windowSdkExtensions.requireExtensionVersion$window(2);
        this.embeddingExtension.setSplitAttributesCalculator(this.adapter.translateSplitAttributesCalculator(function1));
        this.isCustomSplitAttributeCalculatorSet = true;
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public void updateOverlayAttributes(String str, OverlayAttributes overlayAttributes) {
        this.windowSdkExtensions.requireExtensionVersion$window(8);
        OverlayControllerImpl overlayControllerImpl = this.overlayController;
        overlayControllerImpl.getClass();
        overlayControllerImpl.updateOverlayAttributes$window(str, overlayAttributes);
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    @RequiresWindowSdkExtension
    public void updateSplitAttributes(SplitInfo splitInfo, SplitAttributes splitAttributes) {
        this.windowSdkExtensions.requireExtensionVersion$window(3);
        int extensionVersion = this.windowSdkExtensions.getExtensionVersion();
        ActivityEmbeddingComponent activityEmbeddingComponent = this.embeddingExtension;
        if (extensionVersion >= 5) {
            activityEmbeddingComponent.updateSplitAttributes(splitInfo.getToken$window(), this.adapter.translateSplitAttributes(splitAttributes));
        } else {
            activityEmbeddingComponent.updateSplitAttributes(splitInfo.getBinder$window(), this.adapter.translateSplitAttributes(splitAttributes));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public static boolean isEmbeddingAvailable() {
            try {
                ClassLoader classLoader = EmbeddingCompat.class.getClassLoader();
                if (classLoader != null) {
                    return new SafeActivityEmbeddingComponentProvider(classLoader, new ConsumerAdapter(classLoader), WindowExtensionsProvider.getWindowExtensions()).getActivityEmbeddingComponent() != null;
                }
                return false;
            } catch (NoClassDefFoundError unused) {
                Log.d(EmbeddingCompat.TAG, "Embedding extension version not found");
                return false;
            } catch (UnsupportedOperationException unused2) {
                Log.d(EmbeddingCompat.TAG, "Stub Extension");
                return false;
            }
        }

        public final ActivityEmbeddingComponent embeddingComponent() {
            ActivityEmbeddingComponent activityEmbeddingComponent;
            if (!isEmbeddingAvailable()) {
                return (ActivityEmbeddingComponent) Proxy.newProxyInstance(EmbeddingCompat.class.getClassLoader(), new Class[]{ActivityEmbeddingComponent.class}, new EmbeddingCompat$Companion$$ExternalSyntheticLambda0());
            }
            ClassLoader classLoader = EmbeddingCompat.class.getClassLoader();
            return (classLoader == null || (activityEmbeddingComponent = new SafeActivityEmbeddingComponentProvider(classLoader, new ConsumerAdapter(classLoader), WindowExtensionsProvider.getWindowExtensions()).getActivityEmbeddingComponent()) == null) ? (ActivityEmbeddingComponent) Proxy.newProxyInstance(EmbeddingCompat.class.getClassLoader(), new Class[]{ActivityEmbeddingComponent.class}, new EmbeddingCompat$Companion$$ExternalSyntheticLambda0()) : activityEmbeddingComponent;
        }

        private Companion() {
        }
    }
}
