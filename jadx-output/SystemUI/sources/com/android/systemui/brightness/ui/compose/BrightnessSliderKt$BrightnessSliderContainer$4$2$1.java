package com.android.systemui.brightness.ui.compose;

import android.content.Context;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class BrightnessSliderKt$BrightnessSliderContainer$4$2$1 extends FunctionReferenceImpl implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((BrightnessSliderViewModel) this.receiver).loadImage(((Number) obj).intValue(), (Context) obj2, (Continuation) obj3);
    }
}
