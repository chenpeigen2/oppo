package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.DisplayInsight;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.systemui.personalcontext.dagger.PersonalContextModuleCompat$Companion$provideInsightEventReporterCompat$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallWidgetContainerKt$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ InsightEventReporterCompat f$0;
    public /* synthetic */ PersonalContextManager f$1;
    public /* synthetic */ IPublishedContextInsight f$2;
    public /* synthetic */ DisplayInsight f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ IRenderToken f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InsightEventReporterCompat insightEventReporterCompat = this.f$0;
        PersonalContextManager personalContextManager = this.f$1;
        IPublishedContextInsight iPublishedContextInsight = this.f$2;
        ContextInsight contextInsight = this.f$3;
        int i = this.f$4;
        IRenderToken iRenderToken = this.f$5;
        if (personalContextManager != null) {
            ((PersonalContextModuleCompat$Companion$provideInsightEventReporterCompat$1) insightEventReporterCompat).reportChildInsightEvent(personalContextManager, iPublishedContextInsight, contextInsight, i, iRenderToken);
        }
        return Unit.INSTANCE;
    }
}
