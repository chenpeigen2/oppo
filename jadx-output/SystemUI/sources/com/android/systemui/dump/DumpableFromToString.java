package com.android.systemui.dump;

import com.android.systemui.Dumpable;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DumpableFromToString implements Dumpable {
    public Object instance;

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(String.valueOf(this.instance));
    }
}
