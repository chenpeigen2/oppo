package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui;

import android.window.OnBackInvokedCallback;
import com.coui.appcompat.panel.COUIBottomSheetDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusShortcutUIManager$showKeyboardShortcuts$4$1 implements OnBackInvokedCallback {
    public /* synthetic */ COUIBottomSheetDialog $dialog;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.$dialog.dismiss();
    }
}
