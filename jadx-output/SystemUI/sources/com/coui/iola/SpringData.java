package com.coui.iola;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SpringData {
    public float bounce;
    public float response;
    public float velocity;
    public static final Companion Companion = new Companion();
    private static final SpringData DEFAULT = new SpringData(0.0f, 0.45f, 0.0f);
    private static final SpringData BOUNCY = new SpringData(0.5f, 0.4f, 0.0f);
    private static final SpringData STIFF = new SpringData(-0.5f, 0.3f, 0.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final SpringData getBOUNCY() {
            return SpringData.BOUNCY;
        }

        public final SpringData getDEFAULT() {
            return SpringData.DEFAULT;
        }

        public final SpringData getSTIFF() {
            return SpringData.STIFF;
        }
    }

    public SpringData(float f, float f2, float f3) {
        this.bounce = f;
        this.response = f2;
        this.velocity = f3;
    }

    public final SpringData copy(float f, float f2, float f3) {
        return new SpringData(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpringData)) {
            return false;
        }
        SpringData springData = (SpringData) obj;
        return Float.compare(this.bounce, springData.bounce) == 0 && Float.compare(this.response, springData.response) == 0 && Float.compare(this.velocity, springData.velocity) == 0;
    }

    public final float getBounce() {
        return this.bounce;
    }

    public final float getDampingRatio() {
        return RangesKt___RangesKt.coerceIn(1.0f - (RangesKt___RangesKt.coerceIn(this.bounce, -1.0f, 1.0f) * 0.5f), 0.1f, 2.0f);
    }

    public final float getResponse() {
        return this.response;
    }

    public final float getStiffness() {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(this.response, 0.1f, 1.0f);
        return RangesKt___RangesKt.coerceIn(39.47f / (fCoerceIn * fCoerceIn), 100.0f, 10000.0f);
    }

    public final float getVelocity() {
        return this.velocity;
    }

    public final int hashCode() {
        return Float.hashCode(this.velocity) + ChangeSize$$ExternalSyntheticOutline0.m(this.response, Float.hashCode(this.bounce) * 31, 31);
    }

    public final void setBounce(float f) {
        this.bounce = f;
    }

    public final void setResponse(float f) {
        this.response = f;
    }

    public final void setVelocity(float f) {
        this.velocity = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SpringData(bounce=");
        sb.append(this.bounce);
        sb.append(", response=");
        sb.append(this.response);
        sb.append(", velocity=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.velocity, ')');
    }
}
