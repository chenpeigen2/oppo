package com.oplus.systemui.inputmethod;

import android.content.DialogInterface;
import android.util.Slog;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.inputmethod.data.repository.ImeSwitcherMenuRepositoryImpl;
import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;
import com.android.systemui.util.Assert;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ImeSwitcherMenuUiExtImpl$setupDialogListeners$1 implements DialogInterface.OnShowListener {
    public /* synthetic */ AlertDialog $dialog;
    public /* synthetic */ ImeSwitcherMenuModel $menuModel;
    public /* synthetic */ int $userId;
    public /* synthetic */ ImeSwitcherMenuUiExtImpl this$0;

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        Assert.isMainThread();
        Slog.d("ImeSwitcherMenuUiExt", "onShow: dialog = " + this.$dialog);
        ((ImeSwitcherMenuRepositoryImpl) this.this$0.repository).notifyVisibilityChanged(this.$menuModel.getDisplayId(), this.$userId, true);
    }
}
