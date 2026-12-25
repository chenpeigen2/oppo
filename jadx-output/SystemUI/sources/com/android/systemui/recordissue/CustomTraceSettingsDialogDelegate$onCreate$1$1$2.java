package com.android.systemui.recordissue;

import android.app.AlertDialog;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceSettingsDialogDelegate$onCreate$1$1$2 implements View.OnClickListener {
    public /* synthetic */ TextView $this_apply;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CustomTraceSettingsDialogDelegate customTraceSettingsDialogDelegate = this.this$0;
        TextView textView = this.$this_apply;
        AlertDialog.Builder builder = new AlertDialog.Builder(textView.getContext(), R.style.Theme_SystemUI_Dialog_Alert);
        CustomTraceSettingsDialogDelegate.$r8$lambda$XJJU3PSw3ZskKoSjSU2OD7WMrgg(customTraceSettingsDialogDelegate, textView, builder);
        AlertDialog alertDialogCreate = builder.create();
        SystemUIDialog.applyFlags(alertDialogCreate, true);
        alertDialogCreate.show();
    }
}
