package com.android.systemui.screencapture.common.ui.compose;

import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionButtonGroupItem {
    private final Icon icon;
    private final Function0 onClick;

    public ActionButtonGroupItem(Icon icon, Function0 function0) {
        this.icon = icon;
        this.onClick = function0;
    }

    public final Icon component1() {
        return this.icon;
    }

    public final Function0 component2() {
        return this.onClick;
    }

    public final ActionButtonGroupItem copy(Icon icon, Function0 function0) {
        return new ActionButtonGroupItem(icon, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionButtonGroupItem)) {
            return false;
        }
        ActionButtonGroupItem actionButtonGroupItem = (ActionButtonGroupItem) obj;
        return Intrinsics.areEqual(this.icon, actionButtonGroupItem.icon) && Intrinsics.areEqual(this.onClick, actionButtonGroupItem.onClick);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        Icon icon = this.icon;
        return this.onClick.hashCode() + ((icon == null ? 0 : icon.hashCode()) * 31);
    }

    public String toString() {
        return "ActionButtonGroupItem(icon=" + this.icon + ", onClick=" + this.onClick + ")";
    }
}
