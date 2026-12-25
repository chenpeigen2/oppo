package com.oplus.systemui.keyguard.domain.interactor;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.util.Log;
import android.view.View;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.devicepolicy.DevicePolicyManagerExtKt;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor;
import com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx;
import com.android.systemui.keyguard.domain.model.KeyguardQuickAffordanceModel;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLogger;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl;
import com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKeyguardQuickAffordanceInteractor extends OplusKeyguardQuickAffordanceInteractorEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardQuickAffordanceInteractor";
    private final Context appContext;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Lazy configurationController;
    private final DevicePolicyManager devicePolicyManager;
    private final FeatureFlags featureFlags;
    private final KeyguardInteractor keyguardInteractor;
    private final Lazy keyguardTransitionRepositoryImpl;
    private final Lazy kgdTransitionAnimationControllerImpl;
    private final Flow language = FlowConflatedKt.conflatedCallbackFlow(new OplusKeyguardQuickAffordanceInteractor$language$1(this, null));
    private final Lazy lockscreenShadeTransitionControllerEx;
    private final KeyguardQuickAffordancesMetricsLogger logger;
    private final Lazy oplusPanelKeyguardAnimControllerImpl;
    private final PowerInteractor powerInteractor;
    private final KeyguardQuickAffordanceInteractor quickAffordanceInteractor;
    private final Lazy repository;
    private final ShadeInteractor shadeInteractor;
    private final ShadeRepository shadeRepository;
    private final SysuiStatusBarStateController statusBarStateController;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$clearselect$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusKeyguardQuickAffordanceInteractor.clearselect$suspendImpl(OplusKeyguardQuickAffordanceInteractor.this, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$combinedConfigs$1, reason: invalid class name and case insensitive filesystem */
    final class C20651 extends SuspendLambda implements Function3 {
        final /* synthetic */ List<KeyguardQuickAffordanceConfig> $configs;
        final /* synthetic */ KeyguardQuickAffordancePosition $position;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ OplusKeyguardQuickAffordanceInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20651(List list, OplusKeyguardQuickAffordanceInteractor oplusKeyguardQuickAffordanceInteractor, KeyguardQuickAffordancePosition keyguardQuickAffordancePosition, Continuation continuation) {
            super(3, continuation);
            this.$configs = list;
            this.this$0 = oplusKeyguardQuickAffordanceInteractor;
            this.$position = keyguardQuickAffordancePosition;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C20651 c20651 = new C20651(this.$configs, this.this$0, this.$position, (Continuation) obj3);
            c20651.L$0 = (KeyguardQuickAffordanceConfig.LockScreenState[]) obj2;
            return c20651.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            KeyguardQuickAffordanceConfig.LockScreenState[] lockScreenStateArr = (KeyguardQuickAffordanceConfig.LockScreenState[]) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int length = lockScreenStateArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (lockScreenStateArr[i] instanceof KeyguardQuickAffordanceConfig.LockScreenState.Visible) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                return KeyguardQuickAffordanceModel.Hidden.INSTANCE;
            }
            KeyguardQuickAffordanceConfig.LockScreenState.Visible visible = (KeyguardQuickAffordanceConfig.LockScreenState.Visible) lockScreenStateArr[i];
            return new KeyguardQuickAffordanceModel.Visible(this.this$0.quickAffordanceInteractor.encodeConfig(this.$configs.get(i).getKey(), this.$position.toSlotId()), visible.getIcon(), visible.getActivationState(), this.$configs.get(i).pickerName());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$getPickerFlags$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20661 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C20661(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusKeyguardQuickAffordanceInteractor.getPickerFlags$suspendImpl(OplusKeyguardQuickAffordanceInteractor.this, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$getSelections$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20671(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusKeyguardQuickAffordanceInteractor.getSelections$suspendImpl(OplusKeyguardQuickAffordanceInteractor.this, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$getSlotPickerRepresentations$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20681 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20681(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusKeyguardQuickAffordanceInteractor.getSlotPickerRepresentations$suspendImpl(OplusKeyguardQuickAffordanceInteractor.this, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$isFeatureDisabledByDevicePolicy$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusKeyguardQuickAffordanceInteractor.this.new AnonymousClass2(continuation);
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
                return Boxing.boxBoolean(DevicePolicyManagerExtKt.areKeyguardShortcutsDisabled(OplusKeyguardQuickAffordanceInteractor.this.devicePolicyManager, null, OplusKeyguardQuickAffordanceInteractor.this.userTracker.getUserId()));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function6 {
        /* synthetic */ int I$0;
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(6, continuation);
        }

        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            int iIntValue = ((Number) obj4).intValue();
            AnonymousClass3 anonymousClass3 = OplusKeyguardQuickAffordanceInteractor.this.new AnonymousClass3((Continuation) obj6);
            anonymousClass3.L$0 = (OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2.AnonymousClass1) obj;
            anonymousClass3.Z$0 = zBooleanValue;
            anonymousClass3.Z$1 = zBooleanValue2;
            anonymousClass3.I$0 = iIntValue;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instructions count: 292
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$select$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C20691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20691(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusKeyguardQuickAffordanceInteractor.select$suspendImpl(OplusKeyguardQuickAffordanceInteractor.this, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$unselect$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20701(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusKeyguardQuickAffordanceInteractor.unselect$suspendImpl(OplusKeyguardQuickAffordanceInteractor.this, null, null, this);
        }
    }

    public OplusKeyguardQuickAffordanceInteractor(UserTracker userTracker, FeatureFlags featureFlags, Lazy lazy, KeyguardQuickAffordancesMetricsLogger keyguardQuickAffordancesMetricsLogger, DevicePolicyManager devicePolicyManager, CoroutineDispatcher coroutineDispatcher, Context context, KeyguardInteractor keyguardInteractor, ShadeInteractor shadeInteractor, PowerInteractor powerInteractor, ShadeRepository shadeRepository, Lazy lazy2, SysuiStatusBarStateController sysuiStatusBarStateController, KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6) {
        this.userTracker = userTracker;
        this.featureFlags = featureFlags;
        this.repository = lazy;
        this.logger = keyguardQuickAffordancesMetricsLogger;
        this.devicePolicyManager = devicePolicyManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.appContext = context;
        this.keyguardInteractor = keyguardInteractor;
        this.shadeInteractor = shadeInteractor;
        this.powerInteractor = powerInteractor;
        this.shadeRepository = shadeRepository;
        this.lockscreenShadeTransitionControllerEx = lazy2;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.quickAffordanceInteractor = keyguardQuickAffordanceInteractor;
        this.configurationController = lazy3;
        this.keyguardTransitionRepositoryImpl = lazy4;
        this.kgdTransitionAnimationControllerImpl = lazy5;
        this.oplusPanelKeyguardAnimControllerImpl = lazy6;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object clearselect$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$clearselect$1 r0 = (com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$clearselect$1 r0 = new com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$clearselect$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor r4 = (com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L45
        L2d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            r4.getClass()
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.isFeatureDisabledByDevicePolicy(r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L53
            r4 = 0
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        L53:
            dagger.Lazy r4 = r4.repository
            java.lang.Object r4 = r4.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r4 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r4
            r4.clearSelections()
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.clearselect$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object getPickerFlags$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.getPickerFlags$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0 A[LOOP:0: B:31:0x00aa->B:33:0x00b0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object getSelections$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor r6, kotlin.coroutines.Continuation r7) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.getSelections$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object getSlotPickerRepresentations$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.C20681
            if (r0 == 0) goto L13
            r0 = r5
            com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$getSlotPickerRepresentations$1 r0 = (com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.C20681) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$getSlotPickerRepresentations$1 r0 = new com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$getSlotPickerRepresentations$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor r4 = (com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L45
        L2d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            r4.getClass()
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.isFeatureDisabledByDevicePolicy(r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L52
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            return r4
        L52:
            dagger.Lazy r4 = r4.repository
            java.lang.Object r4 = r4.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r4 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r4
            java.util.List r4 = r4.getSlotPickerRepresentations()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.getSlotPickerRepresentations$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object select$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.C20691
            if (r0 == 0) goto L13
            r0 = r8
            com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$select$1 r0 = (com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.C20691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$select$1 r0 = new com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$select$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L38
            java.lang.Object r5 = r0.L$2
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r5 = r0.L$1
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r0.L$0
            com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor r5 = (com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L38:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            r5.getClass()
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = r5.isFeatureDisabledByDevicePolicy(r0)
            if (r8 != r1) goto L53
            return r1
        L53:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r0 = 0
            if (r8 == 0) goto L61
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r5
        L61:
            dagger.Lazy r8 = r5.repository
            java.lang.Object r8 = r8.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r8 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r8
            java.util.List r8 = r8.getSlotPickerRepresentations()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L73:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L8b
            java.lang.Object r1 = r8.next()
            r2 = r1
            com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation r2 = (com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation) r2
            java.lang.String r2 = r2.getId()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            if (r2 == 0) goto L73
            r3 = r1
        L8b:
            com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation r3 = (com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation) r3
            if (r3 != 0) goto L94
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r5
        L94:
            dagger.Lazy r8 = r5.repository
            java.lang.Object r8 = r8.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r8 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r8
            java.util.Map r8 = r8.getCurrentSelections()
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            java.lang.Object r8 = r8.getOrDefault(r6, r1)
            java.util.Collection r8 = (java.util.Collection) r8
            java.util.List r8 = kotlin.collections.CollectionsKt___CollectionsKt.toMutableList(r8)
            boolean r1 = r8.remove(r7)
            if (r1 != 0) goto Lc8
        Lb4:
            int r1 = r8.size()
            if (r1 <= 0) goto Lc8
            int r1 = r8.size()
            int r2 = r3.getMaxSelectedAffordances()
            if (r1 < r2) goto Lc8
            r8.remove(r0)
            goto Lb4
        Lc8:
            r8.add(r7)
            dagger.Lazy r0 = r5.repository
            java.lang.Object r0 = r0.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r0 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r0
            r0.setSelections(r6, r8)
            com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLogger r5 = r5.logger
            com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLoggerImpl r5 = (com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLoggerImpl) r5
            r5.logOnShortcutSelected(r6, r7)
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.select$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object unselect$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor.unselect$suspendImpl(com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public Object clearselect(Continuation continuation) {
        return clearselect$suspendImpl(this, continuation);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public Flow combinedConfigs(KeyguardQuickAffordancePosition keyguardQuickAffordancePosition, List<? extends KeyguardQuickAffordanceConfig> list) {
        if (list.isEmpty()) {
            return FlowKt.flowOf(KeyguardQuickAffordanceModel.Hidden.INSTANCE);
        }
        List<? extends KeyguardQuickAffordanceConfig> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(FlowKt.onStart(((KeyguardQuickAffordanceConfig) it.next()).getLockScreenState(), new OplusKeyguardQuickAffordanceInteractor$combinedConfigs$lockScreenStateFlows$1$1(2, null)));
        }
        Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(arrayList).toArray(new Flow[0]);
        OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 = new OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1(0);
        oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1.$flowArray$inlined = flowArr;
        VarHandle.storeStoreFence();
        return FlowKt.combine(this.language, oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1, new C20651(list, this, keyguardQuickAffordancePosition, null));
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public ActivityTransitionAnimator.Controller createQuickAffordanceAnimController(View view) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardQuickAffordanceInteractor-->".concat("createQuickAffordanceAnimController view = " + view));
        }
        if (view == null || ScrimUtil.getAnimLevel() >= 3) {
            return null;
        }
        return ((OplusKgdTransitionAnimationControllerImpl) this.kgdTransitionAnimationControllerImpl.get()).convertButtonSwipeAnimFromView(view);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public Object getAffordancePickerRepresentations(Continuation continuation) {
        return ((KeyguardQuickAffordanceRepository) this.repository.get()).getAffordancePickerRepresentations(continuation);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public Map<String, List<String>> getCurrentSelections() {
        return ((KeyguardQuickAffordanceRepository) this.repository.get()).getCurrentSelections();
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public Object getPickerFlags(Continuation continuation) {
        return getPickerFlags$suspendImpl(this, continuation);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public Object getSelections(Continuation continuation) {
        return getSelections$suspendImpl(this, continuation);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public Object getSlotPickerRepresentations(Continuation continuation) {
        return getSlotPickerRepresentations$suspendImpl(this, continuation);
    }

    public final Object isFeatureDisabledByDevicePolicy(ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuationImpl);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public Object oplusQuickAffordance(Flow flow, Continuation continuation) {
        StateFlow stateFlowIsKeyguardShowing = this.keyguardInteractor.isKeyguardShowing();
        StateFlow anyExpansion = this.shadeInteractor.getAnyExpansion();
        OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 = new OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1(2);
        oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1.$flowArray$inlined = anyExpansion;
        VarHandle.storeStoreFence();
        Flow flowCombine = FlowKt.combine(flow, stateFlowIsKeyguardShowing, FlowKt.distinctUntilChanged(oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1), ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().disableQuickAffordanceFlow(), new OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2(5, null));
        StateFlow lockscreenAnimFraction = ((OplusLockscreenShadeTransitionControllerEx) this.lockscreenShadeTransitionControllerEx.get()).getLockscreenAnimFraction();
        OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$12 = new OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1(3);
        oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$12.$flowArray$inlined = lockscreenAnimFraction;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$12);
        Flow baseUIStateFlow = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardStyleBaseUIController().getBaseUIStateFlow();
        StateFlow stateFlowIsAodIsShow = this.keyguardInteractor.isAodIsShow();
        StateFlow detailedWakefulness = this.powerInteractor.getDetailedWakefulness();
        OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$13 = new OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1(1);
        oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$13.$flowArray$inlined = detailedWakefulness;
        VarHandle.storeStoreFence();
        return FlowKt.combine(flowCombine, stateFlowIsAodIsShow, flowDistinctUntilChanged, baseUIStateFlow, oplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$13, new AnonymousClass3(null));
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public Object select(String str, String str2, Continuation continuation) {
        return select$suspendImpl(this, str, str2, continuation);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx
    public Object unselect(String str, String str2, Continuation continuation) {
        return unselect$suspendImpl(this, str, str2, continuation);
    }
}
