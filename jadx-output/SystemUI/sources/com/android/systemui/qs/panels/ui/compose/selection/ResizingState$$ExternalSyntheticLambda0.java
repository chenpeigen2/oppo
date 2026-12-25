package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.foundation.gestures.DraggableAnchorsConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizingState$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        float f2 = this.f$1;
        DraggableAnchorsConfig draggableAnchorsConfig = (DraggableAnchorsConfig) obj;
        draggableAnchorsConfig.at(QSDragAnchor.Icon, f);
        draggableAnchorsConfig.at(QSDragAnchor.Large, f2);
        return Unit.INSTANCE;
    }
}
