package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.insight.DisplayInsight;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueue;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueImpl;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CallWidgetContainerKt {
    private static final String TAG = "CallWidgetContainer";

    /* JADX WARN: Removed duplicated region for block: B:92:0x022e  */
    @android.annotation.SuppressLint({"FlaggedApi", "NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CallWidgetContainer(com.android.personalcontext.ace.visualizer.templates.call.CallVisualizerWidget r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.call.CallWidgetContainerKt.CallWidgetContainer(com.android.personalcontext.ace.visualizer.templates.call.CallVisualizerWidget, androidx.compose.runtime.Composer, int):void");
    }

    public static final void WidgetAiDisclaimer(DisplayInsight displayInsight, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(829944763);
        int i2 = i | (composerStartRestartGroup.changedInstance(displayInsight) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(829944763, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.WidgetAiDisclaimer (CallWidgetContainer.kt:124)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Modifier modifierM504size3ABfNKs = SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(16.0f));
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.gs_call_info_vd_theme_24, composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            IconKt.m1371Iconww6aTOc(painterPainterResource, (String) null, modifierM504size3ABfNKs, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), composerStartRestartGroup, 440, 0);
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, Dp.m4514constructorimpl(8.0f)), composerStartRestartGroup, 6);
            TextKt.m1734TextNvy7gAk(String.valueOf(displayInsight.getDetails().getTitle()), null, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getLabelSmall(), composerStartRestartGroup, 0, 0, 131066);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallWidgetContainerKt$$ExternalSyntheticLambda5 callWidgetContainerKt$$ExternalSyntheticLambda5 = new CallWidgetContainerKt$$ExternalSyntheticLambda5();
            callWidgetContainerKt$$ExternalSyntheticLambda5.f$0 = displayInsight;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callWidgetContainerKt$$ExternalSyntheticLambda5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void WidgetShowAllResultsButton(android.service.personalcontext.insight.DisplayInsight r26, kotlin.jvm.functions.Function0 r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.call.CallWidgetContainerKt.WidgetShowAllResultsButton(android.service.personalcontext.insight.DisplayInsight, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void WidgetShowAllResultsButton$reportEvent(TrafficShaperQueue trafficShaperQueue, InsightEventReporterCompat insightEventReporterCompat, PersonalContextManager personalContextManager, IPublishedContextInsight iPublishedContextInsight, DisplayInsight displayInsight, IRenderToken iRenderToken, int i) {
        CallWidgetContainerKt$$ExternalSyntheticLambda6 callWidgetContainerKt$$ExternalSyntheticLambda6 = new CallWidgetContainerKt$$ExternalSyntheticLambda6();
        callWidgetContainerKt$$ExternalSyntheticLambda6.f$0 = insightEventReporterCompat;
        callWidgetContainerKt$$ExternalSyntheticLambda6.f$1 = personalContextManager;
        callWidgetContainerKt$$ExternalSyntheticLambda6.f$2 = iPublishedContextInsight;
        callWidgetContainerKt$$ExternalSyntheticLambda6.f$3 = displayInsight;
        callWidgetContainerKt$$ExternalSyntheticLambda6.f$4 = i;
        callWidgetContainerKt$$ExternalSyntheticLambda6.f$5 = iRenderToken;
        VarHandle.storeStoreFence();
        CallWidgetContainerKt$$ExternalSyntheticLambda7 callWidgetContainerKt$$ExternalSyntheticLambda7 = new CallWidgetContainerKt$$ExternalSyntheticLambda7();
        callWidgetContainerKt$$ExternalSyntheticLambda7.f$0 = i;
        VarHandle.storeStoreFence();
        ((TrafficShaperQueueImpl) trafficShaperQueue).enqueue(callWidgetContainerKt$$ExternalSyntheticLambda6, callWidgetContainerKt$$ExternalSyntheticLambda7);
    }
}
