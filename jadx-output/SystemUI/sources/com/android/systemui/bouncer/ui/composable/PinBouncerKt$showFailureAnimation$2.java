package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PinBouncerKt$showFailureAnimation$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<Animatable> $buttonScaleAnimatables;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinBouncerKt$showFailureAnimation$2(List list, Continuation continuation) {
        super(2, continuation);
        this.$buttonScaleAnimatables = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PinBouncerKt$showFailureAnimation$2 pinBouncerKt$showFailureAnimation$2 = new PinBouncerKt$showFailureAnimation$2(this.$buttonScaleAnimatables, continuation);
        pinBouncerKt$showFailureAnimation$2.L$0 = obj;
        return pinBouncerKt$showFailureAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PinBouncerKt$showFailureAnimation$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int i = 0;
        for (Object obj2 : this.$buttonScaleAnimatables) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            BuildersKt.launch$default(coroutineScope, null, null, new PinBouncerKt$showFailureAnimation$2$1$1((Animatable) obj2, i, null), 3);
            i = i2;
        }
        return Unit.INSTANCE;
    }
}
