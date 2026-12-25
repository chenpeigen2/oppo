package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.animation.Expandable;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda18 implements Function0 {
    public /* synthetic */ TileHapticsViewModel f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ TileViewModel f$2;
    public /* synthetic */ Expandable f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TileHapticsViewModel tileHapticsViewModel = this.f$0;
        boolean z = this.f$1;
        TileViewModel tileViewModel = this.f$2;
        Expandable expandable = this.f$3;
        tileHapticsViewModel.setTileInteractionState(TileHapticsViewModel.TileInteractionState.LONG_CLICKED);
        if (z) {
            tileViewModel.settingsClick(expandable);
        } else {
            tileViewModel.mainClick(expandable);
        }
        return Unit.INSTANCE;
    }
}
