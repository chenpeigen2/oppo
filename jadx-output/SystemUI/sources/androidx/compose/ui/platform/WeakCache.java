package androidx.compose.ui.platform;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.node.OwnedLayer;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WeakCache {
    private final MutableVector values = new MutableVector(new Reference[16], 0);
    private final ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();

    public final int getSize() {
        Reference<? extends Object> referencePoll;
        do {
            referencePoll = this.referenceQueue.poll();
            if (referencePoll != null) {
                this.values.remove(referencePoll);
            }
        } while (referencePoll != null);
        return this.values.getSize();
    }

    public final Object pop() {
        Reference<? extends Object> referencePoll;
        do {
            referencePoll = this.referenceQueue.poll();
            if (referencePoll != null) {
                this.values.remove(referencePoll);
            }
        } while (referencePoll != null);
        while (this.values.getSize() != 0) {
            Object obj = ((Reference) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, this.values)).get();
            if (obj != null) {
                return obj;
            }
        }
        return null;
    }

    public final void push(OwnedLayer ownedLayer) {
        Reference<? extends Object> referencePoll;
        do {
            referencePoll = this.referenceQueue.poll();
            if (referencePoll != null) {
                this.values.remove(referencePoll);
            }
        } while (referencePoll != null);
        this.values.add(new WeakReference(ownedLayer, this.referenceQueue));
    }
}
