package com.android.systemui.notifications.ui.composable;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContentZOrderSorter {
    private final SceneContainerConfig config;
    private final Lazy zOrderedKeys$delegate;

    public ContentZOrderSorter(SceneContainerConfig sceneContainerConfig) {
        this.config = sceneContainerConfig;
        ContentZOrderSorter$$ExternalSyntheticLambda0 contentZOrderSorter$$ExternalSyntheticLambda0 = new ContentZOrderSorter$$ExternalSyntheticLambda0();
        contentZOrderSorter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.zOrderedKeys$delegate = LazyKt__LazyJVMKt.lazy(contentZOrderSorter$$ExternalSyntheticLambda0);
    }

    private final List<ContentKey> getZOrderedKeys() {
        return (List) this.zOrderedKeys$delegate.getValue();
    }

    public final ContentKey getHighestZ(Set<? extends ContentKey> set) {
        ContentKey contentKeyPrevious;
        List<ContentKey> zOrderedKeys = getZOrderedKeys();
        ListIterator<ContentKey> listIterator = zOrderedKeys.listIterator(zOrderedKeys.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                contentKeyPrevious = null;
                break;
            }
            contentKeyPrevious = listIterator.previous();
            if (set.contains(contentKeyPrevious)) {
                break;
            }
        }
        return contentKeyPrevious;
    }

    public final ContentKey getLowestZ(Set<? extends ContentKey> set) {
        Object next;
        Iterator<T> it = getZOrderedKeys().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (set.contains((ContentKey) next)) {
                break;
            }
        }
        return (ContentKey) next;
    }
}
