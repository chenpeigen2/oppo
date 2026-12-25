package com.android.systemui.keyboard.shortcut.data.model;

import android.view.KeyboardShortcutInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class KeyboardShortcutInfoKt {
    public static final KeyboardShortcutInfo shortcutInfo(String str, Function1 function1) {
        KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = new KeyboardShortcutInfoBuilder(str);
        function1.invoke(keyboardShortcutInfoBuilder);
        return keyboardShortcutInfoBuilder.build();
    }
}
