package com.android.systemui.statusbar.notification.shared;

import android.app.Notification;
import android.content.Context;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class MetricKt {
    public static final Sequence extractMetrics(Notification.MetricStyle metricStyle, Context context) {
        Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(metricStyle.getMetrics());
        MetricKt$$ExternalSyntheticLambda0 metricKt$$ExternalSyntheticLambda0 = new MetricKt$$ExternalSyntheticLambda0();
        metricKt$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        return SequencesKt___SequencesKt.map(sequenceAsSequence, metricKt$$ExternalSyntheticLambda0);
    }
}
