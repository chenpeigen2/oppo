package com.android.compose.animation.scene.transformation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SeekSharedElementToValueUntilReleaseKt$seekSharedElementToValueUntilRelease$1$1$trigger$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AnimationSpec $animationSpec;
    final /* synthetic */ Object $targetValue;
    final /* synthetic */ Animatable $triggerAnimatable;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekSharedElementToValueUntilReleaseKt$seekSharedElementToValueUntilRelease$1$1$trigger$1(Animatable animatable, Object obj, AnimationSpec animationSpec, Continuation continuation) {
        super(2, continuation);
        this.$triggerAnimatable = animatable;
        this.$targetValue = obj;
        this.$animationSpec = animationSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SeekSharedElementToValueUntilReleaseKt$seekSharedElementToValueUntilRelease$1$1$trigger$1(this.$triggerAnimatable, this.$targetValue, this.$animationSpec, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SeekSharedElementToValueUntilReleaseKt$seekSharedElementToValueUntilRelease$1$1$trigger$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable animatable = this.$triggerAnimatable;
            Object obj2 = this.$targetValue;
            AnimationSpec animationSpec = this.$animationSpec;
            this.label = 1;
            if (Animatable.animateTo$default(animatable, obj2, animationSpec, null, null, this, 12) == coroutine_suspended) {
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
