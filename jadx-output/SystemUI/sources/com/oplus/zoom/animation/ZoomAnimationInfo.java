package com.oplus.zoom.animation;

import android.graphics.Rect;
import android.view.animation.Interpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomAnimationInfo {
    protected long duration;
    protected float finishAlpha;
    protected Rect finishRect;
    protected float finishScale;
    protected Interpolator interpolator;
    protected String mCallPkg;
    protected boolean mIsLandScape;
    protected float startAlpha;
    protected Rect startRect;
    protected float startScale;
    protected int type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        protected long duration;
        protected Rect finishRect;
        protected float finishScale;
        protected Interpolator interpolator;
        protected boolean mIsLandScape;
        protected Rect startRect;
        protected float startScale;
        protected int type;
        protected float startAlpha = 1.0f;
        protected float finishAlpha = 1.0f;

        public ZoomAnimationInfo build() {
            return new ZoomAnimationInfo(this.type, this.startScale, this.finishScale, this.startRect, this.finishRect, this.startAlpha, this.finishAlpha, this.duration, this.interpolator);
        }

        public Builder setDuration(long j) {
            this.duration = j;
            return this;
        }

        public Builder setFinishAlpha(float f) {
            this.finishAlpha = f;
            return this;
        }

        public Builder setFinishRect(Rect rect) {
            this.finishRect = rect;
            return this;
        }

        public Builder setFinishScale(float f) {
            this.finishScale = f;
            return this;
        }

        public Builder setInterpolator(Interpolator interpolator) {
            this.interpolator = interpolator;
            return this;
        }

        public Builder setIsLandScape(boolean z) {
            this.mIsLandScape = z;
            return this;
        }

        public Builder setStartAlpha(float f) {
            this.startAlpha = f;
            return this;
        }

        public Builder setStartRect(Rect rect) {
            this.startRect = rect;
            return this;
        }

        public Builder setStartScale(float f) {
            this.startScale = f;
            return this;
        }

        public Builder setType(int i) {
            this.type = i;
            return this;
        }
    }

    public ZoomAnimationInfo(int i, float f, float f2, Rect rect, Rect rect2, float f3, float f4, long j, Interpolator interpolator) {
        this.type = i;
        this.startScale = f;
        this.finishScale = f2;
        this.startRect = rect;
        this.finishRect = rect2;
        this.startAlpha = f3;
        this.finishAlpha = f4;
        this.interpolator = interpolator;
        this.duration = j;
    }

    public String getCallPkg() {
        return this.mCallPkg;
    }

    public long getDuration() {
        return this.duration;
    }

    public float getFinishAlpha() {
        return this.finishAlpha;
    }

    public Rect getFinishRect() {
        return this.finishRect;
    }

    public float getFinishScale() {
        return this.finishScale;
    }

    public Interpolator getInterpolator() {
        return this.interpolator;
    }

    public float getStartAlpha() {
        return this.startAlpha;
    }

    public Rect getStartRect() {
        return this.startRect;
    }

    public float getStartScale() {
        return this.startScale;
    }

    public int getType() {
        return this.type;
    }

    public boolean isLandScape() {
        return this.mIsLandScape;
    }

    public void setCallPkg(String str) {
        this.mCallPkg = str;
    }

    public void setIsLandScape(boolean z) {
        this.mIsLandScape = z;
    }

    public String toString() {
        return "ZoomAnimationInfo{type=" + this.type + ", startScale=" + this.startScale + ", finishScale=" + this.finishScale + ", startRect=" + this.startRect + ", finishRect=" + this.finishRect + ", startAlpha=" + this.startAlpha + ", finishAlpha=" + this.finishAlpha + ", duration=" + this.duration + '}';
    }
}
