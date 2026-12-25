package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditTopBarActionViewModel {
    private final ImageVector icon;
    public final int labelId;
    private final Function0 onClick;

    public EditTopBarActionViewModel(ImageVector imageVector, int i, Function0 function0) {
        this.icon = imageVector;
        this.labelId = i;
        this.onClick = function0;
    }

    public final ImageVector component1() {
        return this.icon;
    }

    public final Function0 component3() {
        return this.onClick;
    }

    public final EditTopBarActionViewModel copy(ImageVector imageVector, int i, Function0 function0) {
        return new EditTopBarActionViewModel(imageVector, i, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditTopBarActionViewModel)) {
            return false;
        }
        EditTopBarActionViewModel editTopBarActionViewModel = (EditTopBarActionViewModel) obj;
        return Intrinsics.areEqual(this.icon, editTopBarActionViewModel.icon) && this.labelId == editTopBarActionViewModel.labelId && Intrinsics.areEqual(this.onClick, editTopBarActionViewModel.onClick);
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final int getLabelId() {
        return this.labelId;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        return this.onClick.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.labelId, this.icon.hashCode() * 31, 31);
    }

    public String toString() {
        return "EditTopBarActionViewModel(icon=" + this.icon + ", labelId=" + this.labelId + ", onClick=" + this.onClick + ")";
    }
}
