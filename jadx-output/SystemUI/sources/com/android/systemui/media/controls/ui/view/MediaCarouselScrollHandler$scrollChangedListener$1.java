package com.android.systemui.media.controls.ui.view;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaCarouselScrollHandler$scrollChangedListener$1 implements View.OnScrollChangeListener {
    public /* synthetic */ MediaCarouselScrollHandler this$0;

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        if (this.this$0.getPlayerWidthPlusPadding() == 0) {
            return;
        }
        int iAbs = Math.abs(this.this$0.scrollView.getRelativeScrollX());
        this.this$0.getExt().onMediaScrollingChangedEx(iAbs / this.this$0.getPlayerWidthPlusPadding(), iAbs % this.this$0.getPlayerWidthPlusPadding(), i);
    }
}
