package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.State;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.animation.Expandable;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileUiState;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda19 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ State f$10;
    public /* synthetic */ State f$11;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ TileViewModel f$3;
    public /* synthetic */ Expandable f$5;
    public /* synthetic */ TileHapticsViewModel f$6;
    public /* synthetic */ CoroutineScope f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        boolean z3 = this.f$2;
        TileViewModel tileViewModel = this.f$3;
        Expandable expandable = this.f$5;
        TileHapticsViewModel tileHapticsViewModel = this.f$6;
        CoroutineScope coroutineScope = this.f$7;
        Function1 function1 = this.f$8;
        boolean z4 = this.f$9;
        State state = this.f$10;
        State state2 = this.f$11;
        if (!z) {
            return Unit.INSTANCE;
        }
        if (z2 && z3) {
            tileViewModel.toggleClick();
        } else {
            tileViewModel.mainClick(expandable);
        }
        tileHapticsViewModel.setTileInteractionState(TileHapticsViewModel.TileInteractionState.CLICKED);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new TileKt$Tile$3$2$2$2$1$1(z4, z2, state, null), 7);
        if (((TileUiState) state2.getValue()).isToggleable() && z2) {
            function1.invoke(tileViewModel.getSpec());
        }
        return Unit.INSTANCE;
    }
}
