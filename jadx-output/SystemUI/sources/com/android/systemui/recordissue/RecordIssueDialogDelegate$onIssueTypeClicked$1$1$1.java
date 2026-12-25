package com.android.systemui.recordissue;

import android.view.MenuItem;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordIssueDialogDelegate$onIssueTypeClicked$1$1$1 implements MenuItem.OnMenuItemClickListener {
    public /* synthetic */ RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 $onMenuItemClickListener;
    public /* synthetic */ RecordIssueDialogDelegate this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.recordissue.RecordIssueDialogDelegate$onIssueTypeClicked$1$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MenuItem $it;
        public /* synthetic */ RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 $onMenuItemClickListener;

        @Override // java.lang.Runnable
        public final void run() {
            this.$onMenuItemClickListener.onMenuItemClick(this.$it);
        }
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        SystemUIDialog.Factory factory = this.this$0.factory;
        CustomTraceState customTraceState = this.this$0.state.getCustomTraceState();
        Set<String> tagTitles = this.this$0.state.getTagTitles();
        RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 = this.$onMenuItemClickListener;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onMenuItemClickListener = recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1;
        anonymousClass1.$it = menuItem;
        VarHandle.storeStoreFence();
        new CustomTraceSettingsDialogDelegate(factory, customTraceState, tagTitles, anonymousClass1).createDialog().show();
        return true;
    }
}
