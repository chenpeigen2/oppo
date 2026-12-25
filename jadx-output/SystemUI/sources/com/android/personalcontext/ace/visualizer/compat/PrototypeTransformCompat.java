package com.android.personalcontext.ace.visualizer.compat;

import android.service.personalcontext.hint.ContextHint;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.InsightCollection;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PrototypeTransformCompat {
    default Object transform(ContextHint contextHint) {
        return null;
    }

    default List<ContextInsight> transformChildren(InsightCollection insightCollection) {
        return null;
    }

    default Object transform(ContextInsight contextInsight) {
        return null;
    }
}
