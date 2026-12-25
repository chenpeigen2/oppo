package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.insight.DisplayInsight;
import android.service.personalcontext.insight.InsightDisplayDetails;
import com.android.personalcontext.ace.visualizer.templates.call.CallVisualizerRowItemText;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallInsightConverter {
    public static final CallInsightConverter INSTANCE = new CallInsightConverter();
    private static final String TAG = "CallInsightConverter";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x000f A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.android.personalcontext.ace.visualizer.templates.call.CallVisualizerGeneralCard] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.android.personalcontext.ace.visualizer.templates.call.CallVisualizerGeneralCard] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List toCallVisualizerGeneralCards(android.service.personalcontext.insight.InsightCollection r13) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.call.CallInsightConverter.toCallVisualizerGeneralCards(android.service.personalcontext.insight.InsightCollection):java.util.List");
    }

    public static CallVisualizerRowItem toCallVisualizerRowItem(DisplayInsight displayInsight) {
        String string;
        String string2;
        String string3;
        InsightDisplayDetails details = displayInsight.getDetails();
        CharSequence title = details.getTitle();
        String str = "";
        if (title == null || (string = title.toString()) == null) {
            string = "";
        }
        CallVisualizerRowItemText.TextSize textSize = CallVisualizerRowItemText.TextSize.MEDIUM;
        CallVisualizerRowItemText callVisualizerRowItemText = new CallVisualizerRowItemText(string, textSize);
        CharSequence contentDescription = details.getContentDescription();
        if (contentDescription == null || (string2 = contentDescription.toString()) == null) {
            string2 = "";
        }
        CallVisualizerRowItemText callVisualizerRowItemText2 = new CallVisualizerRowItemText(string2, textSize);
        CharSequence contentDescription2 = details.getContentDescription();
        if (contentDescription2 != null && (string3 = contentDescription2.toString()) != null) {
            str = string3;
        }
        return new CallVisualizerRowItem(callVisualizerRowItemText, callVisualizerRowItemText2, null, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.personalcontext.ace.visualizer.templates.call.CallVisualizerWidget toCallVisualizerWidget(android.service.personalcontext.insight.ContextInsight r22, com.android.personalcontext.ace.visualizer.compat.CardInsightCompat r23) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.call.CallInsightConverter.toCallVisualizerWidget(android.service.personalcontext.insight.ContextInsight, com.android.personalcontext.ace.visualizer.compat.CardInsightCompat):com.android.personalcontext.ace.visualizer.templates.call.CallVisualizerWidget");
    }
}
