package com.android.personalcontext.ace.visualizer.templates.message;

import android.service.personalcontext.insight.ContextInsight;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageVisualizerTemplate$$ExternalSyntheticLambda16 implements Function2 {
    public /* synthetic */ MessageVisualizerTemplate f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ ContextInsight f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MessageVisualizerTemplate messageVisualizerTemplate = this.f$0;
        Function0 function0 = this.f$1;
        ContextInsight contextInsight = this.f$2;
        Function2 function2 = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).getClass();
        messageVisualizerTemplate.MessageOutlinedButton(function0, contextInsight, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
