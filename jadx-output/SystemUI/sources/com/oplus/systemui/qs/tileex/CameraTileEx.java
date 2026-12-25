package com.oplus.systemui.qs.tileex;

import android.os.SystemClock;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.oplus.systemui.common.OplusSwitchCameraPreviewStartable;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CameraTileEx extends QSTileExImpl {
    private final OplusSwitchCameraPreviewStartable cameraPreviewStartable;

    public CameraTileEx(QSTileExParams qSTileExParams, OplusSwitchCameraPreviewStartable oplusSwitchCameraPreviewStartable) {
        super(qSTileExParams);
        this.cameraPreviewStartable = oplusSwitchCameraPreviewStartable;
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl, com.android.systemui.qs.tile.QSTileEx
    public final void onClick() {
        QSTileExImpl.requestUxForTileThread();
        if (this.cameraPreviewStartable.getHasCalledPreviewStatusFalse()) {
            String tag = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->onClick: Camera tile clicked", "SystemUi--QuickSettings");
            }
            this.cameraPreviewStartable.updateCameraPreviewStatus(1, SystemClock.uptimeMillis(), true);
        }
    }
}
