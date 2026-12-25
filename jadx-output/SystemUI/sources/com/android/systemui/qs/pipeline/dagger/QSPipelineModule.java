package com.android.systemui.qs.pipeline.dagger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class QSPipelineModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LogBuffer provideQSTileListLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, QSPipelineLogger.TILE_LIST_TAG, 700, false, null, 24);
        }

        public final LogBuffer provideQSUpgraderLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, QSPipelineLogger.UPGRADER_TAG, 50, false, null, 24);
        }

        public final LogBuffer providesQSRestoreLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, QSPipelineLogger.RESTORE_TAG, 50, false, null, 24);
        }
    }
}
