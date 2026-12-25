package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda13 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BoxScope f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        BoxScope boxScope = this.f$0;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                CommunalContainerKt.Scrimmed(boxScope, composer, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
            case 1:
                CommunalContainerKt.BackgroundTopScrim(boxScope, composer, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
            case 2:
                CommunalContainerKt.AnimatedLinearGradient(boxScope, composer, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
            case 3:
                CommunalContainerKt.StaticLinearGradient(boxScope, composer, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
            default:
                CommunalContainerKt.Background(boxScope, composer, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
        }
        return Unit.INSTANCE;
    }
}
