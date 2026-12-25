package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AlignmentLine {
    public static final Companion Companion = new Companion();
    private final Function2 merger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AlignmentLine(Function2 function2) {
        this.merger = function2;
    }

    public final Function2 getMerger$ui() {
        return this.merger;
    }
}
