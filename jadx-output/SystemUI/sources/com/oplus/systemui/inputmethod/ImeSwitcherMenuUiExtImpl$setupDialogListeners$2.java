package com.oplus.systemui.inputmethod;

import android.content.DialogInterface;
import android.util.Slog;
import com.android.systemui.util.Assert;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ImeSwitcherMenuUiExtImpl$setupDialogListeners$2 implements DialogInterface.OnCancelListener {
    public static final ImeSwitcherMenuUiExtImpl$setupDialogListeners$2 INSTANCE = new ImeSwitcherMenuUiExtImpl$setupDialogListeners$2();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Assert.isMainThread();
        Slog.d("ImeSwitcherMenuUiExt", "onCancel: dialog = " + dialogInterface);
    }
}
