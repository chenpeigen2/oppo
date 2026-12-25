package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.insight.DisplayInsight;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallWidgetContainerKt$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ TrafficShaperQueue f$1;
    public /* synthetic */ InsightEventReporterCompat f$2;
    public /* synthetic */ PersonalContextManager f$3;
    public /* synthetic */ IPublishedContextInsight f$4;
    public /* synthetic */ DisplayInsight f$5;
    public /* synthetic */ IRenderToken f$6;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        CallWidgetContainerKt.WidgetShowAllResultsButton$reportEvent(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, 3);
        function0.invoke();
        return Unit.INSTANCE;
    }
}
