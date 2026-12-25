package androidx.compose.ui.layout;

import androidx.compose.runtime.ShouldPauseCallback;
import androidx.compose.ui.layout.SubcomposeLayoutState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PausedPrecompositionImpl extends SubcomposeLayoutState.PausedPrecomposition {
    @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PausedPrecomposition
    /* synthetic */ SubcomposeLayoutState.PrecomposedSlotHandle apply();

    @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PausedPrecomposition
    /* synthetic */ boolean resume(ShouldPauseCallback shouldPauseCallback);
}
