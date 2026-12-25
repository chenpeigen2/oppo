package com.android.systemui.statusbar.events.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.android.systemui.RegionInterceptingFrameLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyDotView extends FrameLayout implements RegionInterceptingFrameLayout.RegionInterceptableView {
    private final Rect boundsRect;

    public PrivacyDotView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.boundsRect = new Rect();
    }

    @Override // com.android.systemui.RegionInterceptingFrameLayout.RegionInterceptableView
    public Region getInterceptRegion() {
        this.boundsRect.setEmpty();
        getBoundsOnScreen(this.boundsRect);
        return new Region(this.boundsRect);
    }

    @Override // com.android.systemui.RegionInterceptingFrameLayout.RegionInterceptableView
    public final boolean shouldInterceptTouch() {
        return getVisibility() == 0;
    }
}
