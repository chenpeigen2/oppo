package com.android.systemui.flashlight.ui.composable;

import com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class FlashlightSliderKt$FlashlightSliderContainer$1$1$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FlashlightSliderViewModel) this.receiver).setFlashlightLevelTemporary(((Number) obj).intValue());
        return Unit.INSTANCE;
    }
}
