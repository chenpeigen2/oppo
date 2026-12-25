package com.oplus.systemui.volume;

import android.util.Log;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeSnackBarController$showSnackBar$2$1 implements COUISnackBar.OnStatusChangeListener {
    public /* synthetic */ OplusVolumeSnackBarController this$0;

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onDismissed(COUISnackBar cOUISnackBar) {
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onShown(COUISnackBar cOUISnackBar) {
        OplusVolumeSnackBarController oplusVolumeSnackBarController = this.this$0;
        oplusVolumeSnackBarController.setSettingsValue();
        oplusVolumeSnackBarController.mHasShownVolumeGuide = true;
        oplusVolumeSnackBarController.isVolumeChangedAndFromKey = false;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "OplusVolumeSnackBarController-->Guide snackbar dismiss");
        }
    }
}
