package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.insight.ContextInsight;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueue;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CallFeedbackKt {
    private static final String TAG = "CallFeedback";

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CardFeedback(android.service.personalcontext.insight.ContextInsight r35, boolean r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.call.CallFeedbackKt.CardFeedback(android.service.personalcontext.insight.ContextInsight, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void FeedbackButton(Modifier modifier, ImageVector imageVector, Function0 function0, Composer composer, int i) {
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2126680256);
        int i2 = i | 6 | (composerStartRestartGroup.changed(imageVector) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2126680256, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.FeedbackButton (CallFeedback.kt:136)");
            }
            CallFeedbackKt$$ExternalSyntheticLambda6 callFeedbackKt$$ExternalSyntheticLambda6 = new CallFeedbackKt$$ExternalSyntheticLambda6();
            callFeedbackKt$$ExternalSyntheticLambda6.f$0 = imageVector;
            VarHandle.storeStoreFence();
            function02 = function0;
            IconButtonKt.IconButton(function02, (Modifier) companion, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, (Function2) ComposableLambdaKt.rememberComposableLambda(293481310, true, callFeedbackKt$$ExternalSyntheticLambda6, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 6) & 14) | 1572912, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = companion;
        } else {
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallFeedbackKt$$ExternalSyntheticLambda7 callFeedbackKt$$ExternalSyntheticLambda7 = new CallFeedbackKt$$ExternalSyntheticLambda7();
            callFeedbackKt$$ExternalSyntheticLambda7.f$0 = modifier;
            callFeedbackKt$$ExternalSyntheticLambda7.f$1 = imageVector;
            callFeedbackKt$$ExternalSyntheticLambda7.f$2 = function02;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callFeedbackKt$$ExternalSyntheticLambda7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FeedbackButtons(android.service.personalcontext.insight.ContextInsight r19, boolean r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.call.CallFeedbackKt.FeedbackButtons(android.service.personalcontext.insight.ContextInsight, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void FeedbackButtons$reportEvent(TrafficShaperQueue trafficShaperQueue, InsightEventReporterCompat insightEventReporterCompat, PersonalContextManager personalContextManager, IPublishedContextInsight iPublishedContextInsight, ContextInsight contextInsight, IRenderToken iRenderToken, int i) {
        CallFeedbackKt$$ExternalSyntheticLambda4 callFeedbackKt$$ExternalSyntheticLambda4 = new CallFeedbackKt$$ExternalSyntheticLambda4();
        callFeedbackKt$$ExternalSyntheticLambda4.f$0 = insightEventReporterCompat;
        callFeedbackKt$$ExternalSyntheticLambda4.f$1 = personalContextManager;
        callFeedbackKt$$ExternalSyntheticLambda4.f$2 = iPublishedContextInsight;
        callFeedbackKt$$ExternalSyntheticLambda4.f$3 = contextInsight;
        callFeedbackKt$$ExternalSyntheticLambda4.f$4 = i;
        callFeedbackKt$$ExternalSyntheticLambda4.f$5 = iRenderToken;
        VarHandle.storeStoreFence();
        CallFeedbackKt$$ExternalSyntheticLambda5 callFeedbackKt$$ExternalSyntheticLambda5 = new CallFeedbackKt$$ExternalSyntheticLambda5();
        callFeedbackKt$$ExternalSyntheticLambda5.f$0 = i;
        VarHandle.storeStoreFence();
        ((TrafficShaperQueueImpl) trafficShaperQueue).enqueue(callFeedbackKt$$ExternalSyntheticLambda4, callFeedbackKt$$ExternalSyntheticLambda5);
    }
}
