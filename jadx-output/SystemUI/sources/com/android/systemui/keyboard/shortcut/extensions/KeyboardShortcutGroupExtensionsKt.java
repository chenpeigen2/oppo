package com.android.systemui.keyboard.shortcut.extensions;

import android.view.KeyboardShortcutGroup;
import android.view.KeyboardShortcutInfo;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class KeyboardShortcutGroupExtensionsKt {
    public static final KeyboardShortcutGroup copy(KeyboardShortcutGroup keyboardShortcutGroup, CharSequence charSequence, List<KeyboardShortcutInfo> list, boolean z, CharSequence charSequence2) {
        KeyboardShortcutGroup keyboardShortcutGroup2 = new KeyboardShortcutGroup(charSequence, list, z);
        keyboardShortcutGroup2.setPackageName(charSequence2);
        return keyboardShortcutGroup2;
    }
}
