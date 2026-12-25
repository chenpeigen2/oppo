package com.android.systemui.statusbar.pipeline.airplane.shared.impl;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AirplaneModeSharedModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final TableLogBuffer provideAirplaneTableLogBuffer(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("AirplaneTableLog", 30);
        }
    }
}
