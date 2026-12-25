package com.android.systemui.statusbar.notification.animation;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScaleState {
    public static final Companion Companion = new Companion();
    private static final ScaleState INVALID = new ScaleState(1.0f, 1.0f);
    public final float scaleX;
    public final float scaleY;

    public ScaleState(float f, float f2) {
        this.scaleX = f;
        this.scaleY = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScaleState)) {
            return false;
        }
        ScaleState scaleState = (ScaleState) obj;
        return Float.compare(this.scaleX, scaleState.scaleX) == 0 && Float.compare(this.scaleY, scaleState.scaleY) == 0;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final int hashCode() {
        return Float.hashCode(this.scaleY) + (Float.hashCode(this.scaleX) * 31);
    }

    public final ScaleState plus(ScaleState scaleState) {
        return new ScaleState(this.scaleX * scaleState.scaleX, this.scaleY * scaleState.scaleY);
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("ScaleState(scaleX=", this.scaleX, ", scaleY=", this.scaleY, ")");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ScaleState getINVALID() {
            return ScaleState.INVALID;
        }

        public final ScaleState invoke(float f, float f2) {
            return (f == 1.0f && f2 == 1.0f) ? getINVALID() : new ScaleState(f, f2);
        }

        public final ScaleState invoke(float f) {
            if (f == 1.0f) {
                return getINVALID();
            }
            return new ScaleState(f, f);
        }
    }
}
