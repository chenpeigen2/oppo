package com.android.systemui.volume.panel.ui.layout;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ComponentsLayout {
    private final ComponentState bottomBarComponent;
    private final List<ComponentState> contentComponents;
    private final List<ComponentState> footerComponents;
    private final List<ComponentState> headerComponents;

    public ComponentsLayout(List<ComponentState> list, List<ComponentState> list2, List<ComponentState> list3, ComponentState componentState) {
        this.headerComponents = list;
        this.contentComponents = list2;
        this.footerComponents = list3;
        this.bottomBarComponent = componentState;
    }

    public final List<ComponentState> component1() {
        return this.headerComponents;
    }

    public final List<ComponentState> component2() {
        return this.contentComponents;
    }

    public final List<ComponentState> component3() {
        return this.footerComponents;
    }

    public final ComponentState component4() {
        return this.bottomBarComponent;
    }

    public final ComponentsLayout copy(List<ComponentState> list, List<ComponentState> list2, List<ComponentState> list3, ComponentState componentState) {
        return new ComponentsLayout(list, list2, list3, componentState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentsLayout)) {
            return false;
        }
        ComponentsLayout componentsLayout = (ComponentsLayout) obj;
        return Intrinsics.areEqual(this.headerComponents, componentsLayout.headerComponents) && Intrinsics.areEqual(this.contentComponents, componentsLayout.contentComponents) && Intrinsics.areEqual(this.footerComponents, componentsLayout.footerComponents) && Intrinsics.areEqual(this.bottomBarComponent, componentsLayout.bottomBarComponent);
    }

    public final ComponentState getBottomBarComponent() {
        return this.bottomBarComponent;
    }

    public final List<ComponentState> getContentComponents() {
        return this.contentComponents;
    }

    public final List<ComponentState> getFooterComponents() {
        return this.footerComponents;
    }

    public final List<ComponentState> getHeaderComponents() {
        return this.headerComponents;
    }

    public final int hashCode() {
        return this.bottomBarComponent.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.headerComponents.hashCode() * 31, 31, this.contentComponents), 31, this.footerComponents);
    }

    public String toString() {
        return "ComponentsLayout(headerComponents=" + this.headerComponents + ", contentComponents=" + this.contentComponents + ", footerComponents=" + this.footerComponents + ", bottomBarComponent=" + this.bottomBarComponent + ")";
    }
}
