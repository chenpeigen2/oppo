package com.oplus.systemui.keyguard.clockstyle;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class KeyguardStyleClockControllerImpl$loadDeepSceneryImage$3$2$4 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<Bitmap> $localDeepSceneryBitmap;
    int label;
    final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardStyleClockControllerImpl$loadDeepSceneryImage$3$2$4(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardStyleClockControllerImpl;
        this.$localDeepSceneryBitmap = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardStyleClockControllerImpl$loadDeepSceneryImage$3$2$4(this.this$0, this.$localDeepSceneryBitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardStyleClockControllerImpl$loadDeepSceneryImage$3$2$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.deepSceneryBitmap = this.$localDeepSceneryBitmap.element;
        KeyguardStyleClockControllerImpl.access$addDeepSceneryImageView(this.this$0);
        this.this$0.setDeepSceneryBrightness();
        return Unit.INSTANCE;
    }
}
