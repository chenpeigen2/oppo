package com.android.systemui.statusbar.commandline;

import java.io.PrintWriter;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface Command {
    void execute(PrintWriter printWriter, List<String> list);

    void help(PrintWriter printWriter);
}
