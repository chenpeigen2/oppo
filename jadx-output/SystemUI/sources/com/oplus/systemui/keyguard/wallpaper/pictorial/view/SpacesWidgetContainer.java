package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpacesWidgetContainer extends FrameLayout {
    private String contentId;
    public View spacesContainer;

    public /* synthetic */ SpacesWidgetContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void addWidgetsWithUserControls(String str, View view) {
        this.contentId = str;
        this.spacesContainer = view;
        removeAllViews();
        View view2 = this.spacesContainer;
        if (view2 == null) {
            view2 = null;
        }
        addView(view2, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    public SpacesWidgetContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public SpacesWidgetContainer(Context context) {
        this(context, null, 0, 6, null);
    }

    public SpacesWidgetContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.contentId = "";
    }
}
