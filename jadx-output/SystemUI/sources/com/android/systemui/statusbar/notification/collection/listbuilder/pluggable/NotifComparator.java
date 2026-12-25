package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotifComparator extends Pluggable implements Comparator {
    @Override // java.util.Comparator
    public abstract int compare(PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2);
}
