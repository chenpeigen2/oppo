package com.android.systemui.keyguard.domain.interactor;

import android.util.Log;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.EditModeState;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.shared.model.WakefulnessModel;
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
import kotlinx.coroutines.flow.SharedFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToGone$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromAlternateBouncerTransitionInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToGone$1$4, reason: invalid class name */
    public final class AnonymousClass4 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FromAlternateBouncerTransitionInteractor this$0;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    EditModeState editModeState = (EditModeState) this.this$0.communalSceneInteractor.getEditModeState().getValue();
                    if (editModeState == null) {
                        Object objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.GONE, null, null, null, continuation, 14);
                        if (objStartTransitionTo$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                    } else {
                        Log.i(FromAlternateBouncerTransitionInteractor.TAG, "Ignoring isKeyguardGoingAway due to editModeState: " + editModeState);
                        break;
                    }
                    break;
                case 1:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor = this.this$0;
                    if (!zBooleanValue && !((Boolean) fromAlternateBouncerTransitionInteractor.getKeyguardInteractor().primaryBouncerShowing.getValue()).booleanValue()) {
                        boolean zBooleanValue2 = ((Boolean) fromAlternateBouncerTransitionInteractor.getKeyguardInteractor().isDreamingNotDozing().getValue()).booleanValue();
                        boolean zBooleanValue3 = ((Boolean) fromAlternateBouncerTransitionInteractor.getKeyguardInteractor().isKeyguardOccluded().getValue()).booleanValue();
                        boolean zBooleanValue4 = ((Boolean) fromAlternateBouncerTransitionInteractor.communalSceneInteractor.isIdleOnCommunal().getValue()).booleanValue();
                        boolean zBooleanValue5 = ((Boolean) fromAlternateBouncerTransitionInteractor.getKeyguardInteractor().isAodAvailable().getValue()).booleanValue();
                        boolean zIsAwake = ((WakefulnessModel) fromAlternateBouncerTransitionInteractor.getPowerInteractor().getDetailedWakefulness().getValue()).isAwake();
                        if (!((Boolean) fromAlternateBouncerTransitionInteractor.communalInteractor.getEditModeOpen().getValue()).booleanValue()) {
                            boolean zIsV2FlagEnabled = fromAlternateBouncerTransitionInteractor.communalSettingsInteractor.isV2FlagEnabled();
                            KeyguardState keyguardState = !zIsAwake ? zBooleanValue5 ? KeyguardState.AOD : KeyguardState.DOZING : (zIsV2FlagEnabled || !zBooleanValue4) ? (!zBooleanValue3 || zBooleanValue2) ? zBooleanValue2 ? KeyguardState.DREAMING : (zIsV2FlagEnabled && zBooleanValue4) ? KeyguardState.GLANCEABLE_HUB : KeyguardState.LOCKSCREEN : KeyguardState.OCCLUDED : KeyguardState.GLANCEABLE_HUB;
                            if (!zIsV2FlagEnabled || keyguardState == KeyguardState.GLANCEABLE_HUB || !zBooleanValue4) {
                                Object objStartTransitionTo$default2 = TransitionInteractor.startTransitionTo$default(this.this$0, keyguardState, null, null, null, continuation, 14);
                                if (objStartTransitionTo$default2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    break;
                                }
                            } else {
                                CommunalSceneInteractor.changeScene$default(fromAlternateBouncerTransitionInteractor.communalSceneInteractor, CommunalScenes.Blank, "alternate bouncer no longer showing over GH", null, keyguardState, 4);
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                    break;
                default:
                    ((Boolean) obj).getClass();
                    Object objStartTransitionTo$default3 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.PRIMARY_BOUNCER, null, null, null, continuation, 14);
                    if (objStartTransitionTo$default3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToGone$1(FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromAlternateBouncerTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToGone$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToGone$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor = this.this$0;
            SharedFlow sharedFlowIsKeyguardGoingAway = fromAlternateBouncerTransitionInteractor.getKeyguardInteractor().isKeyguardGoingAway();
            FromAlternateBouncerTransitionInteractor$special$$inlined$map$1 fromAlternateBouncerTransitionInteractor$special$$inlined$map$1 = new FromAlternateBouncerTransitionInteractor$special$$inlined$map$1(1);
            fromAlternateBouncerTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = sharedFlowIsKeyguardGoingAway;
            VarHandle.storeStoreFence();
            FromAlternateBouncerTransitionInteractor$special$$inlined$map$1 fromAlternateBouncerTransitionInteractor$special$$inlined$map$12 = new FromAlternateBouncerTransitionInteractor$special$$inlined$map$1(2);
            fromAlternateBouncerTransitionInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = fromAlternateBouncerTransitionInteractor$special$$inlined$map$1;
            VarHandle.storeStoreFence();
            Flow flowFilterRelevantKeyguardState = fromAlternateBouncerTransitionInteractor.filterRelevantKeyguardState(FlowKt.merge(fromAlternateBouncerTransitionInteractor$special$$inlined$map$12, FlowKt.transformLatest(this.this$0.getKeyguardInteractor().isKeyguardOccluded(), new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToGone$1$invokeSuspend$$inlined$flatMapLatest$1(this.this$0, null))));
            FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor2 = this.this$0;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(0);
            anonymousClass4.this$0 = fromAlternateBouncerTransitionInteractor2;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowFilterRelevantKeyguardState.collect(anonymousClass4, this) == coroutine_suspended) {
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
