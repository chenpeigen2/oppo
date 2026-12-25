package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.interactor;

import android.view.KeyboardShortcutGroup;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.model.OplusShortcutDoubleInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusShortcutListItem {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Group extends OplusShortcutListItem {
        private final KeyboardShortcutGroup group;

        public Group(KeyboardShortcutGroup keyboardShortcutGroup) {
            this.group = keyboardShortcutGroup;
        }

        public final KeyboardShortcutGroup component1() {
            return this.group;
        }

        public final Group copy(KeyboardShortcutGroup keyboardShortcutGroup) {
            return new Group(keyboardShortcutGroup);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Group) && Intrinsics.areEqual(this.group, ((Group) obj).group);
        }

        public final KeyboardShortcutGroup getGroup() {
            return this.group;
        }

        public final int hashCode() {
            return this.group.hashCode();
        }

        public String toString() {
            return "Group(group=" + this.group + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Shortcut extends OplusShortcutListItem {
        private final OplusShortcutDoubleInfo info;

        public Shortcut(OplusShortcutDoubleInfo oplusShortcutDoubleInfo) {
            this.info = oplusShortcutDoubleInfo;
        }

        public final OplusShortcutDoubleInfo component1() {
            return this.info;
        }

        public final Shortcut copy(OplusShortcutDoubleInfo oplusShortcutDoubleInfo) {
            return new Shortcut(oplusShortcutDoubleInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Shortcut) && Intrinsics.areEqual(this.info, ((Shortcut) obj).info);
        }

        public final OplusShortcutDoubleInfo getInfo() {
            return this.info;
        }

        public final int hashCode() {
            return this.info.hashCode();
        }

        public String toString() {
            return "Shortcut(info=" + this.info + ")";
        }
    }
}
