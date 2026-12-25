package com.android.wm.shell.pip2.phone;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.MotionEvent;
import com.android.internal.policy.TaskResizingAlgorithm;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipDragToResizeHandler {
    private Context mContext;
    private int mDelta;
    private final Function<Rect, Rect> mMovementBoundsSupplier;
    private final PhonePipMenuController mPhonePipMenuController;
    private final PipBoundsAlgorithm mPipBoundsAlgorithm;
    private final PipBoundsState mPipBoundsState;
    private final PipResizeGestureHandler mPipResizeGestureHandler;
    private final PipScheduler mPipScheduler;
    private final Region mTmpRegion = new Region();
    private final Rect mDragCornerSize = new Rect();
    private final Rect mTmpTopLeftCorner = new Rect();
    private final Rect mTmpTopRightCorner = new Rect();
    private final Rect mTmpBottomLeftCorner = new Rect();
    private final Rect mTmpBottomRightCorner = new Rect();
    private final Rect mDisplayBounds = new Rect();

    public PipDragToResizeHandler(Context context, PipResizeGestureHandler pipResizeGestureHandler, PipBoundsState pipBoundsState, PhonePipMenuController phonePipMenuController, PipBoundsAlgorithm pipBoundsAlgorithm, PipScheduler pipScheduler, Function<Rect, Rect> function) {
        this.mContext = context;
        this.mPipResizeGestureHandler = pipResizeGestureHandler;
        this.mPipBoundsState = pipBoundsState;
        this.mPhonePipMenuController = phonePipMenuController;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipScheduler = pipScheduler;
        this.mMovementBoundsSupplier = function;
    }

    private void resetDragCorners() {
        Rect rect = this.mDragCornerSize;
        int i = this.mDelta;
        rect.set(0, 0, i, i);
        this.mTmpTopLeftCorner.set(this.mDragCornerSize);
        this.mTmpTopRightCorner.set(this.mDragCornerSize);
        this.mTmpBottomLeftCorner.set(this.mDragCornerSize);
        this.mTmpBottomRightCorner.set(this.mDragCornerSize);
    }

    private void setCtrlType(int i, int i2) {
        Rect bounds = this.mPipBoundsState.getBounds();
        int ctrlType = this.mPipResizeGestureHandler.getCtrlType();
        Rect rectApply = this.mMovementBoundsSupplier.apply(bounds);
        this.mDisplayBounds.set(rectApply.left, rectApply.top, bounds.width() + rectApply.right, bounds.height() + rectApply.bottom);
        if (this.mTmpTopLeftCorner.contains(i, i2)) {
            int i3 = bounds.top;
            Rect rect = this.mDisplayBounds;
            if (i3 != rect.top && bounds.left != rect.left) {
                ctrlType |= 5;
            }
        }
        if (this.mTmpTopRightCorner.contains(i, i2)) {
            int i4 = bounds.top;
            Rect rect2 = this.mDisplayBounds;
            if (i4 != rect2.top && bounds.right != rect2.right) {
                ctrlType |= 6;
            }
        }
        if (this.mTmpBottomRightCorner.contains(i, i2)) {
            int i5 = bounds.bottom;
            Rect rect3 = this.mDisplayBounds;
            if (i5 != rect3.bottom && bounds.right != rect3.right) {
                ctrlType |= 10;
            }
        }
        if (this.mTmpBottomLeftCorner.contains(i, i2)) {
            int i6 = bounds.bottom;
            Rect rect4 = this.mDisplayBounds;
            if (i6 != rect4.bottom && bounds.left != rect4.left) {
                ctrlType |= 9;
            }
        }
        this.mPipResizeGestureHandler.setCtrlType(ctrlType);
    }

    public boolean isWithinDragResizeRegion(int i, int i2) {
        Rect bounds = this.mPipBoundsState.getBounds();
        if (bounds == null) {
            return false;
        }
        resetDragCorners();
        Rect rect = this.mTmpTopLeftCorner;
        int i3 = bounds.left;
        int i4 = this.mDelta;
        rect.offset(i3 - ((i4 * 3) / 4), bounds.top - ((i4 * 3) / 4));
        Rect rect2 = this.mTmpTopRightCorner;
        int i5 = bounds.right;
        int i6 = this.mDelta;
        rect2.offset(i5 - (i6 / 4), bounds.top - ((i6 * 3) / 4));
        Rect rect3 = this.mTmpBottomLeftCorner;
        int i7 = bounds.left;
        int i8 = this.mDelta;
        rect3.offset(i7 - ((i8 * 3) / 4), bounds.bottom - (i8 / 4));
        Rect rect4 = this.mTmpBottomRightCorner;
        int i9 = bounds.right;
        int i10 = this.mDelta;
        rect4.offset(i9 - (i10 / 4), bounds.bottom - (i10 / 4));
        this.mTmpRegion.setEmpty();
        Region region = this.mTmpRegion;
        Rect rect5 = this.mTmpTopLeftCorner;
        Region.Op op = Region.Op.UNION;
        region.op(rect5, op);
        this.mTmpRegion.op(this.mTmpTopRightCorner, op);
        this.mTmpRegion.op(this.mTmpBottomLeftCorner, op);
        this.mTmpRegion.op(this.mTmpBottomRightCorner, op);
        return this.mTmpRegion.contains(i, i2);
    }

    public void onDragCornerResize(MotionEvent motionEvent, Rect rect, PointF pointF, Rect rect2, Point point, Point point2, float f) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            rect.setEmpty();
            int i = (int) x;
            int i2 = (int) y;
            boolean zIsWithinDragResizeRegion = isWithinDragResizeRegion(i, i2);
            this.mPipResizeGestureHandler.setAllowGesture(zIsWithinDragResizeRegion);
            if (zIsWithinDragResizeRegion) {
                setCtrlType(i, i2);
                pointF.set(x, y);
                rect2.set(this.mPipBoundsState.getBounds());
                return;
            }
            return;
        }
        if (this.mPipResizeGestureHandler.getAllowGesture()) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    boolean thresholdCrossed = this.mPipResizeGestureHandler.getThresholdCrossed();
                    if (!thresholdCrossed && Math.hypot(x - pointF.x, y - pointF.y) > f) {
                        this.mPipResizeGestureHandler.setThresholdCrossed(true);
                        pointF.set(x, y);
                        this.mPipResizeGestureHandler.pilferPointers();
                    }
                    if (thresholdCrossed) {
                        if (this.mPhonePipMenuController.isMenuVisible()) {
                            this.mPhonePipMenuController.hideMenu(0, false);
                        }
                        rect.set(TaskResizingAlgorithm.resizeDrag(x, y, pointF.x, pointF.y, this.mPipBoundsState.getBounds(), this.mPipResizeGestureHandler.getCtrlType(), point.x, point.y, point2, true, rect2.width() > rect2.height()));
                        this.mPipBoundsAlgorithm.transformBoundsToAspectRatio(rect, this.mPipBoundsState.getAspectRatio(), false, true);
                        this.mPipScheduler.scheduleUserResizePip(rect);
                        this.mPipBoundsState.setHasUserResizedPip(true);
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        return;
                    }
                    this.mPipResizeGestureHandler.setAllowGesture(false);
                    return;
                }
            }
            this.mPipResizeGestureHandler.finishResize();
        }
    }

    public void reloadResources(Context context) {
        this.mContext = context;
        this.mDelta = context.getResources().getDimensionPixelSize(R.dimen.pip_resize_edge_size);
    }
}
