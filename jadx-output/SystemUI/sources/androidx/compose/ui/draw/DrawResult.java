package androidx.compose.ui.draw;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DrawResult {
    private Function1 block;

    public DrawResult(Function1 function1) {
        this.block = function1;
    }

    public final Function1 getBlock$ui() {
        return this.block;
    }

    public final void setBlock$ui(Function1 function1) {
        this.block = function1;
    }
}
