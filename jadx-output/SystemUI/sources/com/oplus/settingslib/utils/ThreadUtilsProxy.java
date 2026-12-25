package com.oplus.settingslib.utils;

import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ThreadUtilsProxy {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "ThreadUtilsProxy";
        private static volatile ThreadUtilsProxy proxy;

        public static /* synthetic */ void getProxy$annotations() {
        }

        public final ThreadUtilsProxy getProxy() {
            return null;
        }

        public final void setProxy(ThreadUtilsProxy threadUtilsProxy) {
            Objects.toString(threadUtilsProxy);
        }
    }

    static ThreadUtilsProxy getProxy() {
        Companion.getProxy();
        return null;
    }

    static void setProxy(ThreadUtilsProxy threadUtilsProxy) {
        Companion.setProxy(threadUtilsProxy);
    }
}
