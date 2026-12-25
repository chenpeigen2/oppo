package com.android.personalcontext.ace.visualizer.compat;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.RenderToken;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.PublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface InsightEventReporterCompat {
    default void reportChildInsightEvent(PersonalContextManager personalContextManager, IPublishedContextInsight iPublishedContextInsight, ContextInsight contextInsight, int i, IRenderToken iRenderToken) {
        RenderToken renderTokenUnwrap;
        PublishedContextInsight publishedContextInsightUnwrap = iPublishedContextInsight.unwrap();
        if (publishedContextInsightUnwrap == null || (renderTokenUnwrap = iRenderToken.unwrap()) == null) {
            return;
        }
        personalContextManager.reportInsightEvent(publishedContextInsightUnwrap, i, renderTokenUnwrap);
    }
}
