package com.android.personalcontext.ace.visualizer.compat;

import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ClientSignalCompat {
    default boolean containsPiiHint(ContextInsight contextInsight) {
        return false;
    }

    default void sendPiiClientSignal(IInsightSurfaceClientInfo iInsightSurfaceClientInfo) {
    }
}
