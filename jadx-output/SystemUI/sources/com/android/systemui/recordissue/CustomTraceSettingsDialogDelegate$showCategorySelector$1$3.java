package com.android.systemui.recordissue;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceSettingsDialogDelegate$showCategorySelector$1$3 implements DialogInterface.OnClickListener {
    public /* synthetic */ TextView $root;
    public /* synthetic */ AlertDialog.Builder $this_showDialog;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.$root.setText(this.$this_showDialog.getContext().getString(R.string.categories) + OplusKeyguardSimInputViewController.LINE_BREAKS + this.$this_showDialog.getContext().getString(R.string.notification_alert_title));
        this.this$0.builder.tags = null;
    }
}
