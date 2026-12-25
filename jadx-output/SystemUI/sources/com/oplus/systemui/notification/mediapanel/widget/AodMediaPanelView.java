package com.oplus.systemui.notification.mediapanel.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.android.systemui.R;
import com.oplus.systemui.view.orientation.OrientationPanelLayout;
import com.oplusos.systemui.aod.mediapanel.AodMediaController$visibilityAggregatedListener$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class AodMediaPanelView extends OrientationPanelLayout {
    public final Drawable mProgressDrawable;
    public final int mProgressDrawableAlpha;
    public final int mProgressDrawableRadius;
    public float mProgressGoingFraction;
    public OnVisibilityAggregatedListener mVisibilityListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnVisibilityAggregatedListener {
    }

    public AodMediaPanelView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mProgressGoingFraction = 0.0f;
        this.mProgressDrawableAlpha = 255;
        setWillNotDraw(false);
        Drawable drawable = context.getDrawable(R.drawable.aod_media_calpuse_progress_bg);
        this.mProgressDrawable = drawable;
        this.mProgressDrawableRadius = context.getResources().getDimensionPixelSize(R.dimen.aod_media_panel_progress_drawable_radius);
        this.mProgressDrawableAlpha = drawable.getAlpha();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mProgressDrawable != null) {
            int width = getWidth();
            int height = getHeight();
            int i = (int) (width * this.mProgressGoingFraction);
            int i2 = this.mProgressDrawableRadius * 2;
            if (i <= 0 || i >= i2) {
                this.mProgressDrawable.setAlpha(this.mProgressDrawableAlpha);
            } else {
                this.mProgressDrawable.setAlpha((int) (((r3 * r2) * this.mProgressDrawableAlpha) / i2));
                i = i2;
            }
            boolean z = this.mHelper.isLayoutRtl;
            Drawable drawable = this.mProgressDrawable;
            if (z) {
                drawable.setBounds(width - i, 0, width, height);
            } else {
                drawable.setBounds(0, 0, i, height);
            }
            this.mProgressDrawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        OnVisibilityAggregatedListener onVisibilityAggregatedListener = this.mVisibilityListener;
        if (onVisibilityAggregatedListener != null) {
            ((AodMediaController$visibilityAggregatedListener$1) onVisibilityAggregatedListener).this$0.aodMediaAonController.onAodMediaVisibilityChanged(z);
        }
    }

    public void setOnVisibilityAggregatedListener(OnVisibilityAggregatedListener onVisibilityAggregatedListener) {
        this.mVisibilityListener = onVisibilityAggregatedListener;
    }

    public AodMediaPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AodMediaPanelView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public AodMediaPanelView(Context context) {
        this(context, null);
    }
}
