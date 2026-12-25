package com.android.personalcontext.ace.visualizer.templates.call;

import android.graphics.drawable.Icon;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallGeneralCardsContainerKt$$ExternalSyntheticLambda14 implements Function2 {
    public /* synthetic */ RowScope f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Icon f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RowScope rowScope = this.f$0;
        boolean z = this.f$1;
        Icon icon = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        CallGeneralCardsContainerKt.SummaryIcon(rowScope, z, icon, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
