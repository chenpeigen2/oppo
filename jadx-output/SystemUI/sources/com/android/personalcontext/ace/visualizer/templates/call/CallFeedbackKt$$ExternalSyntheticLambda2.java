package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.insight.ContextInsight;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallFeedbackKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContextInsight f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ CallFeedbackKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContextInsight contextInsight = this.f$0;
                boolean z = this.f$1;
                int i = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).intValue();
                CallFeedbackKt.FeedbackButtons(contextInsight, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                ContextInsight contextInsight2 = this.f$0;
                boolean z2 = this.f$1;
                int i3 = this.f$2;
                int i4 = this.f$3;
                ((Integer) obj2).intValue();
                CallFeedbackKt.CardFeedback(contextInsight2, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
