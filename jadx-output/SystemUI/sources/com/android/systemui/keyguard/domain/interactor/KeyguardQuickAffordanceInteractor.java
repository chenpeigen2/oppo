package com.android.systemui.keyguard.domain.interactor;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardQuickAffordancesLogger;
import com.android.systemui.DependencyEx;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.devicepolicy.DevicePolicyManagerExtKt;
import com.android.systemui.dock.DockManager;
import com.android.systemui.dock.DockManagerExtensionsKt;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.inputdevice.domain.interactor.PointerDeviceInteractor;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository;
import com.android.systemui.keyguard.domain.model.KeyguardQuickAffordanceModel;
import com.android.systemui.keyguard.shared.quickaffordance.ExtendAction;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLogger;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLoggerImpl;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardQuickAffordanceInteractor {
    public static final Companion Companion = new Companion();
    public static final String DELIMITER = "::";
    private static final String TAG = "KeyguardQuickAffordanceInteractor";
    private final AccessibilityInteractor accessibilityInteractor;
    private final ActivityStarter activityStarter;
    private final Context appContext;
    private final CoroutineDispatcher backgroundDispatcher;
    private final BiometricSettingsRepository biometricSettingsRepository;
    private final DevicePolicyManager devicePolicyManager;
    private final DockManager dockManager;
    private final FeatureFlags featureFlags;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardStateController keyguardStateController;
    private final DialogTransitionAnimator launchAnimator;
    private final Lazy launchingAffordance$delegate;
    private final LockPatternUtils lockPatternUtils;
    private final KeyguardQuickAffordancesLogger logger;
    private final KeyguardQuickAffordancesMetricsLogger metricsLogger;
    private final dagger.Lazy msdlPlayer;
    private final Lazy oplusKeyguardQuickAffordanceInteractor$delegate;
    private final PointerDeviceInteractor pointerDeviceInteractor;
    private final dagger.Lazy repository;
    private final dagger.Lazy sceneInteractor;
    private final dagger.Lazy secureLockDeviceInteractor;
    private final ShadeInteractor shadeInteractor;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$getPickerFlags$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardQuickAffordanceInteractor.this.getPickerFlags(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$getSelections$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14001(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardQuickAffordanceInteractor.this.getSelections(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$getSlotPickerRepresentations$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14011 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C14011(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardQuickAffordanceInteractor.this.getSlotPickerRepresentations(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$isFeatureDisabledByDevicePolicy$1, reason: invalid class name and case insensitive filesystem */
    final class C14021 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C14021(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardQuickAffordanceInteractor.this.isFeatureDisabledByDevicePolicy(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$isFeatureDisabledByDevicePolicy$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardQuickAffordanceInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(DevicePolicyManagerExtKt.areKeyguardShortcutsDisabled(KeyguardQuickAffordanceInteractor.this.devicePolicyManager, null, KeyguardQuickAffordanceInteractor.this.userTracker.getUserId()));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordance$1, reason: invalid class name and case insensitive filesystem */
    final class C14031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14031(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardQuickAffordanceInteractor.this.quickAffordance(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceAlwaysVisible$1, reason: invalid class name and case insensitive filesystem */
    final class C14041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14041(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardQuickAffordanceInteractor.this.quickAffordanceAlwaysVisible(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$select$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14051(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardQuickAffordanceInteractor.this.select(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$unselect$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14061(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardQuickAffordanceInteractor.this.unselect(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$useLongPress$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C14071 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            C14071 c14071 = new C14071(4, (Continuation) obj4);
            c14071.Z$0 = zBooleanValue;
            c14071.Z$1 = zBooleanValue2;
            c14071.Z$2 = zBooleanValue3;
            return c14071.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((z || z3 || z2) ? false : true);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public KeyguardQuickAffordanceInteractor(KeyguardInteractor keyguardInteractor, ShadeInteractor shadeInteractor, LockPatternUtils lockPatternUtils, KeyguardStateController keyguardStateController, UserTracker userTracker, ActivityStarter activityStarter, FeatureFlags featureFlags, dagger.Lazy lazy, DialogTransitionAnimator dialogTransitionAnimator, KeyguardQuickAffordancesLogger keyguardQuickAffordancesLogger, KeyguardQuickAffordancesMetricsLogger keyguardQuickAffordancesMetricsLogger, DevicePolicyManager devicePolicyManager, dagger.Lazy lazy2, DockManager dockManager, PointerDeviceInteractor pointerDeviceInteractor, BiometricSettingsRepository biometricSettingsRepository, AccessibilityInteractor accessibilityInteractor, CoroutineDispatcher coroutineDispatcher, Context context, dagger.Lazy lazy3, dagger.Lazy lazy4) {
        this.keyguardInteractor = keyguardInteractor;
        this.shadeInteractor = shadeInteractor;
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardStateController = keyguardStateController;
        this.userTracker = userTracker;
        this.activityStarter = activityStarter;
        this.featureFlags = featureFlags;
        this.repository = lazy;
        this.launchAnimator = dialogTransitionAnimator;
        this.logger = keyguardQuickAffordancesLogger;
        this.metricsLogger = keyguardQuickAffordancesMetricsLogger;
        this.devicePolicyManager = devicePolicyManager;
        this.secureLockDeviceInteractor = lazy2;
        this.dockManager = dockManager;
        this.pointerDeviceInteractor = pointerDeviceInteractor;
        this.biometricSettingsRepository = biometricSettingsRepository;
        this.accessibilityInteractor = accessibilityInteractor;
        this.backgroundDispatcher = coroutineDispatcher;
        this.appContext = context;
        this.sceneInteractor = lazy3;
        this.msdlPlayer = lazy4;
        KeyguardQuickAffordanceInteractor$$ExternalSyntheticLambda0 keyguardQuickAffordanceInteractor$$ExternalSyntheticLambda0 = new KeyguardQuickAffordanceInteractor$$ExternalSyntheticLambda0();
        keyguardQuickAffordanceInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.launchingAffordance$delegate = LazyKt__LazyJVMKt.lazy(keyguardQuickAffordanceInteractor$$ExternalSyntheticLambda0);
        this.oplusKeyguardQuickAffordanceInteractor$delegate = LazyKt__LazyJVMKt.lazy(new KeyguardQuickAffordanceInteractor$$ExternalSyntheticLambda1());
    }

    public static final Flow access$combinedConfigs(KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor, KeyguardQuickAffordancePosition keyguardQuickAffordancePosition, List list) {
        keyguardQuickAffordanceInteractor.getClass();
        if (list.isEmpty()) {
            return FlowKt.flowOf(KeyguardQuickAffordanceModel.Hidden.INSTANCE);
        }
        Flow flowCombinedConfigs = keyguardQuickAffordanceInteractor.getOplusKeyguardQuickAffordanceInteractor().combinedConfigs(keyguardQuickAffordancePosition, list);
        if (flowCombinedConfigs != null) {
            return flowCombinedConfigs;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(FlowKt.onStart(((KeyguardQuickAffordanceConfig) it.next()).getLockScreenState(), new KeyguardQuickAffordanceInteractor$combinedConfigs$2$1(2, null)));
        }
        Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(arrayList).toArray(new Flow[0]);
        KeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 = new KeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1(0);
        keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1.$flowArray$inlined = flowArr;
        keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1.$configs$inlined = list;
        keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1.this$0 = keyguardQuickAffordanceInteractor;
        keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1.$position$inlined = keyguardQuickAffordancePosition;
        VarHandle.storeStoreFence();
        return keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1;
    }

    private final OplusKeyguardQuickAffordanceInteractorEx getOplusKeyguardQuickAffordanceInteractor() {
        return (OplusKeyguardQuickAffordanceInteractorEx) this.oplusKeyguardQuickAffordanceInteractor$delegate.getValue();
    }

    public final String encodeConfig(String str, String str2) {
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str2, DELIMITER, str);
    }

    public final Object getAffordancePickerRepresentations(Continuation continuation) {
        return ((KeyguardQuickAffordanceRepository) this.repository.get()).getAffordancePickerRepresentations(continuation);
    }

    public final StateFlow getLaunchingAffordance() {
        return (StateFlow) this.launchingAffordance$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPickerFlags(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$getPickerFlags$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$getPickerFlags$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$getPickerFlags$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 != r4) goto L38
            int r1 = r0.I$0
            java.lang.Object r2 = r0.L$2
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.L$1
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag[] r5 = (com.android.systemui.keyguard.shared.model.KeyguardPickerFlag[]) r5
            java.lang.Object r0 = r0.L$0
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag[] r0 = (com.android.systemui.keyguard.shared.model.KeyguardPickerFlag[]) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L38:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = 6
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag[] r5 = new com.android.systemui.keyguard.shared.model.KeyguardPickerFlag[r8]
            r0.L$0 = r5
            r0.L$1 = r5
            java.lang.String r2 = "is_custom_lock_screen_quick_affordances_feature_enabled"
            r0.L$2 = r2
            r0.I$0 = r3
            r0.label = r4
            java.lang.Object r8 = r7.isFeatureDisabledByDevicePolicy(r0)
            if (r8 != r1) goto L58
            return r1
        L58:
            r1 = r3
            r0 = r5
        L5a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L72
            android.content.Context r8 = r7.appContext
            android.content.res.Resources r8 = r8.getResources()
            r6 = 2131034264(0x7f050098, float:1.767904E38)
            boolean r8 = r8.getBoolean(r6)
            if (r8 == 0) goto L72
            r3 = r4
        L72:
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag r8 = new com.android.systemui.keyguard.shared.model.KeyguardPickerFlag
            r8.<init>(r2, r3)
            r5[r1] = r8
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag r8 = new com.android.systemui.keyguard.shared.model.KeyguardPickerFlag
            com.android.systemui.flags.FeatureFlags r1 = r7.featureFlags
            com.android.systemui.flags.ReleasedFlag r2 = com.android.systemui.flags.Flags.WALLPAPER_FULLSCREEN_PREVIEW
            boolean r1 = r1.isEnabled(r2)
            java.lang.String r2 = "wallpaper_fullscreen_preview"
            r8.<init>(r2, r1)
            r0[r4] = r8
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag r8 = new com.android.systemui.keyguard.shared.model.KeyguardPickerFlag
            com.android.systemui.flags.FeatureFlags r1 = r7.featureFlags
            com.android.systemui.flags.ReleasedFlag r2 = com.android.systemui.flags.Flags.MONOCHROMATIC_THEME
            boolean r1 = r1.isEnabled(r2)
            java.lang.String r2 = "is_monochromatic_theme_enabled"
            r8.<init>(r2, r1)
            r1 = 2
            r0[r1] = r8
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag r8 = new com.android.systemui.keyguard.shared.model.KeyguardPickerFlag
            com.android.systemui.flags.FeatureFlags r1 = r7.featureFlags
            com.android.systemui.flags.ReleasedFlag r2 = com.android.systemui.flags.Flags.WALLPAPER_PICKER_UI_FOR_AIWP
            boolean r1 = r1.isEnabled(r2)
            java.lang.String r2 = "wallpaper_picker_ui_for_aiwp"
            r8.<init>(r2, r1)
            r1 = 3
            r0[r1] = r8
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag r8 = new com.android.systemui.keyguard.shared.model.KeyguardPickerFlag
            com.android.systemui.flags.FeatureFlags r1 = r7.featureFlags
            com.android.systemui.flags.ReleasedFlag r2 = com.android.systemui.flags.Flags.WALLPAPER_PICKER_PAGE_TRANSITIONS
            boolean r1 = r1.isEnabled(r2)
            java.lang.String r2 = "wallpaper_picker_page_transitions"
            r8.<init>(r2, r1)
            r1 = 4
            r0[r1] = r8
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag r8 = new com.android.systemui.keyguard.shared.model.KeyguardPickerFlag
            com.android.systemui.flags.FeatureFlags r7 = r7.featureFlags
            com.android.systemui.flags.ReleasedFlag r1 = com.android.systemui.flags.Flags.WALLPAPER_PICKER_PREVIEW_ANIMATION
            boolean r7 = r7.isEnabled(r1)
            java.lang.String r1 = "wallpaper_picker_preview_animation"
            r8.<init>(r1, r7)
            r7 = 5
            r0[r7] = r8
            java.util.List r7 = kotlin.collections.CollectionsKt__CollectionsKt.listOf(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.getPickerFlags(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0 A[LOOP:0: B:31:0x009a->B:33:0x00a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getSelections(kotlin.coroutines.Continuation r7) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.getSelections(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getSlotPickerRepresentations(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.C14011
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$getSlotPickerRepresentations$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.C14011) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$getSlotPickerRepresentations$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$getSlotPickerRepresentations$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3c
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            java.lang.Object r5 = r4.isFeatureDisabledByDevicePolicy(r0)
            if (r5 != r1) goto L3c
            return r1
        L3c:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L49
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            return r4
        L49:
            dagger.Lazy r4 = r4.repository
            java.lang.Object r4 = r4.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r4 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r4
            java.util.List r4 = r4.getSlotPickerRepresentations()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.getSlotPickerRepresentations(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isFeatureDisabledByDevicePolicy(kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.C14021
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$isFeatureDisabledByDevicePolicy$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.C14021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$isFeatureDisabledByDevicePolicy$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$isFeatureDisabledByDevicePolicy$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 != r4) goto L3e
            java.lang.Object r5 = r0.L$4
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$3
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            java.lang.Object r5 = r0.L$2
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$1
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L3e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L44:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = r5.backgroundDispatcher
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$isFeatureDisabledByDevicePolicy$2 r2 = new com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$isFeatureDisabledByDevicePolicy$2
            r2.<init>(r3)
            java.lang.String r5 = "KeyguardQuickAffordanceInteractor#isFeatureDisabledByDevicePolicy"
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$2 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$3 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$4 = r5
            r5 = 0
            r0.I$0 = r5
            r0.I$1 = r5
            r0.I$2 = r5
            r0.I$3 = r5
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r5 != r1) goto L80
            return r1
        L80:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.isFeatureDisabledByDevicePolicy(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void onQuickAffordanceTriggered(String str, Expandable expandable, String str2, ExtendAction extendAction) {
        KeyguardQuickAffordanceConfig keyguardQuickAffordanceConfig;
        DialogTransitionAnimator.Controller controllerDialogTransitionController;
        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx;
        OplusKgdTransitionAnimationController oplusKgdTransitionAnimationController;
        ActivityTransitionAnimator.Controller controllerCreateQuickAffordanceAnimController;
        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx2;
        OplusKgdTransitionAnimationController oplusKgdTransitionAnimationController2;
        Object next;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{DELIMITER}, 0, 6);
        Pair pair = new Pair(listSplit$default.get(0), listSplit$default.get(1));
        String str3 = (String) pair.component1();
        String str4 = (String) pair.component2();
        List list = (List) ((Map) ((KeyguardQuickAffordanceRepository) this.repository.get()).getSelections().getValue()).get(str3);
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((KeyguardQuickAffordanceConfig) next).getKey(), str4)) {
                        break;
                    }
                }
            }
            keyguardQuickAffordanceConfig = (KeyguardQuickAffordanceConfig) next;
        } else {
            keyguardQuickAffordanceConfig = null;
        }
        if (keyguardQuickAffordanceConfig == null) {
            Log.e(TAG, "Affordance config with key of \"" + str + "\" not found!");
            return;
        }
        this.logger.logQuickAffordanceTriggered(str3, str4);
        ((KeyguardQuickAffordancesMetricsLoggerImpl) this.metricsLogger).logOnShortcutTriggered(str2, str);
        Log.i(TAG, "Affordance triggered with action " + extendAction);
        if (extendAction instanceof ExtendAction.StartApp) {
            KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggeredResultOnTriggered = keyguardQuickAffordanceConfig.onTriggered(expandable);
            if (onTriggeredResultOnTriggered instanceof KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity) {
                KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity startActivity = (KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity) onTriggeredResultOnTriggered;
                Intent intent = startActivity.getIntent();
                boolean canShowWhileLocked = startActivity.getCanShowWhileLocked();
                if (this.lockPatternUtils.getStrongAuthForUser(this.userTracker.getUserHandle().getIdentifier()) != 1 && (canShowWhileLocked || this.keyguardStateController.isUnlocked())) {
                    OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
                    if (oplusKeyguardDependencyEx != null && (oplusKeyguardViewMediatorEx2 = oplusKeyguardDependencyEx.getOplusKeyguardViewMediatorEx()) != null && (oplusKgdTransitionAnimationController2 = oplusKeyguardViewMediatorEx2.getOplusKgdTransitionAnimationController()) != null) {
                        oplusKgdTransitionAnimationController2.cachePendingOccludeLaunchComponent(intent.getComponent());
                    }
                    ActivityStarter activityStarter = this.activityStarter;
                    if (intent.getBooleanExtra(OplusKeyguardQuickAffordanceInteractorEx.INTENT_USE_NATIVE_ANIM_LOGIC, false)) {
                        controllerCreateQuickAffordanceAnimController = getOplusKeyguardQuickAffordanceInteractor().createQuickAffordanceAnimController(expandable != null ? expandable.getView() : null);
                    } else {
                        controllerCreateQuickAffordanceAnimController = null;
                    }
                    activityStarter.startActivity(intent, true, controllerCreateQuickAffordanceAnimController, true);
                } else {
                    OplusKeyguardDependencyEx oplusKeyguardDependencyEx2 = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
                    if (oplusKeyguardDependencyEx2 != null && (oplusKeyguardViewMediatorEx = oplusKeyguardDependencyEx2.getOplusKeyguardViewMediatorEx()) != null && (oplusKgdTransitionAnimationController = oplusKeyguardViewMediatorEx.getOplusKgdTransitionAnimationController()) != null) {
                        oplusKgdTransitionAnimationController.cachePendingOccludeLaunchComponent(intent.getComponent());
                    }
                    this.activityStarter.postStartActivityDismissingKeyguard(intent, 0, (ActivityTransitionAnimator.Controller) null);
                }
                MSDLPlayer mSDLPlayer = (MSDLPlayer) this.msdlPlayer.get();
                MSDLToken mSDLToken = MSDLToken.LONG_PRESS;
                MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                mSDLPlayer.playToken(mSDLToken, null);
                return;
            }
            if (onTriggeredResultOnTriggered instanceof KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled) {
                if (((KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled) onTriggeredResultOnTriggered).getActionLaunched()) {
                    MSDLPlayer mSDLPlayer2 = (MSDLPlayer) this.msdlPlayer.get();
                    MSDLToken mSDLToken2 = MSDLToken.LONG_PRESS;
                    MSDLPlayer.Companion companion2 = MSDLPlayer.Companion;
                    mSDLPlayer2.playToken(mSDLToken2, null);
                }
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().uploadAffordanceLaunchInfo(keyguardQuickAffordanceConfig.getKey());
                return;
            }
            if (!(onTriggeredResultOnTriggered instanceof KeyguardQuickAffordanceConfig.OnTriggeredResult.ShowDialog)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            MSDLPlayer mSDLPlayer3 = (MSDLPlayer) this.msdlPlayer.get();
            MSDLToken mSDLToken3 = MSDLToken.LONG_PRESS;
            MSDLPlayer.Companion companion3 = MSDLPlayer.Companion;
            mSDLPlayer3.playToken(mSDLToken3, null);
            KeyguardQuickAffordanceConfig.OnTriggeredResult.ShowDialog showDialog = (KeyguardQuickAffordanceConfig.OnTriggeredResult.ShowDialog) onTriggeredResultOnTriggered;
            AlertDialog dialog = showDialog.getDialog();
            Expandable expandable2 = showDialog.getExpandable();
            if (expandable2 == null || (controllerDialogTransitionController = expandable2.dialogTransitionController(null)) == null) {
                return;
            }
            SystemUIDialog.applyFlags(dialog, true);
            SystemUIDialog.setShowForAllUsers(dialog, true);
            SystemUIDialog.registerDismissListener(dialog, null);
            SystemUIDialog.setDialogSize(dialog);
            TransitionAnimator.Companion.getClass();
            DialogTransitionAnimator dialogTransitionAnimator = this.launchAnimator;
            DialogTransitionAnimator.Companion companion4 = DialogTransitionAnimator.Companion;
            dialogTransitionAnimator.show((Dialog) dialog, controllerDialogTransitionController, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c1, code lost:
    
        if (r11 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object quickAffordance(com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.quickAffordance(com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object quickAffordanceAlwaysVisible(com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.C14041
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceAlwaysVisible$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.C14041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceAlwaysVisible$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceAlwaysVisible$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L33
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition r6 = (com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L33:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r5.isFeatureDisabledByDevicePolicy(r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L58
            com.android.systemui.keyguard.domain.model.KeyguardQuickAffordanceModel$Hidden r5 = com.android.systemui.keyguard.domain.model.KeyguardQuickAffordanceModel.Hidden.INSTANCE
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.flowOf(r5)
            return r5
        L58:
            dagger.Lazy r8 = r5.repository
            java.lang.Object r8 = r8.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r8 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r8
            kotlinx.coroutines.flow.StateFlow r8 = r8.getSelections()
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1
            r0.<init>(r4)
            r0.$flowArray$inlined = r8
            r0.$configs$inlined = r7
            r0.$position$inlined = r6
            r0.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$flatMapLatest$1 r7 = new com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$flatMapLatest$1
            r7.<init>(r3, r5, r6)
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.transformLatest(r0, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.quickAffordanceAlwaysVisible(com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object select(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.C14051
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$select$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.C14051) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$select$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$select$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L33
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L33:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r5.isFeatureDisabledByDevicePolicy(r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r0 = 0
            if (r8 == 0) goto L57
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r5
        L57:
            dagger.Lazy r8 = r5.repository
            java.lang.Object r8 = r8.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r8 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r8
            java.util.List r8 = r8.getSlotPickerRepresentations()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L69:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L81
            java.lang.Object r1 = r8.next()
            r2 = r1
            com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation r2 = (com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation) r2
            java.lang.String r2 = r2.getId()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            if (r2 == 0) goto L69
            r3 = r1
        L81:
            com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation r3 = (com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation) r3
            if (r3 != 0) goto L8a
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r5
        L8a:
            dagger.Lazy r8 = r5.repository
            java.lang.Object r8 = r8.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r8 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r8
            java.util.Map r8 = r8.getCurrentSelections()
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            java.lang.Object r8 = r8.getOrDefault(r6, r1)
            java.util.Collection r8 = (java.util.Collection) r8
            java.util.List r8 = kotlin.collections.CollectionsKt___CollectionsKt.toMutableList(r8)
            boolean r1 = r8.remove(r7)
            if (r1 != 0) goto Lbe
        Laa:
            int r1 = r8.size()
            if (r1 <= 0) goto Lbe
            int r1 = r8.size()
            int r2 = r3.getMaxSelectedAffordances()
            if (r1 < r2) goto Lbe
            r8.remove(r0)
            goto Laa
        Lbe:
            r8.add(r7)
            dagger.Lazy r0 = r5.repository
            java.lang.Object r0 = r0.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r0 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r0
            r0.setSelections(r6, r8)
            com.android.keyguard.logging.KeyguardQuickAffordancesLogger r8 = r5.logger
            r8.logQuickAffordanceSelected(r6, r7)
            com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLogger r5 = r5.metricsLogger
            com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLoggerImpl r5 = (com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLoggerImpl) r5
            r5.logOnShortcutSelected(r6, r7)
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.select(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setLaunchingAffordance(boolean z) {
        ((KeyguardQuickAffordanceRepository) this.repository.get()).getLaunchingAffordance().setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setPreview(String str, LaunchableImageView launchableImageView) {
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{DELIMITER}, 0, 6);
        Pair pair = new Pair(listSplit$default.get(0), listSplit$default.get(1));
        String str2 = (String) pair.component1();
        String str3 = (String) pair.component2();
        List list = (List) ((Map) ((KeyguardQuickAffordanceRepository) this.repository.get()).getSelections().getValue()).get(str2);
        KeyguardQuickAffordanceConfig keyguardQuickAffordanceConfig = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((KeyguardQuickAffordanceConfig) next).getKey(), str3)) {
                    keyguardQuickAffordanceConfig = next;
                    break;
                }
            }
            keyguardQuickAffordanceConfig = keyguardQuickAffordanceConfig;
        }
        if (keyguardQuickAffordanceConfig == null) {
            Log.e(TAG, "set preview config with key of \"" + str + "\" not found!");
            return;
        }
        View preview = keyguardQuickAffordanceConfig.getPreview(this.appContext);
        if (preview != null) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().onPreviewLoad(preview, launchableImageView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object unselect(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.unselect(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Flow useLongPress() {
        return FlowKt.combine(DockManagerExtensionsKt.retrieveIsDocked(this.dockManager), this.accessibilityInteractor.isEnabledFiltered(), this.pointerDeviceInteractor.isAnyPointerDeviceConnected(), new C14071(4, null));
    }
}
