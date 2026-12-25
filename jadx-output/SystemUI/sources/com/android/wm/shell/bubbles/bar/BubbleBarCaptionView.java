package com.android.wm.shell.bubbles.bar;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleBarCaptionView extends FrameLayout {
    public static final int CAPTION_ELEVATION = 1;
    private int mBackgroundColor;
    private final View mBackgroundView;
    private final BubbleBarHandleView mHandleView;

    public BubbleBarCaptionView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        View view = new View(context);
        this.mBackgroundView = view;
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        BubbleBarHandleView bubbleBarHandleView = new BubbleBarHandleView(context);
        this.mHandleView = bubbleBarHandleView;
        bubbleBarHandleView.setId(R.id.bubble_bar_handle_view);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_handle_width), getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_handle_touch_height));
        layoutParams.gravity = 17;
        addView(bubbleBarHandleView, layoutParams);
        setBackgroundColor((context.getResources().getConfiguration().uiMode & 48) == 32 ? -16777216 : -1);
        setElevation(1.0f);
    }

    public int getBackgroundColor() {
        return this.mBackgroundColor;
    }

    public BubbleBarHandleView getHandleView() {
        return this.mHandleView;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        int i2 = i | (-16777216);
        View view = this.mBackgroundView;
        if (view == null || i2 == this.mBackgroundColor) {
            return;
        }
        view.setBackgroundColor(i2);
        this.mBackgroundColor = i2;
        if (this.mHandleView != null) {
            this.mHandleView.updateHandleColor(((double) Color.valueOf(i2).luminance()) < 0.5d, isAttachedToWindow());
        }
    }

    public BubbleBarCaptionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleBarCaptionView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleBarCaptionView(Context context) {
        this(context, null);
    }
}
