package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source;

import src.com.oplus.systemui.keyboardshortcuts.dialog.source.OplusDefaultKeyboardShortcutsDataSource;
import src.com.oplus.systemui.keyboardshortcuts.dialog.source.OplusKeyboardShortcutsDataSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyboardShortcutsDataSourceFactory {
    public static final OplusKeyboardShortcutsDataSourceFactory INSTANCE = new OplusKeyboardShortcutsDataSourceFactory();

    public static final OplusKeyboardShortcutsDataSource create(int i) {
        return i != 1 ? i != 2 ? new OplusDefaultKeyboardShortcutsDataSource() : new OplusMacKeyboardShortcutsDataSource() : new OplusWindowsKeyboardShortcutsDataSource();
    }
}
