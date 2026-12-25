package com.android.systemui.user.ui.dialog;

import android.app.ActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.android.systemui.user.CreateUserActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AddUserDialogDelegate$onClickListener$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ Context $context;
    public /* synthetic */ AddUserDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.this$0.falsingManager.isFalseTap(i == -2 ? 0 : 2)) {
            return;
        }
        if (i == -3) {
            dialogInterface.cancel();
            return;
        }
        this.this$0.dialogTransitionAnimator.dismissStack(dialogInterface);
        if (ActivityManager.isUserAMonkey()) {
            return;
        }
        this.this$0.broadcastSender.sendBroadcastAsUser(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"), this.this$0.userHandle);
        Context context = this.$context;
        boolean z = this.this$0.isKeyguardShowing;
        int i2 = CreateUserActivity.$r8$clinit;
        Intent intent = new Intent(context, (Class<?>) CreateUserActivity.class);
        intent.addFlags(335544320);
        intent.putExtra("extra_is_keyguard_showing", z);
        context.startActivityAsUser(intent, this.this$0.userHandle);
    }
}
