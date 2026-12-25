package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModeTileViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModeTileKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ModeTileType f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ ModeTileViewModel f$3;
    public /* synthetic */ ModeTileDimension f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ModeTileType modeTileType = this.f$0;
        Modifier modifier = this.f$1;
        State state = this.f$2;
        ModeTileViewModel modeTileViewModel = this.f$3;
        ModeTileDimension modeTileDimension = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1696632303, iIntValue, -1, "com.android.systemui.statusbar.policy.ui.dialog.composable.ModeTile.<anonymous> (ModeTile.kt:116)");
            }
            long j = ((Color) state.getValue()).value;
            RoundedCornerShape tileShape = TileShape.INSTANCE.getTileShape(modeTileType);
            ModeTileKt$$ExternalSyntheticLambda2 modeTileKt$$ExternalSyntheticLambda2 = new ModeTileKt$$ExternalSyntheticLambda2();
            modeTileKt$$ExternalSyntheticLambda2.f$0 = modeTileViewModel;
            modeTileKt$$ExternalSyntheticLambda2.f$1 = modeTileDimension;
            VarHandle.storeStoreFence();
            SurfaceKt.m1638SurfaceT9BRK9s(modifier, tileShape, j, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1658761044, true, modeTileKt$$ExternalSyntheticLambda2, composer, 54), composer, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
