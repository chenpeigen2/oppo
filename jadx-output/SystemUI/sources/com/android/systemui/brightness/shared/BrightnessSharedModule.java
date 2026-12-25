package com.android.systemui.brightness.shared;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface BrightnessSharedModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final LogBuffer providesBrightnessLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "BrightnessLog", 50, false, null, 28);
        }

        public final TableLogBuffer providesBrightnessTableLog(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("BrightnessTableLog", 50);
        }
    }
}
