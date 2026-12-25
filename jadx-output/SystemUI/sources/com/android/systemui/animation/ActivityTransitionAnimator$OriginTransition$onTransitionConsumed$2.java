package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ActivityTransitionAnimator$OriginTransition$onTransitionConsumed$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ActivityTransitionAnimator.OriginTransition this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.ActivityTransitionAnimator$OriginTransition$onTransitionConsumed$2$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((ActivityTransitionAnimator.OriginTransition) this.receiver).dispose();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityTransitionAnimator$OriginTransition$onTransitionConsumed$2(ActivityTransitionAnimator.OriginTransition originTransition, Continuation continuation) {
        super(2, continuation);
        this.this$0 = originTransition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ActivityTransitionAnimator$OriginTransition$onTransitionConsumed$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ActivityTransitionAnimator$OriginTransition$onTransitionConsumed$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.delegate == null) {
                Function1 createController = this.this$0.getCreateController();
                if (createController != null) {
                    this.label = 1;
                    obj = createController.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            Executor executor = this.this$0.mainExecutor;
            ActivityTransitionAnimator.OriginTransition originTransition = this.this$0;
            ActivityTransitionAnimator$OriginTransition$dispose$1 activityTransitionAnimator$OriginTransition$dispose$1 = new ActivityTransitionAnimator$OriginTransition$dispose$1(3);
            activityTransitionAnimator$OriginTransition$dispose$1.this$0 = originTransition;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$OriginTransition$dispose$1);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ActivityTransitionAnimator.Controller controller = (ActivityTransitionAnimator.Controller) obj;
        if (controller != null) {
            ActivityTransitionAnimator.OriginTransition originTransition2 = this.this$0;
            originTransition2.delegate = new ActivityTransitionAnimator.TransitionAnimationDelegate(originTransition2.mainExecutor, controller, this.this$0.callback, new ActivityTransitionAnimator.DelegatingAnimationCompletionListener(this.this$0.listener, new AnonymousClass1(0, this.this$0, ActivityTransitionAnimator.OriginTransition.class, "dispose", "dispose()V", 0)), this.this$0.transitionAnimator, this.this$0.disableWmTimeout, this.this$0.skipReparentTransaction);
            Executor executor2 = this.this$0.mainExecutor;
            ActivityTransitionAnimator.OriginTransition originTransition3 = this.this$0;
            ActivityTransitionAnimator$OriginTransition$dispose$1 activityTransitionAnimator$OriginTransition$dispose$12 = new ActivityTransitionAnimator$OriginTransition$dispose$1(3);
            activityTransitionAnimator$OriginTransition$dispose$12.this$0 = originTransition3;
            VarHandle.storeStoreFence();
            executor2.execute(activityTransitionAnimator$OriginTransition$dispose$12);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
