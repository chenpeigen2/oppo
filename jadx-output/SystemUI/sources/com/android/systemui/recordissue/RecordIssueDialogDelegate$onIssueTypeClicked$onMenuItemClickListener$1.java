package com.android.systemui.recordissue;

import android.content.Intent;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.PopupMenu;
import com.android.systemui.recordissue.RecordIssueDialogDelegate$onCreate$1$2$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 implements PopupMenu.OnMenuItemClickListener {
    public /* synthetic */ RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1 $onIssueTypeSelected;
    public /* synthetic */ RecordIssueDialogDelegate this$0;

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Button button = this.this$0.issueTypeButton;
        if (button == null) {
            button = null;
        }
        button.setText(menuItem.getTitle());
        IssueRecordingState issueRecordingState = this.this$0.state;
        Intent intent = menuItem.getIntent();
        issueRecordingState.setIssueTypeRes(intent != null ? intent.getIntExtra("extra_issueTypeRes", -1) : -1);
        this.$onIssueTypeSelected.run();
        return true;
    }
}
