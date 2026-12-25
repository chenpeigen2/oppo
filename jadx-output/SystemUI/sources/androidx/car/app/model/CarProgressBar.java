package androidx.car.app.model;

import androidx.car.app.annotations.CarProtocol;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@CarProtocol
/* loaded from: classes5.dex */
public final class CarProgressBar {
    private final CarColor mColor;
    private final float mProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Builder {
    }

    private CarProgressBar() {
        this.mProgress = 0.0f;
        this.mColor = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CarProgressBar)) {
            return false;
        }
        CarProgressBar carProgressBar = (CarProgressBar) obj;
        return this.mProgress == carProgressBar.mProgress && Objects.equals(this.mColor, carProgressBar.mColor);
    }

    public CarColor getColor() {
        return this.mColor;
    }

    public float getProgress() {
        return this.mProgress;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.mProgress), this.mColor);
    }

    public String toString() {
        return "[progress: " + this.mProgress + ", color: " + this.mColor + "]";
    }

    public CarProgressBar(Builder builder) {
        throw null;
    }
}
