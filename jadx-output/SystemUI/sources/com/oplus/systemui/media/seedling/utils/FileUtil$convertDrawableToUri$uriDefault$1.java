package com.oplus.systemui.media.seedling.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class FileUtil$convertDrawableToUri$uriDefault$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $actionCount;
    final /* synthetic */ String $actionName;
    final /* synthetic */ Context $context;
    final /* synthetic */ Drawable $drawableDefault;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUtil$convertDrawableToUri$uriDefault$1(Context context, Drawable drawable, String str, int i, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$drawableDefault = drawable;
        this.$actionName = str;
        this.$actionCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileUtil$convertDrawableToUri$uriDefault$1(this.$context, this.$drawableDefault, this.$actionName, this.$actionCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileUtil$convertDrawableToUri$uriDefault$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return FileUtil.access$convertDrawableToBitmap(this.$context, this.$drawableDefault, this.$actionName, this.$actionCount, false);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
