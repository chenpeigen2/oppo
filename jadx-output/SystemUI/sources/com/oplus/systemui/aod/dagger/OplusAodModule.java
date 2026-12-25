package com.oplus.systemui.aod.dagger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusAodModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String BUFFER_NAME = "OplusAodLogBuffer";

        public final LogBuffer provideOplusAodLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, BUFFER_NAME, 100, false, null, 28);
        }
    }
}
