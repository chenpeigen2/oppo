package com.android.systemui.statusbar.chips.ui.view;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysuiMeasureSpec {
    public final int specInt;

    public SysuiMeasureSpec(int i) {
        this.specInt = i;
    }

    public final SysuiMeasureSpec copy(int i) {
        return new SysuiMeasureSpec(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SysuiMeasureSpec) && this.specInt == ((SysuiMeasureSpec) obj).specInt;
    }

    public final int getSpecInt() {
        return this.specInt;
    }

    public final int hashCode() {
        return Integer.hashCode(this.specInt);
    }

    public String toString() {
        return ActionsConstraints$$ExternalSyntheticOutline0.m(this.specInt, "SysuiMeasureSpec(specInt=", ")");
    }
}
