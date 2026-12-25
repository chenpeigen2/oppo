package com.android.wm.shell.bubbles.bar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.annotation.Nullable;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.animation.IntProperty;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleBarHandleView extends View {
    private static final long COLOR_CHANGE_DURATION = 120;
    private static final IntProperty HANDLE_COLOR = new IntProperty("handleColor") { // from class: com.android.wm.shell.bubbles.bar.BubbleBarHandleView.1
        @Override // android.util.Property
        public Integer get(BubbleBarHandleView bubbleBarHandleView) {
            return Integer.valueOf(bubbleBarHandleView.getHandleColor());
        }

        @Override // androidx.core.animation.IntProperty
        public void setValue(BubbleBarHandleView bubbleBarHandleView, int i) {
            bubbleBarHandleView.setHandleColor(i);
        }
    };
    private final ArgbEvaluator mArgbEvaluator;

    @Nullable
    private ObjectAnimator mColorChangeAnim;
    private float mCurrentHandleHeight;
    private float mCurrentHandleWidth;
    private int mHandleColor;
    private final int mHandleDarkColor;
    private final float mHandleHeight;
    private final int mHandleLightColor;
    final Paint mHandlePaint;
    private final float mHandleWidth;

    public BubbleBarHandleView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Paint paint = new Paint();
        this.mHandlePaint = paint;
        this.mArgbEvaluator = ArgbEvaluator.getInstance();
        paint.setFlags(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0);
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_handle_height);
        this.mHandleHeight = dimensionPixelSize;
        float dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_handle_width);
        this.mHandleWidth = dimensionPixelSize2;
        this.mHandleLightColor = getContext().getColor(R.color.bubble_bar_expanded_view_handle_light);
        this.mHandleDarkColor = getContext().getColor(R.color.bubble_bar_expanded_view_handle_dark);
        this.mCurrentHandleHeight = dimensionPixelSize;
        this.mCurrentHandleWidth = dimensionPixelSize2;
        setContentDescription(getResources().getString(R.string.handle_text));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHandleColor(int i) {
        this.mHandlePaint.setColor(i);
        invalidate();
    }

    private void setHandleProperties(float f, float f2, int i) {
        this.mCurrentHandleHeight = f2;
        this.mCurrentHandleWidth = f;
        this.mHandlePaint.setColor(i);
        invalidate();
    }

    public void animateHandleForMenu(float f, float f2, float f3, int i) {
        float f4 = f3 * f;
        setHandleProperties((f2 * f) + this.mHandleWidth, this.mHandleHeight + f4, ((Integer) this.mArgbEvaluator.evaluate(f, Integer.valueOf(this.mHandleColor), Integer.valueOf(i))).intValue());
        setTranslationY(f4 / 2.0f);
    }

    public int getHandleColor() {
        return this.mHandlePaint.getColor();
    }

    public int getHandleHeight() {
        return (int) this.mHandleHeight;
    }

    public int getHandlePaddingTop() {
        return (getHeight() - getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_handle_height)) / 2;
    }

    public int getHandleWidth() {
        return (int) this.mHandleWidth;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float f = this.mCurrentHandleWidth;
        float f2 = (width - f) / 2.0f;
        float f3 = f2 + f;
        float f4 = this.mCurrentHandleHeight;
        float height = (int) ((getHeight() / 2.0f) - (f4 / 2.0f));
        float f5 = f4 / 2.0f;
        canvas.drawRoundRect(f2, height, f3, height + f4, f5, f5, this.mHandlePaint);
    }

    public void restoreAnimationDefaults() {
        setHandleProperties(this.mHandleWidth, this.mHandleHeight, this.mHandleColor);
        setTranslationY(0.0f);
    }

    public void updateHandleColor(boolean z, boolean z2) {
        int i = z ? this.mHandleLightColor : this.mHandleDarkColor;
        if (i == this.mHandleColor) {
            return;
        }
        this.mHandleColor = i;
        ObjectAnimator objectAnimator = this.mColorChangeAnim;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (!z2) {
            setHandleColor(i);
            return;
        }
        ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(this, HANDLE_COLOR, i);
        this.mColorChangeAnim = objectAnimatorOfArgb;
        objectAnimatorOfArgb.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarHandleView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BubbleBarHandleView.this.mColorChangeAnim = null;
            }
        });
        this.mColorChangeAnim.setDuration(COLOR_CHANGE_DURATION);
        this.mColorChangeAnim.start();
    }

    public BubbleBarHandleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleBarHandleView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleBarHandleView(Context context) {
        this(context, null);
    }
}
