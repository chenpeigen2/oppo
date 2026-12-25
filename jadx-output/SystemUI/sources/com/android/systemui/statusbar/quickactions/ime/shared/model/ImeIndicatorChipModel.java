package com.android.systemui.statusbar.quickactions.ime.shared.model;

import com.android.systemui.inputmethod.data.model.InputMethodModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ImeIndicatorChipModel {
    public final boolean isVisible;
    private final InputMethodModel.Subtype selectedSubtype;

    public ImeIndicatorChipModel(boolean z, InputMethodModel.Subtype subtype) {
        this.isVisible = z;
        this.selectedSubtype = subtype;
    }

    public final InputMethodModel.Subtype component2() {
        return this.selectedSubtype;
    }

    public final ImeIndicatorChipModel copy(boolean z, InputMethodModel.Subtype subtype) {
        return new ImeIndicatorChipModel(z, subtype);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImeIndicatorChipModel)) {
            return false;
        }
        ImeIndicatorChipModel imeIndicatorChipModel = (ImeIndicatorChipModel) obj;
        return this.isVisible == imeIndicatorChipModel.isVisible && Intrinsics.areEqual(this.selectedSubtype, imeIndicatorChipModel.selectedSubtype);
    }

    public final InputMethodModel.Subtype getSelectedSubtype() {
        return this.selectedSubtype;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isVisible) * 31;
        InputMethodModel.Subtype subtype = this.selectedSubtype;
        return iHashCode + (subtype == null ? 0 : subtype.hashCode());
    }

    public String toString() {
        return "ImeIndicatorChipModel(isVisible=" + this.isVisible + ", selectedSubtype=" + this.selectedSubtype + ")";
    }
}
