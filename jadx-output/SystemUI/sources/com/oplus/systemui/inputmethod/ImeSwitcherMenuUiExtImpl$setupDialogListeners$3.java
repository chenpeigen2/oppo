package com.oplus.systemui.inputmethod;

import android.content.DialogInterface;
import android.util.Slog;
import com.android.systemui.inputmethod.data.repository.ImeSwitcherMenuRepositoryImpl;
import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.Assert;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ImeSwitcherMenuUiExtImpl$setupDialogListeners$3 implements DialogInterface.OnDismissListener {
    public /* synthetic */ SystemUIDialog.DismissReceiver $dismissReceiver;
    public /* synthetic */ ImeSwitcherMenuModel $menuModel;
    public /* synthetic */ int $userId;
    public /* synthetic */ ImeSwitcherMenuUiExtImpl this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Assert.isMainThread();
        Slog.d("ImeSwitcherMenuUiExt", "onDismiss: dialog = " + dialogInterface);
        this.$dismissReceiver.unregister();
        this.this$0.userUiInstances.remove(Integer.valueOf(this.$userId));
        ((ImeSwitcherMenuRepositoryImpl) this.this$0.repository).notifyVisibilityChanged(this.$menuModel.getDisplayId(), this.$userId, false);
    }
}
