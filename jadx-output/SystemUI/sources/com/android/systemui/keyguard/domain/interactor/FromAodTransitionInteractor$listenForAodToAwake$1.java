package com.android.systemui.keyguard.domain.interactor;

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
final class FromAodTransitionInteractor$listenForAodToAwake$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromAodTransitionInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromAodTransitionInteractor$listenForAodToAwake$1$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ FromAodTransitionInteractor this$0;

        /* JADX WARN: Code restructure failed: missing block: B:60:0x01fe, code lost:
        
            if (com.android.systemui.keyguard.domain.interactor.TransitionInteractor.startTransitionTo$default(r0, r2, null, r6, "canWakeDirectlyToGone = true", r9, 2) == r3) goto L82;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x026e, code lost:
        
            if (com.android.systemui.keyguard.domain.interactor.TransitionInteractor.startTransitionTo$default(r0, r7, null, r2, "listen for aod to awake", r9, 2) == r3) goto L82;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x02ab, code lost:
        
            if (com.android.systemui.keyguard.domain.interactor.TransitionInteractor.startTransitionTo$default(r0, r2, null, null, "waking up and isOccluded=true", r9, 6) == r3) goto L82;
         */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00a0 A[PHI: r4 r8 r11 r12 r13 r14 r15
  0x00a0: PHI (r4v11 boolean) = (r4v5 boolean), (r4v13 boolean) binds: [B:39:0x0161, B:26:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r8v13 com.android.systemui.power.shared.model.WakefulnessModel) = 
  (r8v4 com.android.systemui.power.shared.model.WakefulnessModel)
  (r8v17 com.android.systemui.power.shared.model.WakefulnessModel)
 binds: [B:39:0x0161, B:26:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r11v8 boolean) = (r11v13 boolean), (r11v14 boolean) binds: [B:39:0x0161, B:26:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r12v9 boolean) = (r12v6 boolean), (r12v12 boolean) binds: [B:39:0x0161, B:26:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r13v9 boolean) = (r13v6 boolean), (r13v13 boolean) binds: [B:39:0x0161, B:26:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r14v9 com.android.systemui.keyguard.shared.model.BiometricUnlockMode) = 
  (r14v6 com.android.systemui.keyguard.shared.model.BiometricUnlockMode)
  (r14v14 com.android.systemui.keyguard.shared.model.BiometricUnlockMode)
 binds: [B:39:0x0161, B:26:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r15v5 com.android.systemui.keyguard.shared.model.TransitionStep) = 
  (r15v2 com.android.systemui.keyguard.shared.model.TransitionStep)
  (r15v10 com.android.systemui.keyguard.shared.model.TransitionStep)
 binds: [B:39:0x0161, B:26:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0184  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x01ba A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0205  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v16 */
        /* JADX WARN: Type inference failed for: r11v7, types: [boolean, int] */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(kotlin.Triple r26, kotlin.coroutines.Continuation r27) {
            /*
                Method dump skipped, instructions count: 692
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.FromAodTransitionInteractor$listenForAodToAwake$1.AnonymousClass3.emit(kotlin.Triple, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromAodTransitionInteractor$listenForAodToAwake$1(FromAodTransitionInteractor fromAodTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromAodTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromAodTransitionInteractor$listenForAodToAwake$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromAodTransitionInteractor$listenForAodToAwake$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Utils.Companion companion = Utils.Companion;
            FromAodTransitionInteractor fromAodTransitionInteractor = this.this$0;
            Flow flowSample = companion.sample(fromAodTransitionInteractor.filterRelevantKeyguardStateAnd(FlowKt.debounce(fromAodTransitionInteractor.getPowerInteractor().getDetailedWakefulness(), 50L), new FromAodTransitionInteractor$listenForAodToAwake$1$$ExternalSyntheticLambda0()), this.this$0.wakeToGoneInteractor.getCanWakeDirectlyToGone(), this.this$0.getKeyguardInteractor().primaryBouncerShowing);
            FromAodTransitionInteractor fromAodTransitionInteractor2 = this.this$0;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = fromAodTransitionInteractor2;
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
