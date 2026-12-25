package com.android.wm.shell.splitscreen;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm$$ExternalSyntheticOutline0;
import com.oplus.splitscreen.SplitToggleHelper;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SplitControlBarTouchState {
    public static final int CHANGE_AREA = 2;
    private static final boolean DEBUG = false;
    private static final int HORIZONTAL_SPLIT = 2;
    public static final int RECOVER_AREA = 0;
    public static final int REPLACE_AREA = 1;
    private static final String TAG = "SplitControlBarTouchState";
    private static final float TRANSFORM_ZOOM_AREA_HEIGHT_RATIO_FOLDER = 0.222f;
    private static final float TRANSFORM_ZOOM_AREA_HEIGHT_RATIO_HORIZONTAL = 0.311f;
    private static final float TRANSFORM_ZOOM_AREA_HEIGHT_RATIO_VERTICAL = 0.366f;
    private static final float TRANSFORM_ZOOM_AREA_WIDTH_RATIO_FOLDER = 0.15f;
    private static final float TRANSFORM_ZOOM_AREA_WIDTH_RATIO_HORIZONTAL = 0.041f;
    public static final int UP_AREA = 3;
    private static final float ZOOMCROP_HORIZONTAL_SCALE_FOLDER = 0.288f;
    private static final float ZOOMCROP_VERTICAL_SCALE_FOLDER = 0.618f;
    private static final float ZOOM_LIMIT_SCALE = 0.25f;
    private static final float ZOOM_SCALE_FOR_FOLDER = 0.675f;
    private int mActivePointerId;
    private int mTouchArea;
    private final ViewConfiguration mViewConfig;
    private WindowManager mWm;
    private OplusZoomInfo mZoomInfo;
    private final PointF mDownTouch = new PointF();
    private final PointF mDownDelta = new PointF();
    private final PointF mLastTouch = new PointF();
    private final PointF mLastDelta = new PointF();
    private boolean mIsDragging = false;
    private boolean mVerticalState = true;
    private Point mScreenSize = new Point();
    private Rect mSplitToZoomRegion = new Rect();
    private Rect mRecoveryRegion = new Rect();
    private Rect mReplaceRegion = new Rect();
    private Rect mUpRegion = new Rect();
    private Rect mBottomRegion = new Rect();
    private Rect mLeftRegion = new Rect();
    private Rect mRightRegion = new Rect();
    private boolean mHotAreaChange = false;

    public SplitControlBarTouchState(ViewConfiguration viewConfiguration, WindowManager windowManager) {
        this.mViewConfig = viewConfiguration;
        this.mWm = windowManager;
        windowManager.getDefaultDisplay().getRealSize(this.mScreenSize);
        Point point = this.mScreenSize;
        this.mZoomInfo = new OplusZoomInfo(point.x, point.y);
    }

    private void adjustTouchState(int i, int i2) {
        if (this.mSplitToZoomRegion.contains(i, i2)) {
            this.mTouchArea = 2;
            this.mHotAreaChange = true;
            changeHotArea();
        } else if (this.mRecoveryRegion.contains(i, i2)) {
            this.mTouchArea = 0;
        } else if (this.mReplaceRegion.contains(i, i2)) {
            this.mTouchArea = 1;
        }
    }

    private void adjustTransformationArea() {
        this.mWm.getDefaultDisplay().getRealSize(this.mScreenSize);
        Point point = this.mScreenSize;
        this.mZoomInfo = new OplusZoomInfo(point.x, point.y);
        Point point2 = this.mScreenSize;
        int i = point2.x;
        int i2 = point2.y;
        if (SplitToggleHelper.getInstance().mIsFoldDevice && !SplitToggleHelper.getInstance().mIsFlipDevice) {
            if (i < i2) {
                this.mVerticalState = true;
            } else {
                this.mVerticalState = false;
            }
            float f = i2;
            this.mSplitToZoomRegion.set(0, (int) (TRANSFORM_ZOOM_AREA_HEIGHT_RATIO_FOLDER * f), i, i2);
            if (DividerOrientation.isForceHorizontalDivisionMode()) {
                int i3 = (int) (f * TRANSFORM_ZOOM_AREA_HEIGHT_RATIO_VERTICAL);
                int i4 = i2 - i3;
                this.mUpRegion.set(0, 0, i, i3);
                this.mBottomRegion.set(0, i4, i, i2);
                this.mSplitToZoomRegion.set(0, i3, i, i4);
                return;
            }
            return;
        }
        if (i < i2) {
            this.mVerticalState = true;
            int i5 = (int) (i2 * TRANSFORM_ZOOM_AREA_HEIGHT_RATIO_VERTICAL);
            int i6 = i2 - i5;
            this.mUpRegion.set(0, 0, i, i5);
            this.mBottomRegion.set(0, i6, i, i2);
            this.mSplitToZoomRegion.set(0, i5, i, i6);
            return;
        }
        this.mVerticalState = false;
        int i7 = (int) (i * TRANSFORM_ZOOM_AREA_WIDTH_RATIO_HORIZONTAL);
        int i8 = i / 2;
        this.mLeftRegion.set(0, 0, i8, i2);
        this.mRightRegion.set(i8, 0, i, i2);
        this.mSplitToZoomRegion.set(i7, (int) (i2 * TRANSFORM_ZOOM_AREA_HEIGHT_RATIO_HORIZONTAL), i - i7, i2);
    }

    private void changeHotArea() {
        if (this.mHotAreaChange && SplitToggleHelper.getInstance().mIsFoldDevice && !SplitToggleHelper.getInstance().mIsFlipDevice && !DividerOrientation.isForceHorizontalDivisionMode()) {
            Point point = this.mScreenSize;
            int i = point.x;
            int i2 = point.y;
            int i3 = (int) (i2 * TRANSFORM_ZOOM_AREA_HEIGHT_RATIO_FOLDER);
            int i4 = (int) (i * TRANSFORM_ZOOM_AREA_WIDTH_RATIO_HORIZONTAL);
            this.mSplitToZoomRegion.set(i4, i3, i - i4, i2);
        }
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + TAG);
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mActivePointerId=");
        StringBuilder sbM = PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(sb, this.mActivePointerId, printWriter, strM, "mDownTouch=");
        sbM.append(this.mDownTouch);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mDownDelta=" + this.mDownDelta);
        printWriter.println(strM + "mLastTouch=" + this.mLastTouch);
        printWriter.println(strM + "mLastDelta=" + this.mLastDelta);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM);
        sb2.append("mIsDragging=");
        OplusLockIconView$$ExternalSyntheticOutline0.m(sb2, this.mIsDragging, printWriter);
    }

    public int getDisplayHeight() {
        return this.mScreenSize.y;
    }

    public int getDisplayWidth() {
        return this.mScreenSize.x;
    }

    public PointF getDownTouchDelta() {
        return this.mDownDelta;
    }

    public PointF getDownTouchPosition() {
        return this.mDownTouch;
    }

    public PointF getLastTouchDelta() {
        return this.mLastDelta;
    }

    public PointF getLastTouchPosition() {
        return this.mLastTouch;
    }

    public int getTouchArea() {
        return this.mTouchArea;
    }

    public OplusZoomInfo getZoomInfo() {
        return this.mZoomInfo;
    }

    public boolean isDragging() {
        return this.mIsDragging;
    }

    public void onTouchEvent(MotionEvent motionEvent) {
        int iMin = this.mScreenSize.y - ((int) (Math.min(r0.x, r1) * 0.16875f));
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mActivePointerId = motionEvent.getPointerId(0);
            Fragment$5$$ExternalSyntheticOutline0.m(this.mActivePointerId, TAG, new StringBuilder("Setting active pointer id on DOWN: "));
            adjustTransformationArea();
            this.mLastTouch.set(motionEvent.getRawX(), motionEvent.getRawY());
            this.mDownTouch.set(this.mLastTouch);
            this.mIsDragging = false;
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                if (iFindPointerIndex == -1) {
                    ListPopupWindow$$ExternalSyntheticOutline0.m(this.mActivePointerId, TAG, new StringBuilder("Invalid active pointer id on MOVE: "));
                    return;
                }
                float rawX = motionEvent.getRawX(iFindPointerIndex);
                float rawY = motionEvent.getRawY(iFindPointerIndex);
                if (SplitToggleHelper.getInstance().mIsFoldDevice && !DividerOrientation.isForceHorizontalDivisionMode() && !SplitToggleHelper.getInstance().mIsFlipDevice) {
                    float f = iMin;
                    if (rawY >= f) {
                        rawY = f;
                    }
                }
                PointF pointF = this.mLastDelta;
                PointF pointF2 = this.mLastTouch;
                pointF.set(rawX - pointF2.x, rawY - pointF2.y);
                PointF pointF3 = this.mDownDelta;
                PointF pointF4 = this.mDownTouch;
                pointF3.set(rawX - pointF4.x, rawY - pointF4.y);
                if (!this.mIsDragging && this.mDownDelta.length() > this.mViewConfig.getScaledTouchSlop()) {
                    this.mIsDragging = true;
                }
                if (this.mIsDragging) {
                    adjustTouchState((int) rawX, (int) rawY);
                }
                this.mLastTouch.set(rawX, rawY);
                return;
            }
            if (actionMasked == 3) {
                Log.d(TAG, "ACTION_CANCEL");
                this.mTouchArea = 3;
                resetHotAreaState();
                return;
            } else if (actionMasked != 6) {
                return;
            }
        }
        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.mActivePointerId);
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        if (pointerId != this.mActivePointerId) {
            ListPopupWindow$$ExternalSyntheticOutline0.m(this.mActivePointerId, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(pointerId, "Invalid active pointer id on UP: ", " mActivePointerId:"));
            return;
        }
        float rawX2 = motionEvent.getRawX(iFindPointerIndex2);
        float rawY2 = motionEvent.getRawY(iFindPointerIndex2);
        if (SplitToggleHelper.getInstance().mIsFoldDevice && !DividerOrientation.isForceHorizontalDivisionMode() && !SplitToggleHelper.getInstance().mIsFlipDevice) {
            float f2 = iMin;
            if (rawY2 >= f2) {
                rawY2 = f2;
            }
        }
        this.mLastTouch.set(rawX2, rawY2);
        Fragment$5$$ExternalSyntheticOutline0.m(this.mActivePointerId, TAG, new StringBuilder("ACTION_UP mActivePointerId:"));
        this.mTouchArea = 3;
        resetHotAreaState();
    }

    public void reset() {
        this.mIsDragging = false;
    }

    public void resetHotAreaState() {
        this.mHotAreaChange = false;
    }

    public void setRecoveryAndReplaceArea(Rect rect, Rect rect2, Rect rect3) {
        boolean z;
        if (!SplitToggleHelper.getInstance().mIsFoldDevice || SplitToggleHelper.getInstance().mIsFlipDevice) {
            if (this.mVerticalState) {
                z = rect.top == 0;
                this.mRecoveryRegion.set(z ? this.mUpRegion : this.mBottomRegion);
                this.mReplaceRegion.set(z ? this.mBottomRegion : this.mUpRegion);
                return;
            } else {
                z = rect.left == 0;
                this.mRecoveryRegion.set(z ? this.mLeftRegion : this.mRightRegion);
                this.mReplaceRegion.set(z ? this.mRightRegion : this.mLeftRegion);
                return;
            }
        }
        this.mRecoveryRegion.set(rect);
        this.mReplaceRegion.set(rect2);
        if (DividerOrientation.isForceHorizontalDivisionMode()) {
            z = rect.top == 0;
            this.mRecoveryRegion.set(z ? this.mUpRegion : this.mBottomRegion);
            this.mReplaceRegion.set(z ? this.mBottomRegion : this.mUpRegion);
        }
        Point point = this.mScreenSize;
        Rect rect4 = new Rect(0, 0, (int) (point.x * ZOOMCROP_HORIZONTAL_SCALE_FOLDER), (int) (point.y * ZOOMCROP_VERTICAL_SCALE_FOLDER));
        int iWidth = (rect.width() - rect4.width()) / 2;
        rect3.set(iWidth, 0, rect4.width() + iWidth, rect4.height());
    }
}
