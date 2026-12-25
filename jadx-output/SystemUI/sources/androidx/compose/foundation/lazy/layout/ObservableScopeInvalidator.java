package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ObservableScopeInvalidator {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static MutableState m597constructorimpl(MutableState mutableState) {
        return mutableState;
    }

    /* renamed from: invalidateScope-impl, reason: not valid java name */
    public static final void m599invalidateScopeimpl(MutableState mutableState) {
        mutableState.setValue(Unit.INSTANCE);
    }
}
