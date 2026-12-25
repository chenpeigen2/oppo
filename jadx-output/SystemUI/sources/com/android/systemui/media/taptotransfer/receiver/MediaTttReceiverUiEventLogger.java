package com.android.systemui.media.taptotransfer.receiver;

import com.android.internal.logging.InstanceId;
import com.android.internal.logging.UiEventLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaTttReceiverUiEventLogger {
    private final UiEventLogger logger;

    public MediaTttReceiverUiEventLogger(UiEventLogger uiEventLogger) {
        this.logger = uiEventLogger;
    }

    public final void logReceiverStateChange(ChipStateReceiver chipStateReceiver, InstanceId instanceId) {
        this.logger.log(chipStateReceiver.getUiEvent(), instanceId);
    }
}
