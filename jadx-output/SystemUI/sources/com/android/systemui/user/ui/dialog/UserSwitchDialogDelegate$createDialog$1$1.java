package com.android.systemui.user.ui.dialog;

import android.content.DialogInterface;
import com.android.systemui.qs.QSUserSwitcherEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserSwitchDialogDelegate$createDialog$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ UserSwitchDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.this$0.uiEventLogger.log(QSUserSwitcherEvent.QS_USER_DETAIL_CLOSE);
    }
}
