package com.oplus.systemui.recents;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.LauncherNotifyEx;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LauncherNotifyExImpl extends LauncherNotifyEx implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LauncherNotifyExImpl";
    public boolean isInRecents;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "LauncherNotifyExImpl isInRecents: ", this.isInRecents);
    }

    @Override // com.android.systemui.LauncherNotifyEx
    public final boolean isInRecents() {
        return this.isInRecents;
    }

    @Override // com.android.systemui.LauncherNotifyEx
    public final void notifySwipeToRecentFinished(boolean z) {
        this.isInRecents = z;
    }
}
