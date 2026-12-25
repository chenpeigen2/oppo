package com.android.wm.shell.common;

import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BoostExecutor extends Executor {
    default Looper getLooper() {
        return Looper.myLooper();
    }

    default boolean isBoosted() {
        return false;
    }

    default void resetBoost() {
    }

    default void setBoost() {
    }
}
