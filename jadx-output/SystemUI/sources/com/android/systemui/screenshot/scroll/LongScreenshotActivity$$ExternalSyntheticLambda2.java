package com.android.systemui.screenshot.scroll;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LongScreenshotActivity$$ExternalSyntheticLambda2 implements View.OnLayoutChangeListener {
    public /* synthetic */ LongScreenshotActivity f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        LongScreenshotActivity longScreenshotActivity = this.f$0;
        int i9 = LongScreenshotActivity.$r8$clinit;
        longScreenshotActivity.updateImageDimensions();
    }
}
