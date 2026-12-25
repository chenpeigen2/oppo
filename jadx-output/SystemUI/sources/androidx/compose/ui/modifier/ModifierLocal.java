package androidx.compose.ui.modifier;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ModifierLocal {
    private final Function0 defaultFactory;

    public ModifierLocal(Function0 function0) {
        this.defaultFactory = function0;
    }

    public final Function0 getDefaultFactory$ui() {
        return this.defaultFactory;
    }
}
