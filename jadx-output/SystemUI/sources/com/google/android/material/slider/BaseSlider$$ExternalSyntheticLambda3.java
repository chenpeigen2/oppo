package com.google.android.material.slider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BaseSlider$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ BaseSlider f$0;

    @Override // java.lang.Runnable
    public final void run() {
        BaseSlider baseSlider = this.f$0;
        int i = BaseSlider.$r8$clinit;
        baseSlider.setActiveThumbIndex(-1);
        baseSlider.invalidate();
    }
}
