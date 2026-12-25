package com.android.systemui;

import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CoreStartable extends Dumpable {
    @Override // com.android.systemui.Dumpable
    default void dump(PrintWriter printWriter, String[] strArr) {
    }

    default boolean isDumpCritical() {
        return true;
    }

    default void onBootCompleted() {
    }

    void start();
}
