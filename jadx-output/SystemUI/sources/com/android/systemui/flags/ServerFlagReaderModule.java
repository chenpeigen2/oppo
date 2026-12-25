package com.android.systemui.flags;

import com.android.systemui.util.DeviceConfigProxy;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ServerFlagReaderModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String SYSUI_NAMESPACE = "systemui";

        public final ServerFlagReader bindsReader(DeviceConfigProxy deviceConfigProxy, Executor executor, boolean z) {
            return new ServerFlagReaderImpl(SYSUI_NAMESPACE, deviceConfigProxy, executor, z);
        }
    }

    static ServerFlagReader bindsReader(DeviceConfigProxy deviceConfigProxy, Executor executor, boolean z) {
        return Companion.bindsReader(deviceConfigProxy, executor, z);
    }
}
