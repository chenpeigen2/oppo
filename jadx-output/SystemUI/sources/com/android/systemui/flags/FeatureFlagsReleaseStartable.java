package com.android.systemui.flags;

import com.android.systemui.CoreStartable;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FeatureFlagsReleaseStartable implements CoreStartable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flags.FeatureFlagsReleaseStartable$1, reason: invalid class name */
    public final class AnonymousClass1 implements Dumpable {
        public /* synthetic */ FeatureFlags $featureFlags;

        @Override // com.android.systemui.Dumpable
        public final void dump(PrintWriter printWriter, String[] strArr) {
            this.$featureFlags.dump(printWriter, strArr);
        }
    }

    public FeatureFlagsReleaseStartable(DumpManager dumpManager, FeatureFlags featureFlags) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$featureFlags = featureFlags;
        VarHandle.storeStoreFence();
        dumpManager.registerCriticalDumpable("SysUIFlags", anonymousClass1);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
