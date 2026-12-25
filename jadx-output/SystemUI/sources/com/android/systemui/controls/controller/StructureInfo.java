package com.android.systemui.controls.controller;

import android.content.ComponentName;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StructureInfo {
    public static final Companion Companion = new Companion();
    private static final ComponentName EMPTY_COMPONENT;
    private static final StructureInfo EMPTY_STRUCTURE;
    private final ComponentName componentName;
    private final List<ControlInfo> controls;
    private final CharSequence structure;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ComponentName getEMPTY_COMPONENT() {
            return StructureInfo.EMPTY_COMPONENT;
        }

        public final StructureInfo getEMPTY_STRUCTURE() {
            return StructureInfo.EMPTY_STRUCTURE;
        }
    }

    static {
        ComponentName componentName = new ComponentName("", "");
        EMPTY_COMPONENT = componentName;
        EMPTY_STRUCTURE = new StructureInfo(componentName, "", new ArrayList());
    }

    public StructureInfo(ComponentName componentName, CharSequence charSequence, List<ControlInfo> list) {
        this.componentName = componentName;
        this.structure = charSequence;
        this.controls = list;
    }

    public final ComponentName component1() {
        return this.componentName;
    }

    public final CharSequence component2() {
        return this.structure;
    }

    public final List<ControlInfo> component3() {
        return this.controls;
    }

    public final StructureInfo copy(ComponentName componentName, CharSequence charSequence, List<ControlInfo> list) {
        return new StructureInfo(componentName, charSequence, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StructureInfo)) {
            return false;
        }
        StructureInfo structureInfo = (StructureInfo) obj;
        return Intrinsics.areEqual(this.componentName, structureInfo.componentName) && Intrinsics.areEqual(this.structure, structureInfo.structure) && Intrinsics.areEqual(this.controls, structureInfo.controls);
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final List<ControlInfo> getControls() {
        return this.controls;
    }

    public final CharSequence getStructure() {
        return this.structure;
    }

    public final int hashCode() {
        return this.controls.hashCode() + KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.structure, this.componentName.hashCode() * 31, 31);
    }

    public String toString() {
        ComponentName componentName = this.componentName;
        CharSequence charSequence = this.structure;
        List<ControlInfo> list = this.controls;
        StringBuilder sb = new StringBuilder("StructureInfo(componentName=");
        sb.append(componentName);
        sb.append(", structure=");
        sb.append((Object) charSequence);
        sb.append(", controls=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list, ")");
    }
}
