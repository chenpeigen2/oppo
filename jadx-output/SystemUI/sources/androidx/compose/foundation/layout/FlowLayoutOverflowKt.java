package androidx.compose.foundation.layout;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FlowLayoutOverflowKt {
    public static final Lazy lazyInt(String str, Function0 function0) {
        return new LazyImpl(function0, str);
    }
}
