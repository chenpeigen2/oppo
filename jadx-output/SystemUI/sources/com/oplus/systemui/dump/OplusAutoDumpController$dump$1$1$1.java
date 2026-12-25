package com.oplus.systemui.dump;

import java.io.PrintWriter;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusAutoDumpController$dump$1$1$1 implements Consumer {
    public /* synthetic */ PrintWriter $pw;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.$pw.println((String) obj);
    }
}
