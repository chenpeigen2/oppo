package com.oplus.flexibletask.common;

import android.annotation.NonNull;
import android.graphics.Rect;
import android.view.SurfaceControl;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlexibleTaskPositionInfo {
    private float mFlexibleTaskCaptionViewMaxScale;
    public float mScale;
    private Rect mScaleRect;
    private SurfaceControl mSurfaceControl;
    private int mTaskId;

    public FlexibleTaskPositionInfo(@NonNull Rect rect, float f, SurfaceControl surfaceControl, int i) {
        Rect rect2 = new Rect();
        this.mScaleRect = rect2;
        this.mFlexibleTaskCaptionViewMaxScale = 1.0f;
        rect2.set(rect);
        this.mScale = f;
        this.mSurfaceControl = surfaceControl;
        this.mTaskId = i;
    }

    public FlexibleTaskPositionInfo copy() {
        return new FlexibleTaskPositionInfo(this.mScaleRect, this.mScale, this.mSurfaceControl, this.mTaskId);
    }

    public float getFlexibleTaskCaptionViewMaxScale() {
        return this.mFlexibleTaskCaptionViewMaxScale;
    }

    public Rect getScaleRect() {
        return new Rect(this.mScaleRect);
    }

    public SurfaceControl getSurfaceControl() {
        return this.mSurfaceControl;
    }

    public int getTaskId() {
        return this.mTaskId;
    }

    public void setFlexibleTaskCaptionViewMaxScale(float f) {
        this.mFlexibleTaskCaptionViewMaxScale = f;
    }

    public void setFlexibleTaskPositionInfo(Rect rect, float f) {
        this.mScaleRect.set(rect);
        this.mScale = f;
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    public void setScaleRect(Rect rect) {
        this.mScaleRect.set(rect);
    }

    public void setSurfaceControl(SurfaceControl surfaceControl) {
        this.mSurfaceControl = surfaceControl;
    }

    public void setTaskId(int i) {
        this.mTaskId = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FlexibleTaskPositionInfo{mScaleRect=");
        sb.append(this.mScaleRect);
        sb.append(", mScale=");
        sb.append(this.mScale);
        sb.append(", mSurfaceControl=");
        sb.append(this.mSurfaceControl);
        sb.append(", mFlexibleTaskCaptionViewMaxScale=");
        sb.append(this.mFlexibleTaskCaptionViewMaxScale);
        sb.append(", mTaskId=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mTaskId, '}');
    }

    public FlexibleTaskPositionInfo() {
        this.mScaleRect = new Rect();
        this.mFlexibleTaskCaptionViewMaxScale = 1.0f;
    }

    public FlexibleTaskPositionInfo(FlexibleTaskPositionInfo flexibleTaskPositionInfo) {
        Rect rect = new Rect();
        this.mScaleRect = rect;
        this.mFlexibleTaskCaptionViewMaxScale = 1.0f;
        rect.set(flexibleTaskPositionInfo.mScaleRect);
        this.mScale = flexibleTaskPositionInfo.mScale;
    }
}
