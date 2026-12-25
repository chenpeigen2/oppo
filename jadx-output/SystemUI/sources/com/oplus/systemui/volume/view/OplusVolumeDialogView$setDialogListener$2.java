package com.oplus.systemui.volume.view;

import android.content.DialogInterface;
import android.util.Log;
import com.oplus.systemui.volume.view.OplusVolumeDialogView;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeDialogView$setDialogListener$2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        OplusVolumeDialogView.CustomDialog volumeDialog;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "OplusVolumeDialogView-->dismissVolumeDialog");
        }
        this.this$0.cancelDismissFallback();
        if (this.this$0.getSliderState() != OplusVolumeDialogView.SliderState.SHOWING || (volumeDialog = this.this$0.getVolumeDialog()) == null || !volumeDialog.isShowing()) {
            OplusVolumeDialogView.access$applyDialogSessionCleanup(this.this$0);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "OplusVolumeDialogView-->dismissVolumeDialog: superseded by new show, skip destructive teardown");
        }
        this.this$0.applyPanelLeaveCleanup();
    }
}
