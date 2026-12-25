package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FastScroller extends RecyclerView.ItemDecoration implements RecyclerView.OnItemTouchListener {
    public int mAnimationState;
    public int mDragState;
    public AnonymousClass1 mHideRunnable;
    public float mHorizontalDragX;
    public int[] mHorizontalRange;
    public int mHorizontalThumbCenterX;
    public StateListDrawable mHorizontalThumbDrawable;
    public int mHorizontalThumbHeight;
    public int mHorizontalThumbWidth;
    public Drawable mHorizontalTrackDrawable;
    public int mHorizontalTrackHeight;
    public int mMargin;
    public boolean mNeedHorizontalScrollbar;
    public boolean mNeedVerticalScrollbar;
    public AnonymousClass2 mOnScrollListener;
    public RecyclerView mRecyclerView;
    public int mRecyclerViewHeight;
    public int mRecyclerViewWidth;
    public int mScrollbarMinimumRange;
    public ValueAnimator mShowHideAnimator;
    public int mState;
    public float mVerticalDragY;
    public int[] mVerticalRange;
    public int mVerticalThumbCenterY;
    public StateListDrawable mVerticalThumbDrawable;
    public int mVerticalThumbHeight;
    public int mVerticalThumbWidth;
    public Drawable mVerticalTrackDrawable;
    public int mVerticalTrackWidth;
    public static final int[] PRESSED_STATE_SET = {R.attr.state_pressed};
    public static final int[] EMPTY_STATE_SET = new int[0];

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.recyclerview.widget.FastScroller$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ FastScroller this$0;

        @Override // java.lang.Runnable
        public final void run() {
            FastScroller fastScroller = this.this$0;
            int i = fastScroller.mAnimationState;
            if (i == 1) {
                fastScroller.mShowHideAnimator.cancel();
            } else if (i != 2) {
                return;
            }
            fastScroller.mAnimationState = 3;
            ValueAnimator valueAnimator = fastScroller.mShowHideAnimator;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            fastScroller.mShowHideAnimator.setDuration(500L);
            fastScroller.mShowHideAnimator.start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.recyclerview.widget.FastScroller$2, reason: invalid class name */
    public final class AnonymousClass2 extends RecyclerView.OnScrollListener {
        public /* synthetic */ FastScroller this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            FastScroller fastScroller = this.this$0;
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            int i3 = fastScroller.mScrollbarMinimumRange;
            int iComputeVerticalScrollRange = fastScroller.mRecyclerView.computeVerticalScrollRange();
            int i4 = fastScroller.mRecyclerViewHeight;
            fastScroller.mNeedVerticalScrollbar = iComputeVerticalScrollRange - i4 > 0 && i4 >= i3;
            int iComputeHorizontalScrollRange = fastScroller.mRecyclerView.computeHorizontalScrollRange();
            int i5 = fastScroller.mRecyclerViewWidth;
            boolean z = iComputeHorizontalScrollRange - i5 > 0 && i5 >= i3;
            fastScroller.mNeedHorizontalScrollbar = z;
            boolean z2 = fastScroller.mNeedVerticalScrollbar;
            if (!z2 && !z) {
                if (fastScroller.mState != 0) {
                    fastScroller.setState(0);
                    return;
                }
                return;
            }
            if (z2) {
                float f = i4;
                fastScroller.mVerticalThumbCenterY = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
                fastScroller.mVerticalThumbHeight = Math.min(i4, (i4 * i4) / iComputeVerticalScrollRange);
            }
            if (fastScroller.mNeedHorizontalScrollbar) {
                float f2 = iComputeHorizontalScrollOffset;
                float f3 = i5;
                fastScroller.mHorizontalThumbCenterX = (int) ((((f3 / 2.0f) + f2) * f3) / iComputeHorizontalScrollRange);
                fastScroller.mHorizontalThumbWidth = Math.min(i5, (i5 * i5) / iComputeHorizontalScrollRange);
            }
            int i6 = fastScroller.mState;
            if (i6 == 0 || i6 == 1) {
                fastScroller.setState(1);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimatorListener extends AnimatorListenerAdapter {
        public boolean mCanceled = false;

        public AnimatorListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.mCanceled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.mCanceled) {
                this.mCanceled = false;
                return;
            }
            float fFloatValue = ((Float) FastScroller.this.mShowHideAnimator.getAnimatedValue()).floatValue();
            FastScroller fastScroller = FastScroller.this;
            if (fFloatValue == 0.0f) {
                fastScroller.mAnimationState = 0;
                fastScroller.setState(0);
            } else {
                fastScroller.mAnimationState = 2;
                fastScroller.mRecyclerView.invalidate();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimatorUpdater implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ FastScroller this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            this.this$0.mVerticalThumbDrawable.setAlpha(iFloatValue);
            this.this$0.mVerticalTrackDrawable.setAlpha(iFloatValue);
            this.this$0.mRecyclerView.invalidate();
        }
    }

    private int[] getHorizontalRange() {
        int[] iArr = this.mHorizontalRange;
        int i = this.mMargin;
        iArr[0] = i;
        iArr[1] = this.mRecyclerViewWidth - i;
        return iArr;
    }

    private int[] getVerticalRange() {
        int[] iArr = this.mVerticalRange;
        int i = this.mMargin;
        iArr[0] = i;
        iArr[1] = this.mRecyclerViewHeight - i;
        return iArr;
    }

    public static int scrollTo(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 != 0) {
            int i5 = i - i3;
            int i6 = (int) (((f2 - f) / i4) * i5);
            int i7 = i2 + i6;
            if (i7 < i5 && i7 >= 0) {
                return i6;
            }
        }
        return 0;
    }

    public Drawable getHorizontalThumbDrawable() {
        return this.mHorizontalThumbDrawable;
    }

    public Drawable getHorizontalTrackDrawable() {
        return this.mHorizontalTrackDrawable;
    }

    public Drawable getVerticalThumbDrawable() {
        return this.mVerticalThumbDrawable;
    }

    public Drawable getVerticalTrackDrawable() {
        return this.mVerticalTrackDrawable;
    }

    public final boolean isPointInsideHorizontalThumb(float f, float f2) {
        if (f2 < this.mRecyclerViewHeight - this.mHorizontalThumbHeight) {
            return false;
        }
        int i = this.mHorizontalThumbCenterX;
        int i2 = this.mHorizontalThumbWidth;
        return f >= ((float) (i - (i2 / 2))) && f <= ((float) ((i2 / 2) + i));
    }

    public final boolean isPointInsideVerticalThumb(float f, float f2) {
        int i = this.mVerticalThumbWidth;
        if (this.mRecyclerView.getLayoutDirection() == 1) {
            if (f > i) {
                return false;
            }
        } else if (f < this.mRecyclerViewWidth - i) {
            return false;
        }
        int i2 = this.mVerticalThumbCenterY;
        int i3 = this.mVerticalThumbHeight / 2;
        return f2 >= ((float) (i2 - i3)) && f2 <= ((float) (i3 + i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.mRecyclerViewWidth != this.mRecyclerView.getWidth() || this.mRecyclerViewHeight != this.mRecyclerView.getHeight()) {
            this.mRecyclerViewWidth = this.mRecyclerView.getWidth();
            this.mRecyclerViewHeight = this.mRecyclerView.getHeight();
            setState(0);
            return;
        }
        if (this.mAnimationState != 0) {
            if (this.mNeedVerticalScrollbar) {
                int i = this.mRecyclerViewWidth;
                int i2 = this.mVerticalThumbWidth;
                int i3 = i - i2;
                int i4 = this.mVerticalThumbCenterY;
                int i5 = this.mVerticalThumbHeight;
                int i6 = i4 - (i5 / 2);
                this.mVerticalThumbDrawable.setBounds(0, 0, i2, i5);
                this.mVerticalTrackDrawable.setBounds(0, 0, this.mVerticalTrackWidth, this.mRecyclerViewHeight);
                if (this.mRecyclerView.getLayoutDirection() == 1) {
                    this.mVerticalTrackDrawable.draw(canvas);
                    canvas.translate(i2, i6);
                    canvas.scale(-1.0f, 1.0f);
                    this.mVerticalThumbDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i2, -i6);
                } else {
                    canvas.translate(i3, 0.0f);
                    this.mVerticalTrackDrawable.draw(canvas);
                    canvas.translate(0.0f, i6);
                    this.mVerticalThumbDrawable.draw(canvas);
                    canvas.translate(-i3, -i6);
                }
            }
            if (this.mNeedHorizontalScrollbar) {
                int i7 = this.mRecyclerViewHeight;
                int i8 = this.mHorizontalThumbHeight;
                int i9 = this.mHorizontalThumbCenterX;
                int i10 = this.mHorizontalThumbWidth;
                this.mHorizontalThumbDrawable.setBounds(0, 0, i10, i8);
                this.mHorizontalTrackDrawable.setBounds(0, 0, this.mRecyclerViewWidth, this.mHorizontalTrackHeight);
                canvas.translate(0.0f, i7 - i8);
                this.mHorizontalTrackDrawable.draw(canvas);
                canvas.translate(i9 - (i10 / 2), 0.0f);
                this.mHorizontalThumbDrawable.draw(canvas);
                canvas.translate(-r2, -r8);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.mState;
        if (i != 1) {
            return i == 2;
        }
        boolean zIsPointInsideVerticalThumb = isPointInsideVerticalThumb(motionEvent.getX(), motionEvent.getY());
        boolean zIsPointInsideHorizontalThumb = isPointInsideHorizontalThumb(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!zIsPointInsideVerticalThumb && !zIsPointInsideHorizontalThumb) {
            return false;
        }
        if (zIsPointInsideHorizontalThumb) {
            this.mDragState = 1;
            this.mHorizontalDragX = (int) motionEvent.getX();
        } else if (zIsPointInsideVerticalThumb) {
            this.mDragState = 2;
            this.mVerticalDragY = (int) motionEvent.getY();
        }
        setState(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void onTouchEvent(MotionEvent motionEvent) {
        if (this.mState == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zIsPointInsideVerticalThumb = isPointInsideVerticalThumb(motionEvent.getX(), motionEvent.getY());
            boolean zIsPointInsideHorizontalThumb = isPointInsideHorizontalThumb(motionEvent.getX(), motionEvent.getY());
            if (zIsPointInsideVerticalThumb || zIsPointInsideHorizontalThumb) {
                if (zIsPointInsideHorizontalThumb) {
                    this.mDragState = 1;
                    this.mHorizontalDragX = (int) motionEvent.getX();
                } else if (zIsPointInsideVerticalThumb) {
                    this.mDragState = 2;
                    this.mVerticalDragY = (int) motionEvent.getY();
                }
                setState(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.mState == 2) {
            this.mVerticalDragY = 0.0f;
            this.mHorizontalDragX = 0.0f;
            setState(1);
            this.mDragState = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.mState == 2) {
            show();
            if (this.mDragState == 1) {
                float x = motionEvent.getX();
                int[] horizontalRange = getHorizontalRange();
                float fMax = Math.max(horizontalRange[0], Math.min(horizontalRange[1], x));
                if (Math.abs(this.mHorizontalThumbCenterX - fMax) >= 2.0f) {
                    int iScrollTo = scrollTo(this.mHorizontalDragX, fMax, horizontalRange, this.mRecyclerView.computeHorizontalScrollRange(), this.mRecyclerView.computeHorizontalScrollOffset(), this.mRecyclerViewWidth);
                    if (iScrollTo != 0) {
                        this.mRecyclerView.scrollBy(iScrollTo, 0);
                    }
                    this.mHorizontalDragX = fMax;
                }
            }
            if (this.mDragState == 2) {
                float y = motionEvent.getY();
                int[] verticalRange = getVerticalRange();
                float fMax2 = Math.max(verticalRange[0], Math.min(verticalRange[1], y));
                if (Math.abs(this.mVerticalThumbCenterY - fMax2) < 2.0f) {
                    return;
                }
                int iScrollTo2 = scrollTo(this.mVerticalDragY, fMax2, verticalRange, this.mRecyclerView.computeVerticalScrollRange(), this.mRecyclerView.computeVerticalScrollOffset(), this.mRecyclerViewHeight);
                if (iScrollTo2 != 0) {
                    this.mRecyclerView.scrollBy(0, iScrollTo2);
                }
                this.mVerticalDragY = fMax2;
            }
        }
    }

    public void setState(int i) {
        AnonymousClass1 anonymousClass1 = this.mHideRunnable;
        if (i == 2 && this.mState != 2) {
            this.mVerticalThumbDrawable.setState(PRESSED_STATE_SET);
            this.mRecyclerView.removeCallbacks(anonymousClass1);
        }
        if (i == 0) {
            this.mRecyclerView.invalidate();
        } else {
            show();
        }
        if (this.mState == 2 && i != 2) {
            this.mVerticalThumbDrawable.setState(EMPTY_STATE_SET);
            this.mRecyclerView.removeCallbacks(anonymousClass1);
            this.mRecyclerView.postDelayed(anonymousClass1, 1200L);
        } else if (i == 1) {
            this.mRecyclerView.removeCallbacks(anonymousClass1);
            this.mRecyclerView.postDelayed(anonymousClass1, 1500L);
        }
        this.mState = i;
    }

    public final void show() {
        int i = this.mAnimationState;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.mShowHideAnimator.cancel();
            }
        }
        this.mAnimationState = 1;
        ValueAnimator valueAnimator = this.mShowHideAnimator;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.mShowHideAnimator.setDuration(500L);
        this.mShowHideAnimator.setStartDelay(0L);
        this.mShowHideAnimator.start();
    }
}
