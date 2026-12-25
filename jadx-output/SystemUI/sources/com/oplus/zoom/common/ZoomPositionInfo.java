package com.oplus.zoom.common;

import android.graphics.Rect;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomPositionInfo {
    protected final String TAG;
    private float mScale;
    private Rect mScaleRect;

    public ZoomPositionInfo(ZoomPositionInfo zoomPositionInfo) {
        this.TAG = "ZoomStateManager-".concat(getClass().getSimpleName());
        Rect rect = new Rect();
        this.mScaleRect = rect;
        rect.set(zoomPositionInfo.mScaleRect);
        this.mScale = zoomPositionInfo.mScale;
    }

    public ZoomPositionInfo copy() {
        return new ZoomPositionInfo(this.mScaleRect, this.mScale);
    }

    public float getScale() {
        float f = this.mScale;
        if (f >= 0.0f) {
            return f;
        }
        LogD.e(this.TAG, "Zoom scale is less than 0, mScale = " + this.mScale);
        return ZoomParameterHelper.getInstance().getMinMiniZoomScale(false);
    }

    public Rect getScaleRect() {
        return new Rect(this.mScaleRect);
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    public void setScaleRect(Rect rect) {
        this.mScaleRect.set(rect);
    }

    public void setZoomPositionInfo(ZoomPositionInfo zoomPositionInfo) {
        this.mScaleRect.set(zoomPositionInfo.getScaleRect());
        this.mScale = zoomPositionInfo.getScale();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ZoomPositionInfo{mScaleRect=");
        sb.append(this.mScaleRect);
        sb.append(", mScale=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.mScale, '}');
    }

    public void setZoomPositionInfo(Rect rect, float f) {
        this.mScaleRect.set(rect);
        this.mScale = f;
    }

    public ZoomPositionInfo(Rect rect, float f) {
        this.TAG = "ZoomStateManager-".concat(getClass().getSimpleName());
        Rect rect2 = new Rect();
        this.mScaleRect = rect2;
        rect2.set(rect);
        this.mScale = f;
    }

    public ZoomPositionInfo() {
        this.TAG = "ZoomStateManager-".concat(getClass().getSimpleName());
        this.mScaleRect = new Rect();
    }
}
