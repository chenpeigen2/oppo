package kotlinx.coroutines.flow.internal;

import com.oplus.flexibletask.utils.FlexibleUtils;
import kotlinx.coroutines.internal.Symbol;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NullSurrogateKt {
    public static final Symbol NULL = new Symbol(FlexibleUtils.DEFAULT_TAG);
    public static final Symbol UNINITIALIZED = new Symbol("UNINITIALIZED");
    public static final Symbol DONE = new Symbol("DONE");
}
