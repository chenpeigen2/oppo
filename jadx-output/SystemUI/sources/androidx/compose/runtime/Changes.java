package androidx.compose.runtime;

import androidx.compose.runtime.composer.DebugStringFormattable;
import androidx.compose.runtime.composer.RememberManager;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class Changes extends DebugStringFormattable {
    public abstract void clear();

    public abstract void execute(SlotStorage slotStorage, Applier applier, RememberManager rememberManager, CompositionErrorContextImpl compositionErrorContextImpl);

    public abstract boolean isEmpty();
}
