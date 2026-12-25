package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallFeedbackKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TrafficShaperQueue f$0;
    public /* synthetic */ InsightEventReporterCompat f$1;
    public /* synthetic */ PersonalContextManager f$2;
    public /* synthetic */ IPublishedContextInsight f$3;
    public /* synthetic */ ContextInsight f$4;
    public /* synthetic */ IRenderToken f$5;

    public /* synthetic */ CallFeedbackKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                CallFeedbackKt.FeedbackButtons$reportEvent(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, 7);
                break;
            default:
                CallFeedbackKt.FeedbackButtons$reportEvent(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, 8);
                break;
        }
        return Unit.INSTANCE;
    }
}
