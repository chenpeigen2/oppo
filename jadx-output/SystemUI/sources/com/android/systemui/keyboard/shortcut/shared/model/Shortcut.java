package com.android.systemui.keyboard.shortcut.shared.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Shortcut {
    private final String className;
    private final List<ShortcutCommand> commands;
    public final boolean containsCustomShortcutCommands;
    public final boolean containsDefaultShortcutCommands;
    private final String contentDescription;
    private final ShortcutIcon icon;
    public final boolean isCustomizable;
    private final String label;
    private final String pkgName;

    public Shortcut(String str, List<ShortcutCommand> list, ShortcutIcon shortcutIcon, String str2, boolean z, String str3, String str4) {
        boolean z2;
        this.label = str;
        this.commands = list;
        this.icon = shortcutIcon;
        this.contentDescription = str2;
        this.isCustomizable = z;
        this.pkgName = str3;
        this.className = str4;
        List<ShortcutCommand> list2 = list;
        boolean z3 = true;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z2 = false;
        } else {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((ShortcutCommand) it.next()).isCustom) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        this.containsCustomShortcutCommands = z2;
        List<ShortcutCommand> list3 = this.commands;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            z3 = false;
        } else {
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                if (!((ShortcutCommand) it2.next()).isCustom) {
                    break;
                }
            }
            z3 = false;
        }
        this.containsDefaultShortcutCommands = z3;
    }

    public final String component1() {
        return this.label;
    }

    public final List<ShortcutCommand> component2() {
        return this.commands;
    }

    public final ShortcutIcon component3() {
        return this.icon;
    }

    public final String component4() {
        return this.contentDescription;
    }

    public final String component6() {
        return this.pkgName;
    }

    public final String component7() {
        return this.className;
    }

    public final Shortcut copy(String str, List<ShortcutCommand> list, ShortcutIcon shortcutIcon, String str2, boolean z, String str3, String str4) {
        return new Shortcut(str, list, shortcutIcon, str2, z, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shortcut)) {
            return false;
        }
        Shortcut shortcut = (Shortcut) obj;
        return Intrinsics.areEqual(this.label, shortcut.label) && Intrinsics.areEqual(this.commands, shortcut.commands) && Intrinsics.areEqual(this.icon, shortcut.icon) && Intrinsics.areEqual(this.contentDescription, shortcut.contentDescription) && this.isCustomizable == shortcut.isCustomizable && Intrinsics.areEqual(this.pkgName, shortcut.pkgName) && Intrinsics.areEqual(this.className, shortcut.className);
    }

    public final String getClassName() {
        return this.className;
    }

    public final List<ShortcutCommand> getCommands() {
        return this.commands;
    }

    public final boolean getContainsCustomShortcutCommands() {
        return this.containsCustomShortcutCommands;
    }

    public final boolean getContainsDefaultShortcutCommands() {
        return this.containsDefaultShortcutCommands;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final ShortcutIcon getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.label.hashCode() * 31, 31, this.commands);
        ShortcutIcon shortcutIcon = this.icon;
        return this.className.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (shortcutIcon == null ? 0 : shortcutIcon.hashCode())) * 31, 31, this.contentDescription), 31, this.isCustomizable), 31, this.pkgName);
    }

    public String toString() {
        String str = this.label;
        List<ShortcutCommand> list = this.commands;
        ShortcutIcon shortcutIcon = this.icon;
        String str2 = this.contentDescription;
        String str3 = this.pkgName;
        String str4 = this.className;
        StringBuilder sb = new StringBuilder("Shortcut(label=");
        sb.append(str);
        sb.append(", commands=");
        sb.append(list);
        sb.append(", icon=");
        sb.append(shortcutIcon);
        sb.append(", contentDescription=");
        sb.append(str2);
        sb.append(", isCustomizable=");
        DeviceItem$$ExternalSyntheticOutline0.m(", pkgName=", str3, ", className=", sb, this.isCustomizable);
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str4, ")");
    }

    public /* synthetic */ Shortcut(String str, List list, ShortcutIcon shortcutIcon, boolean z, String str2, String str3, int i) {
        this(str, (List<ShortcutCommand>) list, shortcutIcon, "", (i & 16) != 0 ? true : z, (i & 32) != 0 ? "" : str2, (i & 64) != 0 ? "" : str3);
    }
}
