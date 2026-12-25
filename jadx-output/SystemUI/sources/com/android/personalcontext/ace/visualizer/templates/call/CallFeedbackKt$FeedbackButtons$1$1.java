package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class CallFeedbackKt$FeedbackButtons$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ContextInsight $feedbackInsight;
    final /* synthetic */ InsightEventReporterCompat $insightEventReporter;
    final /* synthetic */ PersonalContextManager $personalContextManager;
    final /* synthetic */ IPublishedContextInsight $publishedInsight;
    final /* synthetic */ IRenderToken $renderToken;
    final /* synthetic */ boolean $shouldReportEvent;
    final /* synthetic */ TrafficShaperQueue $trafficShaperQueue;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallFeedbackKt$FeedbackButtons$1$1(boolean z, TrafficShaperQueue trafficShaperQueue, InsightEventReporterCompat insightEventReporterCompat, PersonalContextManager personalContextManager, IPublishedContextInsight iPublishedContextInsight, ContextInsight contextInsight, IRenderToken iRenderToken, Continuation continuation) {
        super(2, continuation);
        this.$shouldReportEvent = z;
        this.$trafficShaperQueue = trafficShaperQueue;
        this.$insightEventReporter = insightEventReporterCompat;
        this.$personalContextManager = personalContextManager;
        this.$publishedInsight = iPublishedContextInsight;
        this.$feedbackInsight = contextInsight;
        this.$renderToken = iRenderToken;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CallFeedbackKt$FeedbackButtons$1$1(this.$shouldReportEvent, this.$trafficShaperQueue, this.$insightEventReporter, this.$personalContextManager, this.$publishedInsight, this.$feedbackInsight, this.$renderToken, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CallFeedbackKt$FeedbackButtons$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (this.$shouldReportEvent) {
            CallFeedbackKt.FeedbackButtons$reportEvent(this.$trafficShaperQueue, this.$insightEventReporter, this.$personalContextManager, this.$publishedInsight, this.$feedbackInsight, this.$renderToken, 1);
        }
        return Unit.INSTANCE;
    }
}
