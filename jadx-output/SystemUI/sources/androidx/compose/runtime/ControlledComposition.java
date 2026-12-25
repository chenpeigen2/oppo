package androidx.compose.runtime;

import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ControlledComposition extends Composition {
    void composeContent(Function2 function2);

    <R> R delegateInvalidations(ControlledComposition controlledComposition, int i, Function0 function0);

    void disposeUnusedMovableContent(MovableContentState movableContentState);

    ShouldPauseCallback getAndSetShouldPauseCallback(ShouldPauseCallback shouldPauseCallback);

    @Override // androidx.compose.runtime.Composition, androidx.compose.runtime.ReusableComposition, androidx.compose.runtime.PausableComposition
    /* synthetic */ boolean getHasInvalidations();

    boolean getHasPendingChanges();

    void insertMovableContent(List<Pair<MovableContentStateReference, MovableContentStateReference>> list);

    boolean observesAnyOf(Set<? extends Object> set);

    void prepareCompose(Function0 function0);

    void recordModificationsOf(Set<? extends Object> set);

    void recordReadOf(Object obj);

    void recordWriteOf(Object obj);

    @Override // androidx.compose.runtime.Composition, androidx.compose.runtime.ReusableComposition, androidx.compose.runtime.PausableComposition
    /* synthetic */ void setContent(Function2 function2);
}
