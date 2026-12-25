package com.android.compose.ui.graphics;

import android.view.ViewGroupOverlay;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DrawInOverlayKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ ViewGroupOverlay f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ViewGroupOverlay viewGroupOverlay = this.f$0;
        Function1 function1 = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        ((Integer) obj2).intValue();
        DrawInOverlayKt.FullScreenComposeViewInOverlay(viewGroupOverlay, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
