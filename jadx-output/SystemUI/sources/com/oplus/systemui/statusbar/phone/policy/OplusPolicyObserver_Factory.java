package com.oplus.systemui.statusbar.phone.policy;

import com.android.systemui.dump.DumpManager;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusPolicyObserver_Factory implements Factory {
    public static OplusPolicyObserver newInstance(DumpManager dumpManager) {
        return new OplusPolicyObserver(dumpManager);
    }
}
