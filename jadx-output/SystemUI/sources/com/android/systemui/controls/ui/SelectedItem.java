package com.android.systemui.controls.ui;

import android.content.ComponentName;
import com.android.systemui.controls.controller.StructureInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SelectedItem {
    public static final Companion Companion = new Companion();
    private static final SelectedItem EMPTY_SELECTION = new StructureItem(StructureInfo.Companion.getEMPTY_STRUCTURE());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SelectedItem getEMPTY_SELECTION() {
            return SelectedItem.EMPTY_SELECTION;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class PanelItem extends SelectedItem {
        private final CharSequence appName;
        private final ComponentName componentName;
        private final CharSequence name;

        public PanelItem(CharSequence charSequence, ComponentName componentName) {
            this.appName = charSequence;
            this.componentName = componentName;
            this.name = charSequence;
        }

        public final CharSequence component1() {
            return this.appName;
        }

        public final ComponentName component2() {
            return this.componentName;
        }

        public final PanelItem copy(CharSequence charSequence, ComponentName componentName) {
            return new PanelItem(charSequence, componentName);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PanelItem)) {
                return false;
            }
            PanelItem panelItem = (PanelItem) obj;
            return Intrinsics.areEqual(this.appName, panelItem.appName) && Intrinsics.areEqual(this.componentName, panelItem.componentName);
        }

        public final CharSequence getAppName() {
            return this.appName;
        }

        @Override // com.android.systemui.controls.ui.SelectedItem
        public ComponentName getComponentName() {
            return this.componentName;
        }

        @Override // com.android.systemui.controls.ui.SelectedItem
        public boolean getHasControls() {
            return true;
        }

        @Override // com.android.systemui.controls.ui.SelectedItem
        public CharSequence getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.componentName.hashCode() + (this.appName.hashCode() * 31);
        }

        public String toString() {
            CharSequence charSequence = this.appName;
            return "PanelItem(appName=" + ((Object) charSequence) + ", componentName=" + this.componentName + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StructureItem extends SelectedItem {
        private final ComponentName componentName;
        public final boolean hasControls;
        private final CharSequence name;
        private final StructureInfo structure;

        public StructureItem(StructureInfo structureInfo) {
            this.structure = structureInfo;
            this.name = structureInfo.getStructure();
            this.hasControls = !structureInfo.getControls().isEmpty();
            this.componentName = structureInfo.getComponentName();
        }

        public final StructureInfo component1() {
            return this.structure;
        }

        public final StructureItem copy(StructureInfo structureInfo) {
            return new StructureItem(structureInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StructureItem) && Intrinsics.areEqual(this.structure, ((StructureItem) obj).structure);
        }

        @Override // com.android.systemui.controls.ui.SelectedItem
        public ComponentName getComponentName() {
            return this.componentName;
        }

        @Override // com.android.systemui.controls.ui.SelectedItem
        public boolean getHasControls() {
            return this.hasControls;
        }

        @Override // com.android.systemui.controls.ui.SelectedItem
        public CharSequence getName() {
            return this.name;
        }

        public final StructureInfo getStructure() {
            return this.structure;
        }

        public final int hashCode() {
            return this.structure.hashCode();
        }

        public String toString() {
            return "StructureItem(structure=" + this.structure + ")";
        }
    }

    public abstract ComponentName getComponentName();

    public abstract boolean getHasControls();

    public abstract CharSequence getName();
}
