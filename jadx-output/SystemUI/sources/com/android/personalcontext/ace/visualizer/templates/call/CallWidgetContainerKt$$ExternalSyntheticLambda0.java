package com.android.personalcontext.ace.visualizer.templates.call;

import androidx.compose.runtime.MutableState;
import com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallWidgetContainerKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ IInsightSurfaceClientInfo f$0;
    public /* synthetic */ CallVisualizerWidget f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IInsightSurfaceClientInfo iInsightSurfaceClientInfo = this.f$0;
        CallVisualizerWidget callVisualizerWidget = this.f$1;
        this.f$2.setValue(Boolean.valueOf(!((Boolean) r3.getValue()).booleanValue()));
        iInsightSurfaceClientInfo.onReceiveInsight(callVisualizerWidget.getCtaDisplayMoreResults());
        return Unit.INSTANCE;
    }
}
