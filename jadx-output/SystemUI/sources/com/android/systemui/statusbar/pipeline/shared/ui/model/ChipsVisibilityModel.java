package com.android.systemui.statusbar.pipeline.shared.ui.model;

import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ChipsVisibilityModel {
    public final boolean areChipsAllowed;
    private final MultipleOngoingActivityChipsModel chips;

    public ChipsVisibilityModel(MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel, boolean z) {
        this.chips = multipleOngoingActivityChipsModel;
        this.areChipsAllowed = z;
    }

    public final MultipleOngoingActivityChipsModel component1() {
        return this.chips;
    }

    public final ChipsVisibilityModel copy(MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel, boolean z) {
        return new ChipsVisibilityModel(multipleOngoingActivityChipsModel, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChipsVisibilityModel)) {
            return false;
        }
        ChipsVisibilityModel chipsVisibilityModel = (ChipsVisibilityModel) obj;
        return Intrinsics.areEqual(this.chips, chipsVisibilityModel.chips) && this.areChipsAllowed == chipsVisibilityModel.areChipsAllowed;
    }

    public final boolean getAreChipsAllowed() {
        return this.areChipsAllowed;
    }

    public final MultipleOngoingActivityChipsModel getChips() {
        return this.chips;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.areChipsAllowed) + (this.chips.hashCode() * 31);
    }

    public String toString() {
        return "ChipsVisibilityModel(chips=" + this.chips + ", areChipsAllowed=" + this.areChipsAllowed + ")";
    }
}
