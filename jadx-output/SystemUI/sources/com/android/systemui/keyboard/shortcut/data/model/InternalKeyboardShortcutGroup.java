package com.android.systemui.keyboard.shortcut.data.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternalKeyboardShortcutGroup {
    private final List<InternalKeyboardShortcutInfo> items;
    private final String label;
    private final String packageName;

    public InternalKeyboardShortcutGroup(String str, List<InternalKeyboardShortcutInfo> list, String str2) {
        this.label = str;
        this.items = list;
        this.packageName = str2;
    }

    public final String component1() {
        return this.label;
    }

    public final List<InternalKeyboardShortcutInfo> component2() {
        return this.items;
    }

    public final String component3() {
        return this.packageName;
    }

    public final InternalKeyboardShortcutGroup copy(String str, List<InternalKeyboardShortcutInfo> list, String str2) {
        return new InternalKeyboardShortcutGroup(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalKeyboardShortcutGroup)) {
            return false;
        }
        InternalKeyboardShortcutGroup internalKeyboardShortcutGroup = (InternalKeyboardShortcutGroup) obj;
        return Intrinsics.areEqual(this.label, internalKeyboardShortcutGroup.label) && Intrinsics.areEqual(this.items, internalKeyboardShortcutGroup.items) && Intrinsics.areEqual(this.packageName, internalKeyboardShortcutGroup.packageName);
    }

    public final List<InternalKeyboardShortcutInfo> getItems() {
        return this.items;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.label.hashCode() * 31, 31, this.items);
        String str = this.packageName;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.label;
        List<InternalKeyboardShortcutInfo> list = this.items;
        String str2 = this.packageName;
        StringBuilder sb = new StringBuilder("InternalKeyboardShortcutGroup(label=");
        sb.append(str);
        sb.append(", items=");
        sb.append(list);
        sb.append(", packageName=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str2, ")");
    }
}
