package com.android.wm.shell.splitscreen;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SnapTargetTemp {
    private final boolean isDismissTarget;
    private final int position;
    private final float proportion;

    public SnapTargetTemp(int i, float f, boolean z) {
        this.position = i;
        this.proportion = f;
        this.isDismissTarget = z;
    }

    public static /* synthetic */ SnapTargetTemp copy$default(SnapTargetTemp snapTargetTemp, int i, float f, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = snapTargetTemp.position;
        }
        if ((i2 & 2) != 0) {
            f = snapTargetTemp.proportion;
        }
        if ((i2 & 4) != 0) {
            z = snapTargetTemp.isDismissTarget;
        }
        return snapTargetTemp.copy(i, f, z);
    }

    public final int component1() {
        return this.position;
    }

    public final float component2() {
        return this.proportion;
    }

    public final boolean component3() {
        return this.isDismissTarget;
    }

    public final SnapTargetTemp copy(int i, float f, boolean z) {
        return new SnapTargetTemp(i, f, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SnapTargetTemp)) {
            return false;
        }
        SnapTargetTemp snapTargetTemp = (SnapTargetTemp) obj;
        return this.position == snapTargetTemp.position && Float.compare(this.proportion, snapTargetTemp.proportion) == 0 && this.isDismissTarget == snapTargetTemp.isDismissTarget;
    }

    public final int getPosition() {
        return this.position;
    }

    public final float getProportion() {
        return this.proportion;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isDismissTarget) + ChangeSize$$ExternalSyntheticOutline0.m(this.proportion, Integer.hashCode(this.position) * 31, 31);
    }

    public final boolean isDismissTarget() {
        return this.isDismissTarget;
    }

    public String toString() {
        int i = this.position;
        float f = this.proportion;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "SnapTargetTemp(position=", ", proportion=", ", isDismissTarget="), this.isDismissTarget);
    }
}
