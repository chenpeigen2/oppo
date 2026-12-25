package com.android.personalcontext.ace.common.wrappers;

import android.service.personalcontext.embedded.InsightSurfaceClientInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class IInsightSurfaceClientInfoKt {
    public static final IInsightSurfaceClientInfo wrap(InsightSurfaceClientInfo insightSurfaceClientInfo) {
        return new InsightSurfaceClientInfoWrapper(insightSurfaceClientInfo);
    }
}
