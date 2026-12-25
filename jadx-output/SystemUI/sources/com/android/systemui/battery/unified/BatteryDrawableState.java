package com.android.systemui.battery.unified;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BatteryDrawableState {
    public static final Companion Companion = new Companion();
    private static final BatteryDrawableState DefaultInitialState = new BatteryDrawableState(50, false, ColorProfile.None, null);
    private final Drawable attribution;
    private final ColorProfile color;
    public final int level;
    public final boolean showPercent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final BatteryDrawableState getDefaultInitialState() {
            return BatteryDrawableState.DefaultInitialState;
        }
    }

    public BatteryDrawableState(int i, boolean z, ColorProfile colorProfile, Drawable drawable) {
        this.level = i;
        this.showPercent = z;
        this.color = colorProfile;
        this.attribution = drawable;
    }

    public final ColorProfile component3() {
        return this.color;
    }

    public final Drawable component4() {
        return this.attribution;
    }

    public final BatteryDrawableState copy(int i, boolean z, ColorProfile colorProfile, Drawable drawable) {
        return new BatteryDrawableState(i, z, colorProfile, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryDrawableState)) {
            return false;
        }
        BatteryDrawableState batteryDrawableState = (BatteryDrawableState) obj;
        return this.level == batteryDrawableState.level && this.showPercent == batteryDrawableState.showPercent && this.color == batteryDrawableState.color && Intrinsics.areEqual(this.attribution, batteryDrawableState.attribution);
    }

    public final Drawable getAttribution() {
        return this.attribution;
    }

    public final ColorProfile getColor() {
        return this.color;
    }

    public final int getLevel() {
        return this.level;
    }

    public final boolean getShowPercent() {
        return this.showPercent;
    }

    public final boolean hasForegroundContent() {
        return this.showPercent || this.attribution != null;
    }

    public final int hashCode() {
        int iHashCode = (this.color.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.level) * 31, 31, this.showPercent)) * 31;
        Drawable drawable = this.attribution;
        return iHashCode + (drawable == null ? 0 : drawable.hashCode());
    }

    public String toString() {
        ColorProfile colorProfile = this.color;
        Drawable drawable = this.attribution;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("BatteryDrawableState(level=", this.level, ", showPercent=", ", color=", this.showPercent);
        sbM.append(colorProfile);
        sbM.append(", attribution=");
        sbM.append(drawable);
        sbM.append(")");
        return sbM.toString();
    }
}
