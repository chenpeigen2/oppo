package com.android.systemui.statusbar.lockscreen;

import android.app.smartspace.SmartspaceTarget;
import java.io.PrintWriter;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenSmartspaceController$dump$2$1 implements Consumer {
    public /* synthetic */ PrintWriter $pw;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        List<SmartspaceTarget> list = (List) obj;
        this.$pw.println("   Number of targets: " + list.size());
        for (SmartspaceTarget smartspaceTarget : list) {
            this.$pw.println("      " + smartspaceTarget);
        }
        this.$pw.println();
    }
}
