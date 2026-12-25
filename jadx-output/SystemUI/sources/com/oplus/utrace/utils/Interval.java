package com.oplus.utrace.utils;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Interval {
    public static final Companion Companion = new Companion();
    public long checkTime;
    public long execTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final boolean checkInternal() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.checkTime < 1000) {
            return false;
        }
        this.checkTime = jCurrentTimeMillis;
        if (jCurrentTimeMillis / 60000 == this.execTime / 60000) {
            return false;
        }
        this.execTime = jCurrentTimeMillis;
        return true;
    }

    public final void exec(Function0 function0) {
        if (checkInternal()) {
            function0.invoke();
        }
    }
}
