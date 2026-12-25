package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.insight.DisplayInsight;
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
final class CallWidgetContainerKt$WidgetShowAllResultsButton$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DisplayInsight $ctaInsight;
    final /* synthetic */ InsightEventReporterCompat $insightEventReporter;
    final /* synthetic */ PersonalContextManager $personalContextManager;
    final /* synthetic */ IPublishedContextInsight $publishedInsight;
    final /* synthetic */ IRenderToken $renderToken;
    final /* synthetic */ TrafficShaperQueue $trafficShaperQueue;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallWidgetContainerKt$WidgetShowAllResultsButton$1$1(TrafficShaperQueue trafficShaperQueue, InsightEventReporterCompat insightEventReporterCompat, PersonalContextManager personalContextManager, IPublishedContextInsight iPublishedContextInsight, DisplayInsight displayInsight, IRenderToken iRenderToken, Continuation continuation) {
        super(2, continuation);
        this.$trafficShaperQueue = trafficShaperQueue;
        this.$insightEventReporter = insightEventReporterCompat;
        this.$personalContextManager = personalContextManager;
        this.$publishedInsight = iPublishedContextInsight;
        this.$ctaInsight = displayInsight;
        this.$renderToken = iRenderToken;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CallWidgetContainerKt$WidgetShowAllResultsButton$1$1(this.$trafficShaperQueue, this.$insightEventReporter, this.$personalContextManager, this.$publishedInsight, this.$ctaInsight, this.$renderToken, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CallWidgetContainerKt$WidgetShowAllResultsButton$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CallWidgetContainerKt.WidgetShowAllResultsButton$reportEvent(this.$trafficShaperQueue, this.$insightEventReporter, this.$personalContextManager, this.$publishedInsight, this.$ctaInsight, this.$renderToken, 1);
        return Unit.INSTANCE;
    }
}
