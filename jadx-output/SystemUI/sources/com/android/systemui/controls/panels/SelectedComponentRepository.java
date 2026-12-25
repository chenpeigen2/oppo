package com.android.systemui.controls.panels;

import android.content.ComponentName;
import android.os.UserHandle;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.controls.ui.SelectedItem;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SelectedComponentRepository {
    SelectedComponent getSelectedComponent(UserHandle userHandle);

    Flow selectedComponentFlow(UserHandle userHandle);

    void setSelectedComponent(SelectedComponent selectedComponent);

    void setShouldAddDefaultComponent(boolean z);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SelectedComponent {
        private final ComponentName componentName;
        public final boolean isPanel;
        private final String name;

        public SelectedComponent(SelectedItem selectedItem) {
            this(selectedItem.getName().toString(), selectedItem.getComponentName(), selectedItem instanceof SelectedItem.PanelItem);
        }

        public final String component1() {
            return this.name;
        }

        public final ComponentName component2() {
            return this.componentName;
        }

        public final SelectedComponent copy(String str, ComponentName componentName, boolean z) {
            return new SelectedComponent(str, componentName, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SelectedComponent)) {
                return false;
            }
            SelectedComponent selectedComponent = (SelectedComponent) obj;
            return Intrinsics.areEqual(this.name, selectedComponent.name) && Intrinsics.areEqual(this.componentName, selectedComponent.componentName) && this.isPanel == selectedComponent.isPanel;
        }

        public final ComponentName getComponentName() {
            return this.componentName;
        }

        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            ComponentName componentName = this.componentName;
            return Boolean.hashCode(this.isPanel) + ((iHashCode + (componentName == null ? 0 : componentName.hashCode())) * 31);
        }

        public String toString() {
            String str = this.name;
            ComponentName componentName = this.componentName;
            StringBuilder sb = new StringBuilder("SelectedComponent(name=");
            sb.append(str);
            sb.append(", componentName=");
            sb.append(componentName);
            sb.append(", isPanel=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isPanel);
        }

        public SelectedComponent(String str, ComponentName componentName, boolean z) {
            this.name = str;
            this.componentName = componentName;
            this.isPanel = z;
        }
    }
}
