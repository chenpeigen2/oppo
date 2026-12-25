package com.android.systemui.statusbar.notification.row;

import android.content.res.Resources;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChannelEditorListView$updateAppControlRow$1 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ ChannelEditorListView this$0;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws Resources.NotFoundException {
        ChannelEditorDialogController controller = this.this$0.getController();
        controller.appNotificationsEnabled = z;
        ChannelEditorDialog channelEditorDialog = controller.dialog;
        if (channelEditorDialog == null) {
            channelEditorDialog = null;
        }
        boolean zHasChanges = controller.hasChanges();
        TextView textView = (TextView) channelEditorDialog.findViewById(R.id.done_button);
        if (textView != null) {
            textView.setText(zHasChanges ? R.string.inline_ok_button : R.string.inline_done_button);
        }
        this.this$0.updateRows();
    }
}
