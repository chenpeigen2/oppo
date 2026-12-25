package com.android.personalcontext.ace.visualizer.templates.call;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallGeneralCardsContainerKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ CallVisualizerGeneralCard f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CallVisualizerGeneralCard callVisualizerGeneralCard = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).intValue();
        CallGeneralCardsContainerKt.CallGeneralCardContainer(callVisualizerGeneralCard, z, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
