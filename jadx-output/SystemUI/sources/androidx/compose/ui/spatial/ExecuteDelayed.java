package androidx.compose.ui.spatial;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ExecuteDelayed {
    Object executeDelayed(long j, Function0 function0);

    void removeDelayedExecution(Object obj);
}
