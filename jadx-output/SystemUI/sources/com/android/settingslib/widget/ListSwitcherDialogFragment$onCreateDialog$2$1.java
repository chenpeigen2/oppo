package com.android.settingslib.widget;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListSwitcherDialogFragment$onCreateDialog$2$1 implements View.OnClickListener {
    public /* synthetic */ ListSwitcherDialogFragment this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ListSwitcherViewModel listSwitcherViewModel = this.this$0.viewModel;
        if (listSwitcherViewModel == null) {
            listSwitcherViewModel = null;
        }
        listSwitcherViewModel.onDialogButtonClicked();
        this.this$0.dismissInternal(false, false, false);
    }
}
