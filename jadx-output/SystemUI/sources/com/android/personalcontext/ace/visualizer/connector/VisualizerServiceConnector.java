package com.android.personalcontext.ace.visualizer.connector;

import android.content.Context;
import android.service.personalcontext.embedded.InsightSurfaceClientInfo;
import android.view.View;
import com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface VisualizerServiceConnector {
    void onClientConnected(InsightSurfaceClientInfo insightSurfaceClientInfo);

    void onClientDisconnected(IInsightSurfaceClientInfo iInsightSurfaceClientInfo);

    boolean onClientUpdated(IInsightSurfaceClientInfo iInsightSurfaceClientInfo, IInsightSurfaceClientInfo iInsightSurfaceClientInfo2);

    View onCreateEmbeddedView(Context context, IPublishedContextInsight iPublishedContextInsight, IRenderToken iRenderToken, IInsightSurfaceClientInfo iInsightSurfaceClientInfo);
}
