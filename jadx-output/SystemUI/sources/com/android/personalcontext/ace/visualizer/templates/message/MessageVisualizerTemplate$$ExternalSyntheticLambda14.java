package com.android.personalcontext.ace.visualizer.templates.message;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.systemui.personalcontext.dagger.PersonalContextModuleCompat$Companion$provideInsightEventReporterCompat$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageVisualizerTemplate$$ExternalSyntheticLambda14 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ InsightEventReporterCompat f$1;
    public /* synthetic */ PersonalContextManager f$2;
    public /* synthetic */ IPublishedContextInsight f$3;
    public /* synthetic */ ContextInsight f$4;
    public /* synthetic */ IRenderToken f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        InsightEventReporterCompat insightEventReporterCompat = this.f$1;
        PersonalContextManager personalContextManager = this.f$2;
        IPublishedContextInsight iPublishedContextInsight = this.f$3;
        ContextInsight contextInsight = this.f$4;
        IRenderToken iRenderToken = this.f$5;
        function0.invoke();
        if (personalContextManager != null) {
            ((PersonalContextModuleCompat$Companion$provideInsightEventReporterCompat$1) insightEventReporterCompat).reportChildInsightEvent(personalContextManager, iPublishedContextInsight, contextInsight, 3, iRenderToken);
        }
        return Unit.INSTANCE;
    }
}
