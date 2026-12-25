package com.oplus.systemui.notification.dialog;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SingleChoiceDialogBuilder$createChoiceAdapter$1$getView$1$1 implements View.OnClickListener {
    public /* synthetic */ ViewGroup $parent;
    public /* synthetic */ int $position;
    public /* synthetic */ View $view;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewGroup viewGroup = this.$parent;
        ListView listView = viewGroup instanceof ListView ? (ListView) viewGroup : null;
        if (listView != null) {
            listView.performItemClick(this.$view, this.$position, r0.getId());
        }
    }
}
