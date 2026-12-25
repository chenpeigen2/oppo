package com.android.systemui.statusbar.notification.row;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChannelEditorDialogController$initDialog$1$4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ChannelEditorDialogController this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.apply();
                this.this$0.done();
                break;
            default:
                ChannelEditorDialogController channelEditorDialogController = this.this$0;
                view.getClass();
                channelEditorDialogController.launchSettings(view);
                this.this$0.done();
                break;
        }
    }
}
