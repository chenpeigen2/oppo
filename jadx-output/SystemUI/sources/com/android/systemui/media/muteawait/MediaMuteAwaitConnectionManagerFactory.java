package com.android.systemui.media.muteawait;

import android.content.Context;
import com.android.settingslib.media.DeviceIconUtil;
import com.android.settingslib.media.LocalMediaManager;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaMuteAwaitConnectionManagerFactory {
    private final Context context;
    private final DeviceIconUtil deviceIconUtil;
    private final MediaMuteAwaitLogger logger;
    private final Executor mainExecutor;

    public MediaMuteAwaitConnectionManagerFactory(Context context, MediaMuteAwaitLogger mediaMuteAwaitLogger, Executor executor) {
        this.context = context;
        this.logger = mediaMuteAwaitLogger;
        this.mainExecutor = executor;
        this.deviceIconUtil = new DeviceIconUtil(context);
    }

    public final MediaMuteAwaitConnectionManager create(LocalMediaManager localMediaManager) {
        return new MediaMuteAwaitConnectionManager(this.mainExecutor, localMediaManager, this.context, this.deviceIconUtil, this.logger);
    }
}
