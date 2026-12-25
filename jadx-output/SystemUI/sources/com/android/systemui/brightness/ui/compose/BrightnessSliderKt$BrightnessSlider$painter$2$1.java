package com.android.systemui.brightness.ui.compose;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import com.android.systemui.biometrics.Utils;
import com.android.systemui.common.shared.model.Icon;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BrightnessSliderKt$BrightnessSlider$painter$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ State $iconRes$delegate;
    final /* synthetic */ Function3 $imageLoader;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrightnessSliderKt$BrightnessSlider$painter$2$1(Function3 function3, Context context, State state, Continuation continuation) {
        super(2, continuation);
        this.$imageLoader = function3;
        this.$context = context;
        this.$iconRes$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BrightnessSliderKt$BrightnessSlider$painter$2$1 brightnessSliderKt$BrightnessSlider$painter$2$1 = new BrightnessSliderKt$BrightnessSlider$painter$2$1(this.$imageLoader, this.$context, this.$iconRes$delegate, continuation);
        brightnessSliderKt$BrightnessSlider$painter$2$1.L$0 = obj;
        return brightnessSliderKt$BrightnessSlider$painter$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BrightnessSliderKt$BrightnessSlider$painter$2$1) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function3 function3 = this.$imageLoader;
            Integer numBoxInt = Boxing.boxInt(((Number) this.$iconRes$delegate.getValue()).intValue());
            Context context = this.$context;
            this.L$0 = produceStateScope;
            this.label = 1;
            obj = function3.invoke(numBoxInt, context, this);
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
        Icon.Loaded loaded = (Icon.Loaded) obj;
        if (loaded != null) {
            Bitmap bitmap = Utils.toBitmap(loaded.getDrawable());
            ImageBitmap imageBitmapAsImageBitmap = bitmap != null ? AndroidImageBitmap_androidKt.asImageBitmap(bitmap) : null;
            if (imageBitmapAsImageBitmap != null) {
                produceStateScope.setValue(new BitmapPainter(imageBitmapAsImageBitmap));
            }
        }
        return Unit.INSTANCE;
    }
}
