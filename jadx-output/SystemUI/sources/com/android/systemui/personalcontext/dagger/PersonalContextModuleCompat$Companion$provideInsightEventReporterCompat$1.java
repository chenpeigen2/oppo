package com.android.systemui.personalcontext.dagger;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PersonalContextModuleCompat$Companion$provideInsightEventReporterCompat$1 implements InsightEventReporterCompat {
    @Override // com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat
    public /* bridge */ /* synthetic */ void reportChildInsightEvent(PersonalContextManager personalContextManager, IPublishedContextInsight iPublishedContextInsight, ContextInsight contextInsight, int i, IRenderToken iRenderToken) {
        super.reportChildInsightEvent(personalContextManager, iPublishedContextInsight, contextInsight, i, iRenderToken);
    }
}
