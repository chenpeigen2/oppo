package com.android.systemui.statusbar.policy;

import android.view.View;
import android.widget.Button;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.policy.SmartReplyView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SmartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1 implements View.OnClickListener {
    public /* synthetic */ CharSequence $choice;
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ SmartReplyView $parent;
    public /* synthetic */ int $replyIndex;
    public /* synthetic */ SmartReplyView.SmartReplies $smartReplies;
    public /* synthetic */ Button $this_apply;
    public /* synthetic */ SmartReplyInflaterImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.this$0.onSmartReplyClick(this.$entry, this.$smartReplies, this.$replyIndex, this.$parent, this.$this_apply, this.$choice);
    }
}
