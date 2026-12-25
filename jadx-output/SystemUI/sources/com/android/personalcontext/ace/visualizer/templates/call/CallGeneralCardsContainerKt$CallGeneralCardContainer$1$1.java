package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.PersonalContextManager;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueue;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueImpl;
import java.lang.invoke.VarHandle;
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
final class CallGeneralCardsContainerKt$CallGeneralCardContainer$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CallVisualizerGeneralCard $card;
    final /* synthetic */ InsightEventReporterCompat $insightEventReporter;
    final /* synthetic */ PersonalContextManager $personalContextManager;
    final /* synthetic */ IPublishedContextInsight $publishedInsight;
    final /* synthetic */ IRenderToken $renderToken;
    final /* synthetic */ TrafficShaperQueue $trafficShaperQueue;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallGeneralCardsContainerKt$CallGeneralCardContainer$1$1(TrafficShaperQueue trafficShaperQueue, InsightEventReporterCompat insightEventReporterCompat, PersonalContextManager personalContextManager, IPublishedContextInsight iPublishedContextInsight, CallVisualizerGeneralCard callVisualizerGeneralCard, IRenderToken iRenderToken, Continuation continuation) {
        super(2, continuation);
        this.$trafficShaperQueue = trafficShaperQueue;
        this.$insightEventReporter = insightEventReporterCompat;
        this.$personalContextManager = personalContextManager;
        this.$publishedInsight = iPublishedContextInsight;
        this.$card = callVisualizerGeneralCard;
        this.$renderToken = iRenderToken;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CallGeneralCardsContainerKt$CallGeneralCardContainer$1$1(this.$trafficShaperQueue, this.$insightEventReporter, this.$personalContextManager, this.$publishedInsight, this.$card, this.$renderToken, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CallGeneralCardsContainerKt$CallGeneralCardContainer$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        TrafficShaperQueue trafficShaperQueue = this.$trafficShaperQueue;
        InsightEventReporterCompat insightEventReporterCompat = this.$insightEventReporter;
        PersonalContextManager personalContextManager = this.$personalContextManager;
        IPublishedContextInsight iPublishedContextInsight = this.$publishedInsight;
        CallVisualizerGeneralCard callVisualizerGeneralCard = this.$card;
        IRenderToken iRenderToken = this.$renderToken;
        CallGeneralCardsContainerKt$$ExternalSyntheticLambda6 callGeneralCardsContainerKt$$ExternalSyntheticLambda6 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda6();
        callGeneralCardsContainerKt$$ExternalSyntheticLambda6.f$0 = insightEventReporterCompat;
        callGeneralCardsContainerKt$$ExternalSyntheticLambda6.f$1 = personalContextManager;
        callGeneralCardsContainerKt$$ExternalSyntheticLambda6.f$2 = iPublishedContextInsight;
        callGeneralCardsContainerKt$$ExternalSyntheticLambda6.f$3 = callVisualizerGeneralCard;
        callGeneralCardsContainerKt$$ExternalSyntheticLambda6.f$5 = iRenderToken;
        VarHandle.storeStoreFence();
        CallGeneralCardsContainerKt$$ExternalSyntheticLambda3 callGeneralCardsContainerKt$$ExternalSyntheticLambda3 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda3(1);
        VarHandle.storeStoreFence();
        ((TrafficShaperQueueImpl) trafficShaperQueue).enqueue(callGeneralCardsContainerKt$$ExternalSyntheticLambda6, callGeneralCardsContainerKt$$ExternalSyntheticLambda3);
        return Unit.INSTANCE;
    }
}
