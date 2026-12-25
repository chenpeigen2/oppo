package com.android.systemui.personalcontext;

import android.content.Context;
import android.service.personalcontext.RenderToken;
import android.service.personalcontext.embedded.InsightSurfaceClientInfo;
import android.service.personalcontext.embedded.InsightSurfaceVisualizerService;
import android.service.personalcontext.insight.PublishedContextInsight;
import android.view.View;
import com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfoKt;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsightKt;
import com.android.personalcontext.ace.common.wrappers.IRenderTokenKt;
import com.android.personalcontext.ace.visualizer.connector.VisualizerServiceConnector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysuiVisualizerService extends InsightSurfaceVisualizerService {
    private final VisualizerServiceConnector connector;

    public SysuiVisualizerService(VisualizerServiceConnector visualizerServiceConnector) {
        this.connector = visualizerServiceConnector;
    }

    public void onClientConnected(InsightSurfaceClientInfo insightSurfaceClientInfo) {
        this.connector.onClientConnected(insightSurfaceClientInfo);
    }

    public void onClientDisconnected(InsightSurfaceClientInfo insightSurfaceClientInfo) {
        this.connector.onClientDisconnected(IInsightSurfaceClientInfoKt.wrap(insightSurfaceClientInfo));
    }

    public boolean onClientUpdated(InsightSurfaceClientInfo insightSurfaceClientInfo, InsightSurfaceClientInfo insightSurfaceClientInfo2) {
        return this.connector.onClientUpdated(IInsightSurfaceClientInfoKt.wrap(insightSurfaceClientInfo), IInsightSurfaceClientInfoKt.wrap(insightSurfaceClientInfo2));
    }

    public View onCreateEmbeddedView(Context context, PublishedContextInsight publishedContextInsight, RenderToken renderToken, InsightSurfaceClientInfo insightSurfaceClientInfo) {
        return this.connector.onCreateEmbeddedView(context, IPublishedContextInsightKt.wrap(publishedContextInsight), renderToken != null ? IRenderTokenKt.wrap(renderToken) : null, IInsightSurfaceClientInfoKt.wrap(insightSurfaceClientInfo));
    }
}
