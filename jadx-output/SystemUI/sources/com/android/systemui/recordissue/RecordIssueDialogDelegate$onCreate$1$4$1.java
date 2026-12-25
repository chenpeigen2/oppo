package com.android.systemui.recordissue;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import com.android.systemui.recordissue.RecordIssueDialogDelegate$onCreate$1$2$1;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordIssueDialogDelegate$onCreate$1$4$1 implements View.OnClickListener {
    public /* synthetic */ Button $startButton;
    public /* synthetic */ Button $this_apply;
    public /* synthetic */ RecordIssueDialogDelegate this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RecordIssueDialogDelegate recordIssueDialogDelegate = this.this$0;
        Context context = this.$this_apply.getContext();
        Button button = this.$startButton;
        RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1 anonymousClass1 = new RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1(3);
        anonymousClass1.this$0 = button;
        VarHandle.storeStoreFence();
        RecordIssueDialogDelegate.access$onIssueTypeClicked(recordIssueDialogDelegate, context, anonymousClass1);
    }
}
