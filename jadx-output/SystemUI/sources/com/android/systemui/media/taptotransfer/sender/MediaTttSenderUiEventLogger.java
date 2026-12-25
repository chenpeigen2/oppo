package com.android.systemui.media.taptotransfer.sender;

import android.util.Log;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.UiEventLogger;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaTttSenderUiEventLogger {
    private final UiEventLogger logger;

    public MediaTttSenderUiEventLogger(UiEventLogger uiEventLogger) {
        this.logger = uiEventLogger;
    }

    public final void logSenderStateChange(ChipStateSender chipStateSender, InstanceId instanceId) {
        this.logger.log(chipStateSender.getUiEvent(), instanceId);
    }

    public final void logUndoClicked(UiEventLogger.UiEventEnum uiEventEnum, InstanceId instanceId) {
        if (uiEventEnum == MediaTttSenderUiEvents.MEDIA_TTT_SENDER_UNDO_TRANSFER_TO_RECEIVER_CLICKED || uiEventEnum == MediaTttSenderUiEvents.MEDIA_TTT_SENDER_UNDO_TRANSFER_TO_THIS_DEVICE_CLICKED) {
            this.logger.log(uiEventEnum, instanceId);
            return;
        }
        String simpleName = Reflection.getOrCreateKotlinClass(MediaTttSenderUiEventLogger.class).getSimpleName();
        simpleName.getClass();
        Log.w(simpleName, "Must pass an undo-specific UiEvent.");
    }
}
