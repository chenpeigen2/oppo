package com.oplusos.systemui.common.concurrency;

import android.os.HandlerThread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusThreadFactory {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String TAG = "OplusThreadFactory";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String TAG = "OplusThreadFactory";
    }

    HandlerThread buildNewBgThread(String str);

    HandlerThread buildNewThread(String str);

    HandlerThread buildNewThread(String str, int i);
}
