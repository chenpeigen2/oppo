package com.oplus.systemui.aod.aodclock.constant;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodOptions {
    public int mAodEnableEnergySaving;
    public int mAodEnableImmediate;
    public int mAodEnableTime;
    public int mAodSwitchEnable;
    public int mBeginHour;
    public int mBeginMin;
    public int mEndHour;
    public int mEndMin;
    public int mFullScreen;

    public AodOptions(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.mAodSwitchEnable = i;
        this.mAodEnableTime = i2;
        this.mAodEnableImmediate = i3;
        this.mAodEnableEnergySaving = i4;
        this.mBeginHour = i5;
        this.mBeginMin = i6;
        this.mEndHour = i7;
        this.mEndMin = i8;
        this.mFullScreen = i9;
    }

    public final AodOptions copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        return new AodOptions(i, i2, i3, i4, i5, i6, i7, i8, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AodOptions)) {
            return false;
        }
        AodOptions aodOptions = (AodOptions) obj;
        return this.mAodSwitchEnable == aodOptions.mAodSwitchEnable && this.mAodEnableTime == aodOptions.mAodEnableTime && this.mAodEnableImmediate == aodOptions.mAodEnableImmediate && this.mAodEnableEnergySaving == aodOptions.mAodEnableEnergySaving && this.mBeginHour == aodOptions.mBeginHour && this.mBeginMin == aodOptions.mBeginMin && this.mEndHour == aodOptions.mEndHour && this.mEndMin == aodOptions.mEndMin && this.mFullScreen == aodOptions.mFullScreen;
    }

    public final int getMAodEnableEnergySaving() {
        return this.mAodEnableEnergySaving;
    }

    public final int getMAodEnableImmediate() {
        return this.mAodEnableImmediate;
    }

    public final int getMAodEnableTime() {
        return this.mAodEnableTime;
    }

    public final int getMAodSwitchEnable() {
        return this.mAodSwitchEnable;
    }

    public final int getMBeginHour() {
        return this.mBeginHour;
    }

    public final int getMBeginMin() {
        return this.mBeginMin;
    }

    public final int getMEndHour() {
        return this.mEndHour;
    }

    public final int getMEndMin() {
        return this.mEndMin;
    }

    public final int getMFullScreen() {
        return this.mFullScreen;
    }

    public final int hashCode() {
        return Integer.hashCode(this.mFullScreen) + MonoSpline$$ExternalSyntheticOutline0.m(this.mEndMin, MonoSpline$$ExternalSyntheticOutline0.m(this.mEndHour, MonoSpline$$ExternalSyntheticOutline0.m(this.mBeginMin, MonoSpline$$ExternalSyntheticOutline0.m(this.mBeginHour, MonoSpline$$ExternalSyntheticOutline0.m(this.mAodEnableEnergySaving, MonoSpline$$ExternalSyntheticOutline0.m(this.mAodEnableImmediate, MonoSpline$$ExternalSyntheticOutline0.m(this.mAodEnableTime, Integer.hashCode(this.mAodSwitchEnable) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setMAodEnableEnergySaving(int i) {
        this.mAodEnableEnergySaving = i;
    }

    public final void setMAodEnableImmediate(int i) {
        this.mAodEnableImmediate = i;
    }

    public final void setMAodEnableTime(int i) {
        this.mAodEnableTime = i;
    }

    public final void setMAodSwitchEnable(int i) {
        this.mAodSwitchEnable = i;
    }

    public final void setMBeginHour(int i) {
        this.mBeginHour = i;
    }

    public final void setMBeginMin(int i) {
        this.mBeginMin = i;
    }

    public final void setMEndHour(int i) {
        this.mEndHour = i;
    }

    public final void setMEndMin(int i) {
        this.mEndMin = i;
    }

    public final void setMFullScreen(int i) {
        this.mFullScreen = i;
    }

    public String toString() {
        int i = this.mAodSwitchEnable;
        int i2 = this.mAodEnableTime;
        int i3 = this.mAodEnableImmediate;
        int i4 = this.mAodEnableEnergySaving;
        int i5 = this.mBeginHour;
        int i6 = this.mBeginMin;
        int i7 = this.mEndHour;
        int i8 = this.mEndMin;
        int i9 = this.mFullScreen;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("AodOptions(mAodSwitchEnable=", i, i2, ", mAodEnableTime=", ", mAodEnableImmediate=");
        RectList$$ExternalSyntheticOutline0.m(i3, i4, ", mAodEnableEnergySaving=", ", mBeginHour=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i5, i6, ", mBeginMin=", ", mEndHour=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i7, i8, ", mEndMin=", ", mFullScreen=", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(i9, ")", sbM);
    }

    public /* synthetic */ AodOptions() {
        this(0, 0, 0, 0, -1, -1, -1, -1, 0);
    }
}
