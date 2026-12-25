package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class COUILinearSmoothScroller extends RecyclerView.SmoothScroller {
    public final DisplayMetrics mDisplayMetrics;
    public RecyclerView.LayoutManager mLayoutManager;
    public float mMillisPerPixel;
    public boolean mPendingInitialRun;
    public COUIRecyclerView mRecyclerView;
    public final COUIAction mRecyclingAction;
    public boolean mRunning;
    public boolean mStarted;
    public PointF mTargetVector;
    public View mTargetView;
    public final LinearInterpolator mLinearInterpolator = new LinearInterpolator();
    public final DecelerateInterpolator mDecelerateInterpolator = new DecelerateInterpolator();
    public int mInterimTargetDx = 0;
    public int mInterimTargetDy = 0;
    public boolean mHasCalculatedMillisPerPixel = false;
    public int mTargetPosition = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class COUIAction extends RecyclerView.SmoothScroller.Action {
        public boolean mChanged;
        public int mConsecutiveUpdates;
        public int mDuration;
        public int mDx;
        public int mDy;
        public Interpolator mInterpolator;
        public int mJumpToPosition;

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.Action
        public final void jumpTo(int i) {
            super.mJumpToPosition = i;
            this.mJumpToPosition = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.Action
        public final void runIfNecessary(RecyclerView recyclerView) {
            if (!(recyclerView instanceof COUIRecyclerView)) {
                super.runIfNecessary(recyclerView);
                return;
            }
            int i = this.mJumpToPosition;
            if (i >= 0) {
                this.mJumpToPosition = -1;
                recyclerView.jumpToPositionForSmoothScroller(i);
                this.mChanged = false;
                return;
            }
            if (!this.mChanged) {
                this.mConsecutiveUpdates = 0;
                return;
            }
            if (this.mInterpolator != null && this.mDuration < 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("If you provide an interpolator, you must set a positive duration");
                return;
            }
            if (this.mDuration < 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("Scroll duration must be a positive number");
                return;
            }
            ((COUIRecyclerView) recyclerView).getViewFlinger().smoothScrollBy(this.mDx, this.mDy, this.mInterpolator, this.mDuration);
            int i2 = this.mConsecutiveUpdates + 1;
            this.mConsecutiveUpdates = i2;
            if (i2 > 10) {
                Log.e("LinearSmoothScroller", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
            }
            this.mChanged = false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.Action
        public void setDuration(int i) {
            super.setDuration(i);
            this.mDuration = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.Action
        public void setDx(int i) {
            super.setDx(i);
            this.mDx = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.Action
        public void setDy(int i) {
            super.setDy(i);
            this.mDy = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.Action
        public void setInterpolator(Interpolator interpolator) {
            super.setInterpolator(interpolator);
            this.mInterpolator = interpolator;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.Action
        public final void update(int i, int i2, Interpolator interpolator, int i3) {
            super.update(i, i2, interpolator, i3);
            this.mDx = i;
            this.mDy = i2;
            this.mDuration = i3;
            this.mInterpolator = interpolator;
            this.mChanged = true;
        }
    }

    public COUILinearSmoothScroller(Context context) {
        COUIAction cOUIAction = new COUIAction();
        cOUIAction.mJumpToPosition = -1;
        cOUIAction.mChanged = false;
        cOUIAction.mConsecutiveUpdates = 0;
        this.mRecyclingAction = cOUIAction;
        this.mDisplayMetrics = context.getResources().getDisplayMetrics();
    }

    private float getSpeedPerPixel() {
        if (!this.mHasCalculatedMillisPerPixel) {
            this.mMillisPerPixel = calculateSpeedPerPixel(this.mDisplayMetrics);
            this.mHasCalculatedMillisPerPixel = true;
        }
        return this.mMillisPerPixel;
    }

    public final int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            Path$$ExternalSyntheticBUOutline0.m("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            return 0;
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public final int calculateDxToMakeVisible(int i, View view) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null || !layoutManager.canScrollHorizontally()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return calculateDtToFit(layoutManager.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, layoutManager.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, layoutManager.getPaddingLeft(), layoutManager.getWidth() - layoutManager.getPaddingRight(), i);
    }

    public final int calculateDyToMakeVisible(View view, int i) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null || !layoutManager.canScrollVertically()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return calculateDtToFit(layoutManager.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutManager.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutManager.getPaddingTop(), layoutManager.getHeight() - layoutManager.getPaddingBottom(), i);
    }

    public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public final int calculateTimeForDeceleration(int i) {
        return (int) Math.ceil(calculateTimeForScrolling(i) / 0.3356f);
    }

    public int calculateTimeForScrolling(int i) {
        return (int) Math.ceil(Math.abs(i) * getSpeedPerPixel());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final View findViewByPosition(int i) {
        return this.mRecyclerView.mLayout.findViewByPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public int getChildCount() {
        return this.mRecyclerView.mLayout.getChildCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final int getChildPosition(View view) {
        return this.mRecyclerView.getChildLayoutPosition(view);
    }

    public int getHorizontalSnapPreference() {
        PointF pointF = this.mTargetVector;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.x;
        if (f == 0.0f) {
            return 0;
        }
        return f > 0.0f ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public RecyclerView.LayoutManager getLayoutManager() {
        return this.mLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public int getTargetPosition() {
        return this.mTargetPosition;
    }

    public int getVerticalSnapPreference() {
        PointF pointF = this.mTargetVector;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.y;
        if (f == 0.0f) {
            return 0;
        }
        return f > 0.0f ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final boolean isPendingInitialRun() {
        return this.mPendingInitialRun;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final boolean isRunning() {
        return this.mRunning;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onAnimation(int i, int i2) {
        PointF pointFComputeScrollVectorForPosition;
        COUIRecyclerView cOUIRecyclerView = this.mRecyclerView;
        int i3 = this.mTargetPosition;
        if (i3 == -1 || cOUIRecyclerView == null) {
            stopLinearScroller();
            return;
        }
        if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null && (pointFComputeScrollVectorForPosition = computeScrollVectorForPosition(i3)) != null) {
            float f = pointFComputeScrollVectorForPosition.x;
            if (f != 0.0f || pointFComputeScrollVectorForPosition.y != 0.0f) {
                cOUIRecyclerView.scrollStep((int) Math.signum(f), (int) Math.signum(pointFComputeScrollVectorForPosition.y), null);
            }
        }
        this.mPendingInitialRun = false;
        View view = this.mTargetView;
        COUIAction cOUIAction = this.mRecyclingAction;
        if (view != null) {
            if (this.mRecyclerView.getChildLayoutPosition(view) == this.mTargetPosition) {
                onTargetFound(this.mTargetView, cOUIRecyclerView.mState, cOUIAction);
                cOUIAction.runIfNecessary(cOUIRecyclerView);
                stopLinearScroller();
            } else {
                Log.e("LinearSmoothScroller", "Passed over target position while smooth scrolling.");
                this.mTargetView = null;
            }
        }
        if (this.mRunning) {
            onSeekTargetStep(i, i2, cOUIAction);
            boolean z = cOUIAction.mJumpToPosition >= 0;
            cOUIAction.runIfNecessary(cOUIRecyclerView);
            if (z && this.mRunning) {
                this.mPendingInitialRun = true;
                cOUIRecyclerView.getViewFlinger().postOnAnimation();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onChildAttachedToWindow(View view) {
        if (this.mRecyclerView.getChildLayoutPosition(view) == getTargetPosition()) {
            this.mTargetView = view;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onSeekTargetStep(int i, int i2, RecyclerView.SmoothScroller.Action action) {
        if (getChildCount() == 0) {
            stop();
            return;
        }
        int i3 = this.mInterimTargetDx;
        int i4 = i3 - i;
        if (i3 * i4 <= 0) {
            i4 = 0;
        }
        this.mInterimTargetDx = i4;
        int i5 = this.mInterimTargetDy;
        int i6 = i5 - i2;
        int i7 = i5 * i6 > 0 ? i6 : 0;
        this.mInterimTargetDy = i7;
        if (i4 == 0 && i7 == 0) {
            PointF pointFComputeScrollVectorForPosition = computeScrollVectorForPosition(getTargetPosition());
            if (pointFComputeScrollVectorForPosition != null) {
                if (pointFComputeScrollVectorForPosition.x != 0.0f || pointFComputeScrollVectorForPosition.y != 0.0f) {
                    float f = pointFComputeScrollVectorForPosition.y;
                    float fSqrt = (float) Math.sqrt((f * f) + (r4 * r4));
                    float f2 = pointFComputeScrollVectorForPosition.x / fSqrt;
                    pointFComputeScrollVectorForPosition.x = f2;
                    float f3 = pointFComputeScrollVectorForPosition.y / fSqrt;
                    pointFComputeScrollVectorForPosition.y = f3;
                    this.mTargetVector = pointFComputeScrollVectorForPosition;
                    this.mInterimTargetDx = (int) (f2 * 10000.0f);
                    this.mInterimTargetDy = (int) (f3 * 10000.0f);
                    action.update((int) (this.mInterimTargetDx * 1.2f), (int) (this.mInterimTargetDy * 1.2f), this.mLinearInterpolator, (int) (calculateTimeForScrolling(StageCoordinatorExt.MIRAGE_ID_BASE) * 1.2f));
                    return;
                }
            }
            action.jumpTo(getTargetPosition());
            stop();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onStop() {
        if (this.mRunning) {
            this.mInterimTargetDx = 0;
            this.mInterimTargetDy = 0;
            this.mTargetVector = null;
            this.mRunning = false;
            this.mRecyclerView.mState.mTargetPosition = -1;
            this.mTargetView = null;
            this.mTargetPosition = -1;
            this.mPendingInitialRun = false;
            this.mLayoutManager.onSmoothScrollerStopped(this);
            this.mLayoutManager = null;
            this.mRecyclerView = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
        int iCalculateDxToMakeVisible = calculateDxToMakeVisible(getHorizontalSnapPreference(), view);
        int iCalculateDyToMakeVisible = calculateDyToMakeVisible(view, getVerticalSnapPreference());
        int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDyToMakeVisible * iCalculateDyToMakeVisible) + (iCalculateDxToMakeVisible * iCalculateDxToMakeVisible)));
        if (iCalculateTimeForDeceleration > 0) {
            action.update(-iCalculateDxToMakeVisible, -iCalculateDyToMakeVisible, this.mDecelerateInterpolator, iCalculateTimeForDeceleration);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public void setTargetPosition(int i) {
        this.mTargetPosition = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void start(RecyclerView recyclerView, RecyclerView.LayoutManager layoutManager) {
        if (!(recyclerView instanceof COUIRecyclerView)) {
            super.start(recyclerView, layoutManager);
            return;
        }
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) recyclerView;
        cOUIRecyclerView.getViewFlinger().stop();
        if (this.mStarted) {
            Log.w("LinearSmoothScroller", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        this.mRecyclerView = cOUIRecyclerView;
        this.mLayoutManager = layoutManager;
        int i = this.mTargetPosition;
        if (i == -1) {
            Path$$ExternalSyntheticBUOutline0.m("Invalid target position");
            return;
        }
        cOUIRecyclerView.mState.mTargetPosition = i;
        this.mRunning = true;
        this.mPendingInitialRun = true;
        this.mTargetView = findViewByPosition(getTargetPosition());
        this.mRecyclerView.getViewFlinger().postOnAnimation();
        this.mStarted = true;
    }

    public final void stopLinearScroller() {
        if (this.mRunning) {
            this.mRunning = false;
            onStop();
            this.mRecyclerView.mState.mTargetPosition = -1;
            this.mTargetView = null;
            this.mTargetPosition = -1;
            this.mPendingInitialRun = false;
            this.mLayoutManager.onSmoothScrollerStopped(this);
            this.mLayoutManager = null;
            this.mRecyclerView = null;
        }
    }
}
