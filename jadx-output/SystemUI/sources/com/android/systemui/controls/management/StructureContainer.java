package com.android.systemui.controls.management;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StructureContainer {
    private final ControlsModel model;
    private final CharSequence structureName;

    public StructureContainer(CharSequence charSequence, ControlsModel controlsModel) {
        this.structureName = charSequence;
        this.model = controlsModel;
    }

    public final CharSequence component1() {
        return this.structureName;
    }

    public final ControlsModel component2() {
        return this.model;
    }

    public final StructureContainer copy(CharSequence charSequence, ControlsModel controlsModel) {
        return new StructureContainer(charSequence, controlsModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StructureContainer)) {
            return false;
        }
        StructureContainer structureContainer = (StructureContainer) obj;
        return Intrinsics.areEqual(this.structureName, structureContainer.structureName) && Intrinsics.areEqual(this.model, structureContainer.model);
    }

    public final ControlsModel getModel() {
        return this.model;
    }

    public final CharSequence getStructureName() {
        return this.structureName;
    }

    public final int hashCode() {
        return this.model.hashCode() + (this.structureName.hashCode() * 31);
    }

    public String toString() {
        CharSequence charSequence = this.structureName;
        return "StructureContainer(structureName=" + ((Object) charSequence) + ", model=" + this.model + ")";
    }
}
