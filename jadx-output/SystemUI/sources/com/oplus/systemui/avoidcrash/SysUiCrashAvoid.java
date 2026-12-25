package com.oplus.systemui.avoidcrash;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SysUiCrashAvoid {
    void avoidEffective(Context context, int i);

    void avoidIneffective(Context context, int i);

    void doAvoid(Context context);

    boolean getEnable(Context context);

    String getName();

    int getPriority();

    default void onSystemUIRestart(Context context, long j) {
    }
}
