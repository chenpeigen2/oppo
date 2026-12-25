package com.google.android.material.slider;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BaseSlider$$ExternalSyntheticLambda1 implements ViewTreeObserver.OnScrollChangedListener {
    public /* synthetic */ BaseSlider f$0;

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        BaseSlider baseSlider = this.f$0;
        int i = BaseSlider.$r8$clinit;
        baseSlider.updateLabels();
    }
}
