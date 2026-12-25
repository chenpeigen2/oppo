package com.coui.appcompat.dialog.adapter;

import android.content.DialogInterface;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SummaryAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ SummaryAdapter f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SummaryAdapter summaryAdapter = this.f$0;
        int i = this.f$1;
        DialogInterface dialogInterface = summaryAdapter.mHostDialog;
        if (dialogInterface != null) {
            summaryAdapter.mItemClickListener.onClick(dialogInterface, i);
        }
    }
}
