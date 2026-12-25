package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.hint.CallHint;
import android.service.personalcontext.hint.ContextHint;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import android.util.Log;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.visualizer.compat.CardInsightCompat;
import com.android.personalcontext.ace.visualizer.templates.VisualizerTemplate;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallVisualizerTemplate implements VisualizerTemplate {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CallVisualizerTemplate";
    private final CardInsightCompat cardInsightCompat;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CallVisualizerTemplate(CardInsightCompat cardInsightCompat) {
        this.cardInsightCompat = cardInsightCompat;
    }

    @Override // com.android.personalcontext.ace.visualizer.templates.VisualizerTemplate
    public Function2 handleInsight(IPublishedContextInsight iPublishedContextInsight) {
        CallHint callHint;
        Log.i(TAG, "[CallEmbedded] handleInsight init");
        ContextInsight insight = iPublishedContextInsight.getInsight();
        Iterator it = insight.getOriginHints().iterator();
        while (true) {
            if (!it.hasNext()) {
                callHint = null;
                break;
            }
            ContextHint contextHint = ((PublishedContextHint) it.next()).getContextHint();
            if (!(contextHint instanceof CallHint)) {
                contextHint = null;
            }
            callHint = (CallHint) contextHint;
            if (callHint != null) {
                break;
            }
        }
        if (callHint == null) {
            return null;
        }
        Log.i(TAG, "[CallEmbedded] CallHint found, converting to widget");
        CallVisualizerWidget callVisualizerWidget = CallInsightConverter.INSTANCE.toCallVisualizerWidget(insight, this.cardInsightCompat);
        Log.i(TAG, "[CallEmbedded] Returning CallTemplate");
        CallVisualizerTemplate$$ExternalSyntheticLambda0 callVisualizerTemplate$$ExternalSyntheticLambda0 = new CallVisualizerTemplate$$ExternalSyntheticLambda0();
        callVisualizerTemplate$$ExternalSyntheticLambda0.f$0 = callVisualizerWidget;
        VarHandle.storeStoreFence();
        return ComposableLambdaKt.composableLambdaInstance(-1804086661, true, callVisualizerTemplate$$ExternalSyntheticLambda0);
    }
}
