package com.android.personalcontext.ace.visualizer.templates.message;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.systemui.personalcontext.dagger.PersonalContextModuleCompat$Companion$provideInsightEventReporterCompat$1;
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
final class MessageVisualizerTemplate$MessageOutlinedButton$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ContextInsight $insight;
    final /* synthetic */ InsightEventReporterCompat $insightEventReporter;
    final /* synthetic */ PersonalContextManager $personalContextManager;
    final /* synthetic */ IPublishedContextInsight $publishedInsight;
    final /* synthetic */ IRenderToken $renderToken;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageVisualizerTemplate$MessageOutlinedButton$1$1(InsightEventReporterCompat insightEventReporterCompat, PersonalContextManager personalContextManager, IPublishedContextInsight iPublishedContextInsight, ContextInsight contextInsight, IRenderToken iRenderToken, Continuation continuation) {
        super(2, continuation);
        this.$insightEventReporter = insightEventReporterCompat;
        this.$personalContextManager = personalContextManager;
        this.$publishedInsight = iPublishedContextInsight;
        this.$insight = contextInsight;
        this.$renderToken = iRenderToken;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MessageVisualizerTemplate$MessageOutlinedButton$1$1(this.$insightEventReporter, this.$personalContextManager, this.$publishedInsight, this.$insight, this.$renderToken, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MessageVisualizerTemplate$MessageOutlinedButton$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        InsightEventReporterCompat insightEventReporterCompat = this.$insightEventReporter;
        PersonalContextManager personalContextManager = this.$personalContextManager;
        IPublishedContextInsight iPublishedContextInsight = this.$publishedInsight;
        ContextInsight contextInsight = this.$insight;
        IRenderToken iRenderToken = this.$renderToken;
        if (personalContextManager != null) {
            ((PersonalContextModuleCompat$Companion$provideInsightEventReporterCompat$1) insightEventReporterCompat).reportChildInsightEvent(personalContextManager, iPublishedContextInsight, contextInsight, 1, iRenderToken);
        }
        return Unit.INSTANCE;
    }
}
