package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.zoom.common.ZoomParameterHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OplusZoomInfo {
    private static final float ZOOM_LANDSCAPE_RATIO = 1.4444444f;
    private static final float ZOOM_RATIO = 1.6666666f;
    private int mLongSide;
    private int mShortSide;
    private Rect mVerticalAppInVerticalScreenBounds = new Rect();
    private Rect mHorizontalAppInVerticalScreenBounds = new Rect();
    private Rect mVerticalAppInHorizontalScreenBounds = new Rect();
    private Rect mHorizontalAppInHorizontalScreenBounds = new Rect();

    public OplusZoomInfo(int i, int i2) {
        initialZoomInfo(i, i2);
    }

    private void initialZoomInfo(int i, int i2) {
        this.mShortSide = Math.min(i, i2);
        this.mLongSide = Math.max(i, i2);
        if (!SplitToggleHelper.getInstance().mIsFoldDevice || SplitToggleHelper.getInstance().mIsFlipDevice) {
            Rect rect = this.mVerticalAppInVerticalScreenBounds;
            int i3 = this.mShortSide;
            rect.set(0, 0, i3, (int) (i3 * 1.6666666f));
            Rect rect2 = this.mHorizontalAppInVerticalScreenBounds;
            int i4 = this.mShortSide;
            rect2.set(0, 0, (int) (i4 * 1.6666666f), i4);
            Rect rect3 = this.mVerticalAppInHorizontalScreenBounds;
            int i5 = this.mShortSide;
            rect3.set(0, 0, i5, (int) (i5 * ZOOM_LANDSCAPE_RATIO));
            Rect rect4 = this.mHorizontalAppInHorizontalScreenBounds;
            int i6 = this.mShortSide;
            rect4.set(0, 0, (int) (i6 * 1.6666666f), i6);
            return;
        }
        Rect rect5 = this.mVerticalAppInVerticalScreenBounds;
        int i7 = this.mShortSide;
        rect5.set(0, 0, (int) (i7 / 1.6666666f), i7);
        Rect rect6 = this.mHorizontalAppInVerticalScreenBounds;
        int i8 = this.mShortSide;
        rect6.set(0, 0, i8, (int) (i8 / 1.6666666f));
        Rect rect7 = this.mVerticalAppInHorizontalScreenBounds;
        int i9 = this.mShortSide;
        rect7.set(0, 0, (int) (i9 / 1.6666666f), i9);
        Rect rect8 = this.mHorizontalAppInHorizontalScreenBounds;
        int i10 = this.mShortSide;
        rect8.set(0, 0, i10, (int) (i10 / 1.6666666f));
    }

    public Rect getHorizontalAppInHorizontalScreenBounds() {
        return this.mHorizontalAppInHorizontalScreenBounds;
    }

    public Rect getHorizontalAppInVerticalScreenBounds() {
        return this.mHorizontalAppInVerticalScreenBounds;
    }

    public Rect getVerticalAppInHorizontalScreenBounds() {
        return this.mVerticalAppInHorizontalScreenBounds;
    }

    public Rect getVerticalAppInVerticalScreenBounds() {
        return this.mVerticalAppInVerticalScreenBounds;
    }

    public Rect getZoomRect(int i, int i2, boolean z) {
        return i <= i2 ? !z ? this.mVerticalAppInVerticalScreenBounds : this.mHorizontalAppInVerticalScreenBounds : !z ? this.mVerticalAppInHorizontalScreenBounds : this.mHorizontalAppInHorizontalScreenBounds;
    }

    public float getZoomScale(int i, int i2, boolean z) {
        return !z ? ZoomParameterHelper.getInstance().getDefaultZoomScale(false) : ZoomParameterHelper.getInstance().getDefaultZoomScale(true);
    }

    public boolean isFixedOrientationLandscape(StageTaskListener stageTaskListener) {
        ActivityManager.RunningTaskInfo runningTaskInfoValueAt;
        int i;
        int i2;
        int i3 = -2;
        if (stageTaskListener != null && stageTaskListener.mRootTaskInfo != null && stageTaskListener.mChildrenTaskInfo.size() != 0 && stageTaskListener.mRootTaskInfo.topActivityInfo != null && (runningTaskInfoValueAt = stageTaskListener.mChildrenTaskInfo.valueAt(stageTaskListener.getChildCount() - 1)) != null) {
            Configuration configuration = runningTaskInfoValueAt.configuration;
            if (configuration == null || (i = configuration.orientation) == -2 || i == -1) {
                i = -2;
            }
            i3 = (i != -2 || (i2 = stageTaskListener.mRootTaskInfo.topActivityInfo.screenOrientation) == -2 || i2 == -1) ? i : i2;
        }
        return i3 == 0 || i3 == 6 || i3 == 8 || i3 == 11;
    }
}
