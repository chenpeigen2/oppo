package com.android.personalcontext.ace.visualizer.connector;

import android.service.personalcontext.hint.ContextHint;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.InsightCollection;
import com.android.systemui.personalcontext.dagger.PersonalContextModuleCompat$Companion$providePrototypeTransformCompat$1;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class VisualizerServiceConnectorImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VisualizerServiceConnectorImpl f$0;

    public /* synthetic */ VisualizerServiceConnectorImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        VisualizerServiceConnectorImpl visualizerServiceConnectorImpl = this.f$0;
        switch (i) {
            case 0:
                return ((PersonalContextModuleCompat$Companion$providePrototypeTransformCompat$1) visualizerServiceConnectorImpl.prototypeTransformationCompat).transform((ContextHint) obj);
            case 1:
                return ((PersonalContextModuleCompat$Companion$providePrototypeTransformCompat$1) visualizerServiceConnectorImpl.prototypeTransformationCompat).transform((ContextInsight) obj);
            default:
                return ((PersonalContextModuleCompat$Companion$providePrototypeTransformCompat$1) visualizerServiceConnectorImpl.prototypeTransformationCompat).transformChildren((InsightCollection) obj);
        }
    }
}
