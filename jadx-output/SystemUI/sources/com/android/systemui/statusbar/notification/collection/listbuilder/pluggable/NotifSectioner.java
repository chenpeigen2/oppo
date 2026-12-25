package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import android.annotation.Nullable;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NotifSectioner extends Pluggable {
    public final int mBucket;

    public NotifSectioner(String str, int i) {
        super(str);
        this.mBucket = i;
    }

    public final int getBucket() {
        return this.mBucket;
    }

    @Nullable
    public NotifComparator getComparator() {
        return null;
    }

    @Nullable
    public NodeController getHeaderNodeController() {
        return null;
    }

    public abstract boolean isInSection(PipelineEntry pipelineEntry);

    public void onEntriesUpdated(List list) {
    }
}
