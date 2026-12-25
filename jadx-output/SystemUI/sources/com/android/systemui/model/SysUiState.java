package com.android.systemui.model;

import com.android.systemui.Dumpable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SysUiState extends Dumpable {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String TABLE_LOG_TAG = "state";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String TABLE_LOG_TAG = "state";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SysUiStateCallback {
        void onSystemUiStateChanged(long j, int i);
    }

    void addCallback(SysUiStateCallback sysUiStateCallback);

    void commitUpdate();

    void destroy();

    int getDisplayId();

    long getFlags();

    void removeCallback(SysUiStateCallback sysUiStateCallback);

    SysUiState setFlag(long j, boolean z);
}
