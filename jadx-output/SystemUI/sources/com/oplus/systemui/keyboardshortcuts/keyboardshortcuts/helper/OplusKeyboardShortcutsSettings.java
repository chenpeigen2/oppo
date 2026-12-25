package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper;

import android.content.Context;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyboardShortcutsSettings {
    public static final OplusKeyboardShortcutsSettings INSTANCE = new OplusKeyboardShortcutsSettings();
    private static final String TAG = "OplusKeyboardShortcutsSettings";

    public static final int getKeyboardShortModel(Context context) {
        return NavBarSettingsValueProxy.Companion.getKeyboardShortModel(context);
    }
}
