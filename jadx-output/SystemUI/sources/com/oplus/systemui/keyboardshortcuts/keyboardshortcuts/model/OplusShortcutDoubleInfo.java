package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusShortcutDoubleInfo {
    private final OplusShortcutInfo item;
    public boolean shouldDrawDivider;

    public OplusShortcutDoubleInfo(OplusShortcutInfo oplusShortcutInfo, boolean z) {
        this.item = oplusShortcutInfo;
        this.shouldDrawDivider = z;
    }

    public final OplusShortcutInfo component1() {
        return this.item;
    }

    public final OplusShortcutDoubleInfo copy(OplusShortcutInfo oplusShortcutInfo, boolean z) {
        return new OplusShortcutDoubleInfo(oplusShortcutInfo, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusShortcutDoubleInfo)) {
            return false;
        }
        OplusShortcutDoubleInfo oplusShortcutDoubleInfo = (OplusShortcutDoubleInfo) obj;
        return Intrinsics.areEqual(this.item, oplusShortcutDoubleInfo.item) && this.shouldDrawDivider == oplusShortcutDoubleInfo.shouldDrawDivider;
    }

    public final OplusShortcutInfo getItem() {
        return this.item;
    }

    public final boolean getShouldDrawDivider() {
        return this.shouldDrawDivider;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shouldDrawDivider) + (this.item.hashCode() * 31);
    }

    public final void setShouldDrawDivider(boolean z) {
        this.shouldDrawDivider = z;
    }

    public String toString() {
        return "OplusShortcutDoubleInfo(item=" + this.item + ", shouldDrawDivider=" + this.shouldDrawDivider + ")";
    }
}
