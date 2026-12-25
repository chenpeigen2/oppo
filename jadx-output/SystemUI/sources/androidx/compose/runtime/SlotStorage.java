package androidx.compose.runtime;

import androidx.collection.ObjectList;
import androidx.collection.ScatterMap;
import androidx.compose.runtime.composer.RememberManager;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SlotStorage {
    public abstract void clear(RememberManager rememberManager);

    public abstract void deactivateAll(RememberManager rememberManager);

    public abstract void disposeUnusedMovableContent(RememberManager rememberManager, MovableContentState movableContentState);

    public abstract ScatterMap extractNestedStates(Applier applier, ObjectList objectList);

    public abstract Iterable<Object> getSlots();

    public abstract boolean groupContainsAnchor(int i, Anchor anchor);

    public abstract boolean inGroup(Anchor anchor, Anchor anchor2);

    public abstract void invalidateAll();

    public abstract List<RecomposeScopeImpl> invalidateGroupsWithKey(int i);

    public abstract boolean ownsRecomposeScope(RecomposeScopeImpl recomposeScopeImpl);

    public abstract String toDebugString();

    public abstract void verifyWellFormed();
}
