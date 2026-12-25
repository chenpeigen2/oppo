package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ActivityTransitionAnimator$OriginTransition$initAndRun$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function0 $onFailure;
    final /* synthetic */ Function0 $performAnimation;
    int label;
    final /* synthetic */ ActivityTransitionAnimator.OriginTransition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityTransitionAnimator$OriginTransition$initAndRun$1(Function0 function0, ActivityTransitionAnimator.OriginTransition originTransition, Function0 function02, Continuation continuation) {
        super(2, continuation);
        this.$onFailure = function0;
        this.this$0 = originTransition;
        this.$performAnimation = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ActivityTransitionAnimator$OriginTransition$initAndRun$1(this.$onFailure, this.this$0, this.$performAnimation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ActivityTransitionAnimator$OriginTransition$initAndRun$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ActivityTransitionAnimator$OriginTransition$initAndRun$1$success$1 activityTransitionAnimator$OriginTransition$initAndRun$1$success$1 = new ActivityTransitionAnimator$OriginTransition$initAndRun$1$success$1(this.this$0, this.$performAnimation, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(1000L, activityTransitionAnimator$OriginTransition$initAndRun$1$success$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Boolean bool = (Boolean) obj;
        if (!(bool != null ? bool.booleanValue() : false)) {
            this.$onFailure.invoke();
        }
        return Unit.INSTANCE;
    }
}
