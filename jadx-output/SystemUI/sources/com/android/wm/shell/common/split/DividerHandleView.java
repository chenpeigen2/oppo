package com.android.wm.shell.common.split;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.Interpolators;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DividerHandleView extends View {
    private static final Property<DividerHandleView, Integer> HEIGHT_PROPERTY;
    private static final Property<DividerHandleView, Integer> WIDTH_PROPERTY;
    private AnimatorSet mAnimator;
    private int mCurrentHeight;
    private int mCurrentWidth;
    private int mHeight;
    private boolean mHovering;
    private int mHoveringHeight;
    private int mHoveringWidth;
    private boolean mIsLeftRightSplit;
    private final Paint mPaint;
    private boolean mTouching;
    private int mTouchingHeight;
    private int mTouchingWidth;
    private int mWidth;

    static {
        Class<Integer> cls = Integer.class;
        WIDTH_PROPERTY = new Property<DividerHandleView, Integer>(cls, "width") { // from class: com.android.wm.shell.common.split.DividerHandleView.1
            @Override // android.util.Property
            public Integer get(DividerHandleView dividerHandleView) {
                return Integer.valueOf(dividerHandleView.mCurrentWidth);
            }

            @Override // android.util.Property
            public void set(DividerHandleView dividerHandleView, Integer num) {
                dividerHandleView.mCurrentWidth = num.intValue();
                dividerHandleView.invalidate();
            }
        };
        HEIGHT_PROPERTY = new Property<DividerHandleView, Integer>(cls, "height") { // from class: com.android.wm.shell.common.split.DividerHandleView.2
            @Override // android.util.Property
            public Integer get(DividerHandleView dividerHandleView) {
                return Integer.valueOf(dividerHandleView.mCurrentHeight);
            }

            @Override // android.util.Property
            public void set(DividerHandleView dividerHandleView, Integer num) {
                dividerHandleView.mCurrentHeight = num.intValue();
                dividerHandleView.invalidate();
            }
        };
    }

    public DividerHandleView(Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setColor(getResources().getColor(R.color.docked_divider_handle, null));
        paint.setAntiAlias(true);
        updateDimens();
    }

    private void animateToTarget(int i, int i2, boolean z) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, WIDTH_PROPERTY, this.mCurrentWidth, i);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(this, HEIGHT_PROPERTY, this.mCurrentHeight, i2);
        AnimatorSet animatorSet = new AnimatorSet();
        this.mAnimator = animatorSet;
        animatorSet.playTogether(objectAnimatorOfInt, objectAnimatorOfInt2);
        this.mAnimator.setDuration(z ? 150L : 200L);
        this.mAnimator.setInterpolator(z ? Interpolators.TOUCH_RESPONSE : Interpolators.FAST_OUT_SLOW_IN);
        this.mAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerHandleView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DividerHandleView.this.mAnimator = null;
            }
        });
        this.mAnimator.start();
    }

    private void setInputState(boolean z, boolean z2, int i, int i2) {
        AnimatorSet animatorSet = this.mAnimator;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.mAnimator = null;
        }
        if (z2) {
            if (!z) {
                i = this.mWidth;
            }
            if (!z) {
                i2 = this.mHeight;
            }
            animateToTarget(i, i2, z);
            return;
        }
        if (!z) {
            i = this.mWidth;
        }
        this.mCurrentWidth = i;
        if (!z) {
            i2 = this.mHeight;
        }
        this.mCurrentHeight = i2;
        invalidate();
    }

    private void updateDimens() throws Resources.NotFoundException {
        this.mWidth = getResources().getDimensionPixelSize(this.mIsLeftRightSplit ? R.dimen.split_divider_handle_height : R.dimen.split_divider_handle_width);
        int dimensionPixelSize = getResources().getDimensionPixelSize(this.mIsLeftRightSplit ? R.dimen.split_divider_handle_width : R.dimen.split_divider_handle_height);
        this.mHeight = dimensionPixelSize;
        int i = this.mWidth;
        this.mCurrentWidth = i;
        this.mCurrentHeight = dimensionPixelSize;
        this.mTouchingWidth = i > dimensionPixelSize ? i / 2 : i;
        this.mTouchingHeight = dimensionPixelSize > i ? dimensionPixelSize / 2 : dimensionPixelSize;
        this.mHoveringWidth = i > dimensionPixelSize ? (int) (i * 1.5f) : i;
        if (dimensionPixelSize > i) {
            dimensionPixelSize = (int) (dimensionPixelSize * 1.5f);
        }
        this.mHoveringHeight = dimensionPixelSize;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (this.mCurrentWidth / 2);
        int height = getHeight() / 2;
        int i = this.mCurrentHeight;
        float fMin = Math.min(this.mCurrentWidth, i) / 2;
        canvas.drawRoundRect(width, height - (i / 2), width + this.mCurrentWidth, r1 + this.mCurrentHeight, fMin, fMin, this.mPaint);
    }

    public void setColor(int i, boolean z) {
        this.mPaint.setColor(i);
        if (z) {
            invalidate();
        }
    }

    public void setHovering(boolean z, boolean z2) {
        if (z == this.mHovering) {
            return;
        }
        setInputState(z, z2, this.mHoveringWidth, this.mHoveringHeight);
        this.mHovering = z;
    }

    public void setIsLeftRightSplit(boolean z) throws Resources.NotFoundException {
        this.mIsLeftRightSplit = z;
        updateDimens();
    }

    public void setTouching(boolean z, boolean z2) {
        if (z == this.mTouching) {
            return;
        }
        setInputState(z, z2, this.mTouchingWidth, this.mTouchingHeight);
        this.mTouching = z;
    }
}
