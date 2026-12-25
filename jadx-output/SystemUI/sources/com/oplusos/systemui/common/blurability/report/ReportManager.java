package com.oplusos.systemui.common.blurability.report;

import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ReportManager {
    public static final ReportManager INSTANCE = new ReportManager();
    private static IReport reporter;

    public final IReport getReporter() {
        return null;
    }

    public final void report(String str, HashMap<String, String> map) {
    }

    public final void report(String str, Function0 function0) {
    }

    public final void setReporter(IReport iReport) {
    }
}
