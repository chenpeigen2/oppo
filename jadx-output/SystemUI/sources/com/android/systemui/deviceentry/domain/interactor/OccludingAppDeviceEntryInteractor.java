package com.android.systemui.deviceentry.domain.interactor;

import android.content.Context;
import android.content.Intent;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OccludingAppDeviceEntryInteractor {
    private final Context context;
    private final Flow fingerprintLockoutEvents;
    private final Flow fingerprintUnlockSuccessEvents;
    private final Flow keyguardOccludedByAppOrDreaming;
    private final Flow message;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ KeyguardInteractor $keyguardInteractor;
        final /* synthetic */ PowerInteractor $powerInteractor;
        final /* synthetic */ Lazy $sceneInteractor;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01751 implements FlowCollector {
            public /* synthetic */ KeyguardInteractor $keyguardInteractor;
            public /* synthetic */ PowerInteractor $powerInteractor;
            public /* synthetic */ OccludingAppDeviceEntryInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) this.$powerInteractor.isInteractive().getValue()).booleanValue();
                boolean zBooleanValue2 = ((Boolean) this.$keyguardInteractor.isDreaming().getValue()).booleanValue();
                if (zBooleanValue && !zBooleanValue2) {
                    KeyguardFeatureOption.INSTANCE.getClass();
                    if (!KeyguardFeatureOption.isSupportSidefps()) {
                        OccludingAppDeviceEntryInteractor.access$goToHomeScreen(this.this$0);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PowerInteractor powerInteractor, Lazy lazy, KeyguardInteractor keyguardInteractor, Continuation continuation) {
            super(2, continuation);
            this.$powerInteractor = powerInteractor;
            this.$sceneInteractor = lazy;
            this.$keyguardInteractor = keyguardInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OccludingAppDeviceEntryInteractor.this.new AnonymousClass1(this.$powerInteractor, this.$sceneInteractor, this.$keyguardInteractor, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = OccludingAppDeviceEntryInteractor.this.fingerprintUnlockSuccessEvents;
                PowerInteractor powerInteractor = this.$powerInteractor;
                KeyguardInteractor keyguardInteractor = this.$keyguardInteractor;
                OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor = OccludingAppDeviceEntryInteractor.this;
                C01751 c01751 = new C01751();
                c01751.$powerInteractor = powerInteractor;
                c01751.$keyguardInteractor = keyguardInteractor;
                c01751.this$0 = occludingAppDeviceEntryInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c01751, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityStarter $activityStarter;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ ActivityStarter $activityStarter;
            public /* synthetic */ OccludingAppDeviceEntryInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor$2$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes6.dex */
            public final class C01761 implements ActivityStarter.OnDismissAction {
                public /* synthetic */ OccludingAppDeviceEntryInteractor this$0;

                @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
                public final boolean onDismiss() {
                    OccludingAppDeviceEntryInteractor.access$goToHomeScreen(this.this$0);
                    return false;
                }

                @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
                public final boolean willRunAnimationOnKeyguard() {
                    return false;
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ActivityStarter activityStarter = this.$activityStarter;
                OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor = this.this$0;
                C01761 c01761 = new C01761();
                c01761.this$0 = occludingAppDeviceEntryInteractor;
                VarHandle.storeStoreFence();
                activityStarter.dismissKeyguardThenExecute(c01761, null, false);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ActivityStarter activityStarter, Continuation continuation) {
            super(2, continuation);
            this.$activityStarter = activityStarter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OccludingAppDeviceEntryInteractor.this.new AnonymousClass2(this.$activityStarter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = OccludingAppDeviceEntryInteractor.this.fingerprintLockoutEvents;
                ActivityStarter activityStarter = this.$activityStarter;
                OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor = OccludingAppDeviceEntryInteractor.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$activityStarter = activityStarter;
                anonymousClass1.this$0 = occludingAppDeviceEntryInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public OccludingAppDeviceEntryInteractor(BiometricMessageInteractor biometricMessageInteractor, DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository, KeyguardInteractor keyguardInteractor, PrimaryBouncerInteractor primaryBouncerInteractor, AlternateBouncerInteractor alternateBouncerInteractor, CoroutineScope coroutineScope, Context context, ActivityStarter activityStarter, PowerInteractor powerInteractor, Lazy lazy, CommunalSceneInteractor communalSceneInteractor) {
        this.context = context;
        Flow[] flowArr = {keyguardInteractor.isKeyguardOccluded(), keyguardInteractor.isKeyguardShowing(), primaryBouncerInteractor.isShowing(), alternateBouncerInteractor.isVisible(), keyguardInteractor.isDozing(), communalSceneInteractor.isIdleOnCommunal()};
        int i = 1;
        OccludingAppDeviceEntryInteractor$special$$inlined$map$1 occludingAppDeviceEntryInteractor$special$$inlined$map$1 = new OccludingAppDeviceEntryInteractor$special$$inlined$map$1(i);
        occludingAppDeviceEntryInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(occludingAppDeviceEntryInteractor$special$$inlined$map$1);
        this.keyguardOccludedByAppOrDreaming = flowDistinctUntilChanged;
        Flow flowTransformLatest = FlowKt.transformLatest(flowDistinctUntilChanged, new OccludingAppDeviceEntryInteractor$ifKeyguardOccludedByAppOrDreaming$$inlined$flatMapLatest$1(null, deviceEntryFingerprintAuthRepository.getAuthenticationStatus(), FlowKt.emptyFlow()));
        int i2 = 0;
        OccludingAppDeviceEntryInteractor$special$$inlined$filter$1 occludingAppDeviceEntryInteractor$special$$inlined$filter$1 = new OccludingAppDeviceEntryInteractor$special$$inlined$filter$1(i2);
        occludingAppDeviceEntryInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowTransformLatest;
        VarHandle.storeStoreFence();
        OccludingAppDeviceEntryInteractor$special$$inlined$map$1 occludingAppDeviceEntryInteractor$special$$inlined$map$12 = new OccludingAppDeviceEntryInteractor$special$$inlined$map$1(i2);
        occludingAppDeviceEntryInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = occludingAppDeviceEntryInteractor$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.fingerprintUnlockSuccessEvents = occludingAppDeviceEntryInteractor$special$$inlined$map$12;
        Flow flowTransformLatest2 = FlowKt.transformLatest(flowDistinctUntilChanged, new OccludingAppDeviceEntryInteractor$ifKeyguardOccludedByAppOrDreaming$$inlined$flatMapLatest$1(null, deviceEntryFingerprintAuthRepository.getAuthenticationStatus(), FlowKt.emptyFlow()));
        OccludingAppDeviceEntryInteractor$special$$inlined$filter$1 occludingAppDeviceEntryInteractor$special$$inlined$filter$12 = new OccludingAppDeviceEntryInteractor$special$$inlined$filter$1(i);
        occludingAppDeviceEntryInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = flowTransformLatest2;
        VarHandle.storeStoreFence();
        int i3 = 2;
        OccludingAppDeviceEntryInteractor$special$$inlined$map$1 occludingAppDeviceEntryInteractor$special$$inlined$map$13 = new OccludingAppDeviceEntryInteractor$special$$inlined$map$1(i3);
        occludingAppDeviceEntryInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = occludingAppDeviceEntryInteractor$special$$inlined$filter$12;
        VarHandle.storeStoreFence();
        this.fingerprintLockoutEvents = occludingAppDeviceEntryInteractor$special$$inlined$map$13;
        Flow fingerprintMessage = biometricMessageInteractor.getFingerprintMessage();
        OccludingAppDeviceEntryInteractor$special$$inlined$filter$1 occludingAppDeviceEntryInteractor$special$$inlined$filter$13 = new OccludingAppDeviceEntryInteractor$special$$inlined$filter$1(i3);
        occludingAppDeviceEntryInteractor$special$$inlined$filter$13.$this_unsafeTransform$inlined = fingerprintMessage;
        VarHandle.storeStoreFence();
        this.message = FlowKt.transformLatest(flowDistinctUntilChanged, new OccludingAppDeviceEntryInteractor$ifKeyguardOccludedByAppOrDreaming$$inlined$flatMapLatest$1(null, occludingAppDeviceEntryInteractor$special$$inlined$filter$13, FlowKt.flowOf((Object) null)));
        if (context.getResources().getBoolean(R.bool.config_goToHomeFromOccludedApps)) {
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(powerInteractor, lazy, keyguardInteractor, null), 7);
        }
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(activityStarter, null), 7);
    }

    public static final void access$goToHomeScreen(OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor) {
        Context context = occludingAppDeviceEntryInteractor.context;
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public final Flow getMessage() {
        return this.message;
    }
}
