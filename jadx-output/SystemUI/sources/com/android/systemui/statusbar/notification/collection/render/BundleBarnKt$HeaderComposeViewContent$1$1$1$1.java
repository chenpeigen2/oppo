package com.android.systemui.statusbar.notification.collection.render;

import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BundleBarnKt$HeaderComposeViewContent$1$1$1$1 implements View.OnClickListener {
    public /* synthetic */ ExpandableNotificationRow $row;
    public /* synthetic */ BundleHeaderViewModel $viewModel;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$viewModel.onHeaderClicked();
        ExpandableNotificationRow expandableNotificationRow = this.$row;
        expandableNotificationRow.mExpandClickListener.onClick(expandableNotificationRow);
    }
}
