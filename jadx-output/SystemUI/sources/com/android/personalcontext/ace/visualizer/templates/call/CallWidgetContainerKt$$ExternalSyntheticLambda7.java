package com.android.personalcontext.ace.visualizer.templates.call;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallWidgetContainerKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Log.e("CallWidgetContainer", "[CallEmbedded] #WidgetShowAllResultsButton Failed to report InsightEvent: " + this.f$0, (Exception) obj);
        return Unit.INSTANCE;
    }
}
