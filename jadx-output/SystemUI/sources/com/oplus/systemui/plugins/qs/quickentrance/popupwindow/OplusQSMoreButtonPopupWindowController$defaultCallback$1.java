package com.oplus.systemui.plugins.qs.quickentrance.popupwindow;

import android.util.Log;
import android.view.View;
import com.oplus.systemui.plugins.qs.quickentrance.popupwindow.OplusQSMoreButtonPopupWindow;
import com.oplus.systemui.plugins.qs.quickentrance.popupwindow.OplusQSMoreButtonPopupWindowController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSMoreButtonPopupWindowController$defaultCallback$1 implements OplusQSMoreButtonPopupWindowController.Callback {
    public /* synthetic */ OplusQSMoreButtonPopupWindowController this$0;

    @Override // com.oplus.systemui.plugins.qs.quickentrance.popupwindow.OplusQSMoreButtonPopupWindowController.Callback
    public final void handleClick(View view, OplusQSMoreButtonPopupWindow.Type type) {
        OplusQSMoreButtonPopupWindowController oplusQSMoreButtonPopupWindowController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSMoreButtonPopupWindowController-->".concat("handleClick type: " + type));
        }
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            oplusQSMoreButtonPopupWindowController.hideCouiPopup();
            oplusQSMoreButtonPopupWindowController.stub.showMediaSwitchDialog(oplusQSMoreButtonPopupWindowController.context, view);
            return;
        }
        if (iOrdinal == 1) {
            oplusQSMoreButtonPopupWindowController.hideCouiPopup();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusQSMoreButtonPopupWindowController-->userButton OnClick");
            }
            oplusQSMoreButtonPopupWindowController.qsQSQuickEntrance.handleUserSwitchClick(view);
            return;
        }
        if (iOrdinal == 2) {
            oplusQSMoreButtonPopupWindowController.hideCouiPopup();
            oplusQSMoreButtonPopupWindowController.fgsDialogController.showDialog(view);
        } else if (iOrdinal != 3) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        } else {
            oplusQSMoreButtonPopupWindowController.hideCouiPopup();
            oplusQSMoreButtonPopupWindowController.qsQSQuickEntrance.handleQSSettingsOnClick((View) oplusQSMoreButtonPopupWindowController.moreBtn.get());
        }
    }
}
