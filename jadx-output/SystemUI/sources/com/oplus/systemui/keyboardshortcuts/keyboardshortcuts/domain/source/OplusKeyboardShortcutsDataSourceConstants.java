package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source;

import android.view.KeyEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyboardShortcutsDataSourceConstants {
    public static final String BREENO_PACKAGE_NAME = "com.heytap.speechassist";
    public static final String BROWSER_ROLE = "android.app.role.BROWSER";
    public static final String CALCULATOR_PACKAGE_NAME = "com.coloros.calculator";
    public static final String EXTRA_ROLE = "com.android.server.policy.ModifierShortcutManager.EXTRA_ROLE";
    public static final String FILE_MANAGER_PACKAGE_NAME = "com.coloros.filemanager";
    public static final String GLOBAL_SEARCH_PACKAGE_NAME = "com.heytap.quicksearchbox";
    public static final OplusKeyboardShortcutsDataSourceConstants INSTANCE = new OplusKeyboardShortcutsDataSourceConstants();
    public static final int KEY_CODE_AI = KeyEvent.getMaxKeyCode() - 1;
    public static final String SELECTOR_PACKAGE_NAME = "android";
    public static final String TAG = "OplusKeyboardShortcutsDataSource";

    public final int getKEY_CODE_AI() {
        return KEY_CODE_AI;
    }
}
