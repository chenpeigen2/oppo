package com.android.systemui.keyguard.domain.interactor;

import android.util.Log;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.EditModeState;
import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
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
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromPrimaryBouncerTransitionInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FromPrimaryBouncerTransitionInteractor this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            KeyguardState keyguardState;
            switch (this.$r8$classId) {
                case 0:
                    ((Boolean) obj).getClass();
                    if (((Boolean) this.this$0.communalSceneInteractor.isIdleOnCommunal().getValue()).booleanValue() || (r13 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.DREAMING, null, null, null, continuation, 14)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    }
                    break;
                case 1:
                    ((Boolean) obj).getClass();
                    FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor = this.this$0;
                    boolean zIsAwake = ((WakefulnessModel) fromPrimaryBouncerTransitionInteractor.getPowerInteractor().getDetailedWakefulness().getValue()).isAwake();
                    boolean zBooleanValue = ((Boolean) fromPrimaryBouncerTransitionInteractor.getKeyguardInteractor().isDreaming().getValue()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) fromPrimaryBouncerTransitionInteractor.communalSceneInteractor.isIdleOnCommunal().getValue()).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) fromPrimaryBouncerTransitionInteractor.getKeyguardInteractor().isKeyguardOccluded().getValue()).booleanValue();
                    boolean zIsV2FlagEnabled = fromPrimaryBouncerTransitionInteractor.communalSettingsInteractor.isV2FlagEnabled();
                    boolean z = zIsAwake && !zBooleanValue3 && ((Boolean) fromPrimaryBouncerTransitionInteractor.getKeyguardInteractor().isKeyguardDismissible().getValue()).booleanValue() && !((Boolean) fromPrimaryBouncerTransitionInteractor.getKeyguardInteractor().isKeyguardShowing().getValue()).booleanValue() && ((EditModeState) fromPrimaryBouncerTransitionInteractor.communalSceneInteractor.getEditModeState().getValue()) == null;
                    if (zIsAwake) {
                        keyguardState = (!zBooleanValue3 || zBooleanValue) ? z ? KeyguardState.GONE : (zIsV2FlagEnabled || !zBooleanValue2) ? zBooleanValue ? KeyguardState.DREAMING : (zIsV2FlagEnabled && zBooleanValue2) ? KeyguardState.GLANCEABLE_HUB : KeyguardState.LOCKSCREEN : KeyguardState.GLANCEABLE_HUB : KeyguardState.OCCLUDED;
                    } else {
                        Log.i("FromPrimaryBouncerTransitionInteractor", "Going back to sleeping state to correct an attempt to show bouncer");
                        keyguardState = (KeyguardState) fromPrimaryBouncerTransitionInteractor.getKeyguardInteractor().getAsleepKeyguardState().getValue();
                    }
                    KeyguardState keyguardState2 = keyguardState;
                    if (!zIsV2FlagEnabled || keyguardState2 == KeyguardState.GLANCEABLE_HUB || !zBooleanValue2) {
                        Object objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(this.this$0, keyguardState2, null, null, z ? "unlockedToGoneAfterUnocclude" : "", continuation, 6);
                        if (objStartTransitionTo$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                    } else {
                        CommunalSceneInteractor.changeScene$default(fromPrimaryBouncerTransitionInteractor.communalSceneInteractor, CommunalScenes.Blank, "bouncer no longer showing over GH", null, keyguardState2, 4);
                        break;
                    }
                    break;
                case 2:
                    ((Boolean) obj).getClass();
                    FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor2 = this.this$0;
                    FromPrimaryBouncerTransitionInteractor.Companion companion = FromPrimaryBouncerTransitionInteractor.Companion;
                    if (!((WakefulnessModel) fromPrimaryBouncerTransitionInteractor2.getPowerInteractor().getDetailedWakefulness().getValue()).isAsleep()) {
                        Log.i("FromPrimaryBouncerTransitionInteractor", "Skipping sleep transition: device already awake");
                        break;
                    } else if (!((Boolean) fromPrimaryBouncerTransitionInteractor2.communalSceneInteractor.isIdleOnCommunal().getValue()).booleanValue()) {
                        Object objStartTransitionTo$default2 = TransitionInteractor.startTransitionTo$default(fromPrimaryBouncerTransitionInteractor2, (KeyguardState) fromPrimaryBouncerTransitionInteractor2.getKeyguardInteractor().getAsleepKeyguardState().getValue(), null, null, "Sleep transition triggered", continuation, 6);
                        if (objStartTransitionTo$default2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                    } else {
                        CommunalSceneInteractor.changeScene$default(fromPrimaryBouncerTransitionInteractor2.communalSceneInteractor, CommunalScenes.Blank, "Sleep while primary bouncer showing over hub", null, (KeyguardState) fromPrimaryBouncerTransitionInteractor2.getKeyguardInteractor().getAsleepKeyguardState().getValue(), 4);
                        break;
                    }
                    break;
                default:
                    ((Boolean) obj).getClass();
                    Object objStartTransitionTo$default3 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.OCCLUDED, null, null, "OccludedFallback: Force transition to OCCLUDED when fully occluded (primaryBouncerShowing still true)", continuation, 6);
                    if (objStartTransitionTo$default3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1(FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromPrimaryBouncerTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor = this.this$0;
            Flow flowFilterRelevantKeyguardStateAnd = fromPrimaryBouncerTransitionInteractor.filterRelevantKeyguardStateAnd(fromPrimaryBouncerTransitionInteractor.getKeyguardInteractor().isDreaming(), new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToPrimaryBouncer$1$$ExternalSyntheticLambda0());
            FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor2 = this.this$0;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = fromPrimaryBouncerTransitionInteractor2;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowFilterRelevantKeyguardStateAnd.collect(anonymousClass2, this) == coroutine_suspended) {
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
