package com.coui.animatekit.progressive;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RubberbandConfig {
    public final float curveRatio;
    public final float maxDistancePx;

    public RubberbandConfig(float f, float f2) {
        this.curveRatio = f;
        this.maxDistancePx = f2;
    }

    public final RubberbandConfig copy(float f, float f2) {
        return new RubberbandConfig(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RubberbandConfig)) {
            return false;
        }
        RubberbandConfig rubberbandConfig = (RubberbandConfig) obj;
        return Float.compare(this.curveRatio, rubberbandConfig.curveRatio) == 0 && Float.compare(this.maxDistancePx, rubberbandConfig.maxDistancePx) == 0;
    }

    public final float getCurveRatio() {
        return this.curveRatio;
    }

    public final float getMaxDistancePx() {
        return this.maxDistancePx;
    }

    public final int hashCode() {
        return Float.hashCode(this.maxDistancePx) + (Float.hashCode(this.curveRatio) * 31);
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("RubberbandConfig(curveRatio=", this.curveRatio, ", maxDistancePx=", this.maxDistancePx, ")");
    }
}
