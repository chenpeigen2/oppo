package com.oplus.systemui.plugins.qs.customize;

import android.util.Log;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeparateQsTileListLogBuffer {
    public static final Companion Companion = new Companion();
    public static final String SEP_TILES_LOG = "SeparateTileListLogger";
    private final LogBuffer logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SeparateQsTileListLogBuffer(LogBuffer logBuffer) {
        this.logger = logBuffer;
    }

    public final LogBuffer getLogger() {
        return this.logger;
    }

    public final void logTile(String str, String str2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", str + LogUtil.SEPARATOR + str2);
        }
        this.logger.log(SEP_TILES_LOG, LogLevel.INFO, str2, (Throwable) null);
    }

    public final void logTile(String str) {
        this.logger.log(SEP_TILES_LOG, LogLevel.INFO, str, (Throwable) null);
    }
}
