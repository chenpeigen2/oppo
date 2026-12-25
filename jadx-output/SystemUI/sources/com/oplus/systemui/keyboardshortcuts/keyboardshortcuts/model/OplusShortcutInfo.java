package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.model;

import android.view.KeyboardShortcutInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusShortcutInfo {
    private final KeyboardShortcutInfo keyboardShortcutInfo;
    private final List<OplusStringDrawableContainer> shortcutKeys;

    public OplusShortcutInfo(KeyboardShortcutInfo keyboardShortcutInfo, List<OplusStringDrawableContainer> list) {
        this.keyboardShortcutInfo = keyboardShortcutInfo;
        this.shortcutKeys = list;
    }

    public final KeyboardShortcutInfo component1() {
        return this.keyboardShortcutInfo;
    }

    public final List<OplusStringDrawableContainer> component2() {
        return this.shortcutKeys;
    }

    public final OplusShortcutInfo copy(KeyboardShortcutInfo keyboardShortcutInfo, List<OplusStringDrawableContainer> list) {
        return new OplusShortcutInfo(keyboardShortcutInfo, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusShortcutInfo)) {
            return false;
        }
        OplusShortcutInfo oplusShortcutInfo = (OplusShortcutInfo) obj;
        return Intrinsics.areEqual(this.keyboardShortcutInfo, oplusShortcutInfo.keyboardShortcutInfo) && Intrinsics.areEqual(this.shortcutKeys, oplusShortcutInfo.shortcutKeys);
    }

    public final KeyboardShortcutInfo getKeyboardShortcutInfo() {
        return this.keyboardShortcutInfo;
    }

    public final List<OplusStringDrawableContainer> getShortcutKeys() {
        return this.shortcutKeys;
    }

    public final int hashCode() {
        int iHashCode = this.keyboardShortcutInfo.hashCode() * 31;
        List<OplusStringDrawableContainer> list = this.shortcutKeys;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "OplusShortcutInfo(keyboardShortcutInfo=" + this.keyboardShortcutInfo + ", shortcutKeys=" + this.shortcutKeys + ")";
    }
}
