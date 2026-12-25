package com.coui.appcompat.tablayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUITabView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ COUITabView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        COUITabLayout cOUITabLayout = this.f$0.mCOUITabLayout;
        cOUITabLayout.mTabAlreadyMeasure = false;
        cOUITabLayout.mTabStrip.requestLayout();
    }
}
