package com.oplus.systemui.media.seedling.utils;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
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
final class FileUtil$convertDrawableToUri$drawableSecond$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ Drawable $drawable;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUtil$convertDrawableToUri$drawableSecond$1(Drawable drawable, Context context, Continuation continuation) {
        super(2, continuation);
        this.$drawable = drawable;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileUtil$convertDrawableToUri$drawableSecond$1(this.$drawable, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileUtil$convertDrawableToUri$drawableSecond$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        FileUtil fileUtil = FileUtil.INSTANCE;
        Drawable drawable = this.$drawable;
        fileUtil.getClass();
        Drawable drawableCopyForIndependentTint = FileUtil.copyForIndependentTint(drawable);
        drawableCopyForIndependentTint.setColorFilter(this.$context.getColor(R.color.media_seedling_button_second_color), PorterDuff.Mode.SRC_IN);
        return drawableCopyForIndependentTint;
    }
}
