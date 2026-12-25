package com.android.systemui.statusbar.quickactions.ui.compose;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class QuickActionsOverlayKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.invoke(LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj, true));
        return Unit.INSTANCE;
    }
}
