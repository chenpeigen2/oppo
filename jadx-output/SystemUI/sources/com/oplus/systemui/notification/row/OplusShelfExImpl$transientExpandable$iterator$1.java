package com.oplus.systemui.notification.row;

import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusShelfExImpl$transientExpandable$iterator$1 implements Iterator, KMappedMarker {
    public /* synthetic */ NotificationStackScrollLayout $nssl;
    public int currIndex;

    public final int getCurrIndex() {
        return this.currIndex;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int transientViewCount = this.$nssl.getTransientViewCount();
        int i = this.currIndex + 1;
        this.currIndex = i;
        return i >= 0 && i < transientViewCount;
    }

    @Override // java.util.Iterator
    public final Object next() {
        View transientView = this.$nssl.getTransientView(this.currIndex);
        if (transientView instanceof ExpandableView) {
            return (ExpandableView) transientView;
        }
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setCurrIndex(int i) {
        this.currIndex = i;
    }
}
