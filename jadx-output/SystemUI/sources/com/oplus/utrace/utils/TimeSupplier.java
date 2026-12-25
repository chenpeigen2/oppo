package com.oplus.utrace.utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TimeSupplier {
    public static final Companion Companion = new Companion();
    private static TimeSupplier instance = new TimeSupplier();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public final TimeSupplier getInstance() {
            return TimeSupplier.instance;
        }

        public final void setInstance(TimeSupplier timeSupplier) {
            TimeSupplier.instance = timeSupplier;
        }
    }
}
