package com.android.systemui.statusbar.quickactions.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ChipIcon {
    private final Icon icon;
    public final boolean isHighlighted;
    private final Function0 onClick;

    public ChipIcon(Icon icon, Function0 function0, boolean z) {
        this.icon = icon;
        this.onClick = function0;
        this.isHighlighted = z;
    }

    public final Icon component1() {
        return this.icon;
    }

    public final Function0 component2() {
        return this.onClick;
    }

    public final ChipIcon copy(Icon icon, Function0 function0, boolean z) {
        return new ChipIcon(icon, function0, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChipIcon)) {
            return false;
        }
        ChipIcon chipIcon = (ChipIcon) obj;
        return Intrinsics.areEqual(this.icon, chipIcon.icon) && Intrinsics.areEqual(this.onClick, chipIcon.onClick) && this.isHighlighted == chipIcon.isHighlighted;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        int iHashCode = this.icon.hashCode() * 31;
        Function0 function0 = this.onClick;
        return Boolean.hashCode(this.isHighlighted) + ((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31);
    }

    public String toString() {
        Icon icon = this.icon;
        Function0 function0 = this.onClick;
        StringBuilder sb = new StringBuilder("ChipIcon(icon=");
        sb.append(icon);
        sb.append(", onClick=");
        sb.append(function0);
        sb.append(", isHighlighted=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isHighlighted);
    }

    public /* synthetic */ ChipIcon(Icon icon) {
        this(icon, null, false);
    }
}
