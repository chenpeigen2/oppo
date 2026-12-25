package com.android.systemui.keyboard.shortcut.data.model;

import android.view.KeyboardShortcutInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyboardShortcutInfoBuilder {
    public int keyCode;
    private final String label;
    public int modifiers;

    public KeyboardShortcutInfoBuilder(String str) {
        this.label = str;
    }

    public final KeyboardShortcutInfo build() {
        return new KeyboardShortcutInfo(this.label, this.keyCode, this.modifiers);
    }

    public final String getLabel() {
        return this.label;
    }
}
