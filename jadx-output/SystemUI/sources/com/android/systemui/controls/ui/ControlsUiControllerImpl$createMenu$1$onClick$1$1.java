package com.android.systemui.controls.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.management.ControlsEditingActivity;
import com.android.systemui.controls.management.ControlsFavoritingActivity;
import com.android.systemui.controls.management.ControlsProviderSelectorActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsUiControllerImpl$createMenu$1$onClick$1$1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ StructureInfo $selectedStructure;
    public /* synthetic */ SelectionItem $selectionItem;
    public /* synthetic */ ControlsPopupMenu $this_apply;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (j == 0) {
            ControlsUiControllerImpl.access$startDefaultActivity(this.this$0);
        } else if (j == 2) {
            ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
            Context context = controlsUiControllerImpl.activityContext;
            if (context == null) {
                context = null;
            }
            Intent intent = new Intent(context, (Class<?>) ControlsProviderSelectorActivity.class);
            intent.putExtra(ControlsProviderSelectorActivity.BACK_SHOULD_EXIT, true);
            controlsUiControllerImpl.startActivity(intent, true);
        } else if (j == 1) {
            this.this$0.startTargetedActivity(this.$selectedStructure, ControlsFavoritingActivity.class);
        } else if (j == 3) {
            this.this$0.startTargetedActivity(this.$selectedStructure, ControlsEditingActivity.class);
        } else if (j == 4) {
            this.this$0.startRemovingApp$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.$selectionItem.getComponentName(), this.$selectionItem.getAppName());
        }
        this.$this_apply.dismiss();
    }
}
