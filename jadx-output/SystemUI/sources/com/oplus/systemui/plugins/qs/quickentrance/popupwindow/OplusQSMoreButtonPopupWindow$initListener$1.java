package com.oplus.systemui.plugins.qs.quickentrance.popupwindow;

import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import com.oplus.systemui.plugins.qs.quickentrance.popupwindow.OplusQSMoreButtonPopupWindow;
import com.oplus.systemui.plugins.qs.quickentrance.popupwindow.OplusQSMoreButtonPopupWindowController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSMoreButtonPopupWindow$initListener$1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ OplusQSMoreButtonPopupWindow this$0;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int id = this.this$0.getItemList().get(i).getCustomItemView().getId();
        TextView textView = this.this$0.outSwitchView;
        if (textView != null && id == textView.getId()) {
            OplusQSMoreButtonPopupWindowController.Callback call = this.this$0.getCall();
            view.getClass();
            ((OplusQSMoreButtonPopupWindowController$defaultCallback$1) call).handleClick(view, OplusQSMoreButtonPopupWindow.Type.MEDIA_SWITCH);
            return;
        }
        View view2 = this.this$0.usersView;
        if (view2 != null && id == view2.getId()) {
            OplusQSMoreButtonPopupWindowController.Callback call2 = this.this$0.getCall();
            view.getClass();
            ((OplusQSMoreButtonPopupWindowController$defaultCallback$1) call2).handleClick(view, OplusQSMoreButtonPopupWindow.Type.USERS);
            return;
        }
        View view3 = this.this$0.fgsView;
        if (view3 != null && id == view3.getId()) {
            OplusQSMoreButtonPopupWindowController.Callback call3 = this.this$0.getCall();
            view.getClass();
            ((OplusQSMoreButtonPopupWindowController$defaultCallback$1) call3).handleClick(view, OplusQSMoreButtonPopupWindow.Type.FGS);
            return;
        }
        View view4 = this.this$0.ccSettingView;
        if (view4 == null || id != view4.getId()) {
            return;
        }
        OplusQSMoreButtonPopupWindowController.Callback call4 = this.this$0.getCall();
        view.getClass();
        ((OplusQSMoreButtonPopupWindowController$defaultCallback$1) call4).handleClick(view, OplusQSMoreButtonPopupWindow.Type.CC_SETTINGS);
    }
}
