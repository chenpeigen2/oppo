package com.google.android.material.carousel;

import android.view.View;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CarouselLayoutManager$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public /* synthetic */ CarouselLayoutManager f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        CarouselLayoutManager carouselLayoutManager = this.f$0;
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        CarouselLayoutManager$$ExternalSyntheticLambda1 carouselLayoutManager$$ExternalSyntheticLambda1 = new CarouselLayoutManager$$ExternalSyntheticLambda1();
        carouselLayoutManager$$ExternalSyntheticLambda1.f$0 = carouselLayoutManager;
        VarHandle.storeStoreFence();
        view.post(carouselLayoutManager$$ExternalSyntheticLambda1);
    }
}
