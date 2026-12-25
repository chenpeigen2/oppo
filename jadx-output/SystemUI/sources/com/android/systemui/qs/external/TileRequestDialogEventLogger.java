package com.android.systemui.qs.external;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TileRequestDialogEventLogger {
    public static final Companion Companion = new Companion();
    private final InstanceIdSequence instanceIdSequence;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TileRequestDialogEventLogger(UiEventLogger uiEventLogger, InstanceIdSequence instanceIdSequence) {
        this.uiEventLogger = uiEventLogger;
        this.instanceIdSequence = instanceIdSequence;
    }

    public final void logDialogShown(String str, InstanceId instanceId) {
        this.uiEventLogger.logWithInstanceId(TileRequestDialogEvent.TILE_REQUEST_DIALOG_SHOWN, 0, str, instanceId);
    }

    public final void logTileAlreadyAdded(String str, InstanceId instanceId) {
        this.uiEventLogger.logWithInstanceId(TileRequestDialogEvent.TILE_REQUEST_DIALOG_TILE_ALREADY_ADDED, 0, str, instanceId);
    }

    public final void logUserResponse(int i, String str, InstanceId instanceId) {
        TileRequestDialogEvent tileRequestDialogEvent;
        if (i == 0) {
            tileRequestDialogEvent = TileRequestDialogEvent.TILE_REQUEST_DIALOG_TILE_NOT_ADDED;
        } else if (i == 2) {
            tileRequestDialogEvent = TileRequestDialogEvent.TILE_REQUEST_DIALOG_TILE_ADDED;
        } else {
            if (i != 3) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "User response not valid: "));
                return;
            }
            tileRequestDialogEvent = TileRequestDialogEvent.TILE_REQUEST_DIALOG_DISMISSED;
        }
        this.uiEventLogger.logWithInstanceId(tileRequestDialogEvent, 0, str, instanceId);
    }

    public final InstanceId newInstanceId() {
        return this.instanceIdSequence.newInstanceId();
    }
}
