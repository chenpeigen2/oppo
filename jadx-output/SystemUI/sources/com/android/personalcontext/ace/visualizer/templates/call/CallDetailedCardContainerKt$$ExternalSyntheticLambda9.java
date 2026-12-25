package com.android.personalcontext.ace.visualizer.templates.call;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallDetailedCardContainerKt$$ExternalSyntheticLambda9 implements Function1 {
    public /* synthetic */ CallVisualizerRowItem f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, this.f$0.getContentDescription());
        return Unit.INSTANCE;
    }
}
