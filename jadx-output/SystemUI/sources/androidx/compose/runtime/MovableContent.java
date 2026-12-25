package androidx.compose.runtime;

import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MovableContent {
    private final Function3 content;

    public MovableContent(Function3 function3) {
        this.content = function3;
    }

    public final Function3 getContent() {
        return this.content;
    }
}
