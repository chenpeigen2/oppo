package com.android.systemui.keyguard.domain.interactor;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockModel;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.kotlin.Quad;
import com.android.systemui.util.kotlin.Utils;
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
final class FromDozingTransitionInteractor$listenForDozingToAny$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromDozingTransitionInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromDozingTransitionInteractor$listenForDozingToAny$1$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass3 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FromDozingTransitionInteractor this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    Quad quad = (Quad) obj;
                    WakefulnessModel wakefulnessModel = (WakefulnessModel) quad.first;
                    boolean zBooleanValue = ((Boolean) quad.second).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) quad.third).booleanValue();
                    ((Boolean) quad.fourth).getClass();
                    FromDozingTransitionInteractor fromDozingTransitionInteractor = this.this$0;
                    boolean z = ((Boolean) fromDozingTransitionInteractor.getKeyguardInteractor().isKeyguardOccluded().getValue()).booleanValue() || ((KeyguardStateControllerImpl) fromDozingTransitionInteractor.keyguardStateController).mOccluded;
                    boolean z2 = ((KeyguardStateControllerImpl) fromDozingTransitionInteractor.keyguardStateController).mKeyguardGoingAway;
                    if (!((Boolean) fromDozingTransitionInteractor.getKeyguardEnabledInteractor().isKeyguardEnabled().getValue()).booleanValue() && FromDozingTransitionInteractor.access$canDismissLockscreen(fromDozingTransitionInteractor)) {
                        Object objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.GONE, null, null, "lockscreen not enabled", continuation, 6);
                        if (objStartTransitionTo$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                    } else if (!FromDozingTransitionInteractor.access$canDismissLockscreen(fromDozingTransitionInteractor) && !z2) {
                        if (!zBooleanValue2) {
                            if (!z) {
                                if (!FromDozingTransitionInteractor.access$shouldTransitionToCommunal(fromDozingTransitionInteractor, zBooleanValue)) {
                                    Object objStartTransitionTo$default2 = TransitionInteractor.startTransitionTo$default(fromDozingTransitionInteractor, KeyguardState.LOCKSCREEN, null, null, KeyguardLogger$$ExternalSyntheticOutline0.m("#listenForDozingToAny,isOccluded:", ((KeyguardStateControllerImpl) fromDozingTransitionInteractor.keyguardStateController).mOccluded), continuation, 6);
                                    if (objStartTransitionTo$default2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        break;
                                    }
                                } else {
                                    CommunalSceneInteractor.snapToScene$default(fromDozingTransitionInteractor.communalSceneInteractor, CommunalScenes.Communal, "from dozing to hub", 0L, null, 12);
                                    break;
                                }
                            } else if (!((OplusKeyguardTransitionInteractorEx) fromDozingTransitionInteractor.kgdTransitionInteractorEx.get()).isInterceptOccludeTransitionWhileFingerprint(wakefulnessModel) && (r7 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.OCCLUDED, null, null, null, continuation, 14)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            }
                        } else {
                            Object objStartTransitionTo$default3 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.PRIMARY_BOUNCER, null, null, null, continuation, 14);
                            if (objStartTransitionTo$default3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                        }
                    } else {
                        Object objStartTransitionTo$default4 = TransitionInteractor.startTransitionTo$default(fromDozingTransitionInteractor, KeyguardState.GONE, null, null, FromDozingTransitionInteractor.access$canDismissLockscreen(fromDozingTransitionInteractor) ? "canDismissLockscreen()" : "isKeyguardGoingAway", continuation, 6);
                        if (objStartTransitionTo$default4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                    }
                    break;
                default:
                    ((Boolean) obj).getClass();
                    if (!BiometricUnlockMode.Companion.isWakeAndDismiss(((BiometricUnlockModel) this.this$0.getKeyguardInteractor().getBiometricUnlockState().getValue()).getMode()) || (r7 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.GONE, null, null, "biometric wake and unlock", continuation, 6)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromDozingTransitionInteractor$listenForDozingToAny$1(FromDozingTransitionInteractor fromDozingTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromDozingTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromDozingTransitionInteractor$listenForDozingToAny$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromDozingTransitionInteractor$listenForDozingToAny$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Utils.Companion companion = Utils.Companion;
            FromDozingTransitionInteractor fromDozingTransitionInteractor = this.this$0;
            Flow flowSample = companion.sample(fromDozingTransitionInteractor.filterRelevantKeyguardStateAnd(FlowKt.debounce(fromDozingTransitionInteractor.getPowerInteractor().getDetailedWakefulness(), 50L), new FromDozingTransitionInteractor$listenForDozingToAny$1$$ExternalSyntheticLambda0()), this.this$0.communalInteractor.isCommunalAvailable(), this.this$0.getKeyguardInteractor().primaryBouncerShowing, this.this$0.getKeyguardInteractor().isKeyguardOccluded());
            FromDozingTransitionInteractor fromDozingTransitionInteractor2 = this.this$0;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
            anonymousClass3.this$0 = fromDozingTransitionInteractor2;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowSample.collect(anonymousClass3, this) == coroutine_suspended) {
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
