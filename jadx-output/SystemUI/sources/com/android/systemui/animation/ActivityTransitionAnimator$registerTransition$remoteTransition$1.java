package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ActivityTransitionAnimator$registerTransition$remoteTransition$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ ActivityTransitionAnimator.ControllerFactory $controllerFactory;
    final /* synthetic */ boolean $isLaunch;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityTransitionAnimator$registerTransition$remoteTransition$1(ActivityTransitionAnimator.ControllerFactory controllerFactory, boolean z, Continuation continuation) {
        super(1, continuation);
        this.$controllerFactory = controllerFactory;
        this.$isLaunch = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new ActivityTransitionAnimator$registerTransition$remoteTransition$1(this.$controllerFactory, this.$isLaunch, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ActivityTransitionAnimator$registerTransition$remoteTransition$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ActivityTransitionAnimator.ControllerFactory controllerFactory = this.$controllerFactory;
        boolean z = this.$isLaunch;
        this.label = 1;
        Object objCreateController = controllerFactory.createController(z, this);
        return objCreateController == coroutine_suspended ? coroutine_suspended : objCreateController;
    }
}
