package com.android.systemui.keyboard.shortcut.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyCombination {
    private final Integer keyCode;
    public final int modifiers;

    public KeyCombination(int i, Integer num) {
        this.modifiers = i;
        this.keyCode = num;
    }

    public final Integer component2() {
        return this.keyCode;
    }

    public final KeyCombination copy(int i, Integer num) {
        return new KeyCombination(i, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyCombination)) {
            return false;
        }
        KeyCombination keyCombination = (KeyCombination) obj;
        return this.modifiers == keyCombination.modifiers && Intrinsics.areEqual(this.keyCode, keyCombination.keyCode);
    }

    public final Integer getKeyCode() {
        return this.keyCode;
    }

    public final int getModifiers() {
        return this.modifiers;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.modifiers) * 31;
        Integer num = this.keyCode;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "KeyCombination(modifiers=" + this.modifiers + ", keyCode=" + this.keyCode + ")";
    }
}
