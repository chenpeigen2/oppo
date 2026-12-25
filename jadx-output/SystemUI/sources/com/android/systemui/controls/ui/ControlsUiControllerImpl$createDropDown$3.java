package com.android.systemui.controls.ui;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsUiControllerImpl$createDropDown$3 implements View.OnClickListener {
    public /* synthetic */ ItemAdapter $adapter;
    public /* synthetic */ LinearLayout $anchorViewLayout;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
        ControlsPopupMenu controlsPopupMenu = new ControlsPopupMenu(this.this$0.popupThemedContext);
        LinearLayout linearLayout = this.$anchorViewLayout;
        ItemAdapter itemAdapter = this.$adapter;
        ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
        controlsPopupMenu.setAnchorView(linearLayout);
        controlsPopupMenu.setWidth(-1);
        controlsPopupMenu.setAdapter(itemAdapter);
        ControlsUiControllerImpl$createDropDown$3$onClick$1$1 controlsUiControllerImpl$createDropDown$3$onClick$1$1 = new ControlsUiControllerImpl$createDropDown$3$onClick$1$1();
        controlsUiControllerImpl$createDropDown$3$onClick$1$1.this$0 = controlsUiControllerImpl2;
        controlsUiControllerImpl$createDropDown$3$onClick$1$1.$this_apply = controlsPopupMenu;
        VarHandle.storeStoreFence();
        controlsPopupMenu.setOnItemClickListener(controlsUiControllerImpl$createDropDown$3$onClick$1$1);
        controlsPopupMenu.show();
        ListView listView = controlsPopupMenu.getListView();
        if (listView != null) {
            ControlsUiControllerImpl$showControlsView$3$2$1 controlsUiControllerImpl$showControlsView$3$2$1 = new ControlsUiControllerImpl$showControlsView$3$2$1(1);
            controlsUiControllerImpl$showControlsView$3$2$1.this$0 = controlsPopupMenu;
            VarHandle.storeStoreFence();
            listView.post(controlsUiControllerImpl$showControlsView$3$2$1);
        }
        controlsUiControllerImpl.popup = controlsPopupMenu;
    }
}
