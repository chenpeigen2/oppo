package com.android.systemui.controls.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsUiControllerImpl$createDropDown$3$onClick$1$1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ ControlsPopupMenu $this_apply;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        SelectionItem selectionItem = (SelectionItem) adapterView.getItemAtPosition(i);
        ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
        if (controlsUiControllerImpl.maybeUpdateSelectedItem(selectionItem)) {
            ViewGroup viewGroup = controlsUiControllerImpl.parent;
            if (viewGroup == null) {
                viewGroup = null;
            }
            ControlsUiControllerImpl.reload$default(controlsUiControllerImpl, viewGroup);
        }
        this.$this_apply.dismiss();
    }
}
