package com.android.wm.shell.compatui.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UIComponentItem {
    private final CompatUIComponent component;
    private final CompatUIComponentState componentState;

    public /* synthetic */ UIComponentItem(CompatUIComponent compatUIComponent, CompatUIComponentState compatUIComponentState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(compatUIComponent, (i & 2) != 0 ? null : compatUIComponentState);
    }

    public static /* synthetic */ UIComponentItem copy$default(UIComponentItem uIComponentItem, CompatUIComponent compatUIComponent, CompatUIComponentState compatUIComponentState, int i, Object obj) {
        if ((i & 1) != 0) {
            compatUIComponent = uIComponentItem.component;
        }
        if ((i & 2) != 0) {
            compatUIComponentState = uIComponentItem.componentState;
        }
        return uIComponentItem.copy(compatUIComponent, compatUIComponentState);
    }

    public final CompatUIComponent component1() {
        return this.component;
    }

    public final CompatUIComponentState component2() {
        return this.componentState;
    }

    public final UIComponentItem copy(CompatUIComponent compatUIComponent, CompatUIComponentState compatUIComponentState) {
        return new UIComponentItem(compatUIComponent, compatUIComponentState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UIComponentItem)) {
            return false;
        }
        UIComponentItem uIComponentItem = (UIComponentItem) obj;
        return Intrinsics.areEqual(this.component, uIComponentItem.component) && Intrinsics.areEqual(this.componentState, uIComponentItem.componentState);
    }

    public final CompatUIComponent getComponent() {
        return this.component;
    }

    public final CompatUIComponentState getComponentState() {
        return this.componentState;
    }

    public int hashCode() {
        int iHashCode = this.component.hashCode() * 31;
        CompatUIComponentState compatUIComponentState = this.componentState;
        return iHashCode + (compatUIComponentState == null ? 0 : compatUIComponentState.hashCode());
    }

    public String toString() {
        return "UIComponentItem(component=" + this.component + ", componentState=" + this.componentState + ")";
    }

    public UIComponentItem(CompatUIComponent compatUIComponent, CompatUIComponentState compatUIComponentState) {
        this.component = compatUIComponent;
        this.componentState = compatUIComponentState;
    }
}
