package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.FromOccludedTransitionInteractor$listenForOccludedToGone$1;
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
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FromOccludedTransitionInteractor$listenForOccludedToLockscreenOrHub$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromOccludedTransitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromOccludedTransitionInteractor$listenForOccludedToLockscreenOrHub$2(FromOccludedTransitionInteractor fromOccludedTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromOccludedTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromOccludedTransitionInteractor$listenForOccludedToLockscreenOrHub$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromOccludedTransitionInteractor$listenForOccludedToLockscreenOrHub$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FromOccludedTransitionInteractor fromOccludedTransitionInteractor = this.this$0;
            Flow flowFilterRelevantKeyguardStateAnd = fromOccludedTransitionInteractor.filterRelevantKeyguardStateAnd(Utils.Companion.sample(fromOccludedTransitionInteractor.getKeyguardInteractor().isKeyguardOccluded(), this.this$0.getKeyguardInteractor().isKeyguardShowing(), this.this$0.communalInteractor.isIdleOnCommunal(), this.this$0.communalInteractor.getShowCommunalFromOccluded(), this.this$0.communalInteractor.getDreamFromOccluded()), new FromOccludedTransitionInteractor$listenForOccludedToLockscreenOrHub$2$$ExternalSyntheticLambda0());
            FromOccludedTransitionInteractor fromOccludedTransitionInteractor2 = this.this$0;
            FromOccludedTransitionInteractor$listenForOccludedToGone$1.AnonymousClass2 anonymousClass2 = new FromOccludedTransitionInteractor$listenForOccludedToGone$1.AnonymousClass2(3);
            anonymousClass2.this$0 = fromOccludedTransitionInteractor2;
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
