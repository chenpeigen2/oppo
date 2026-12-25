package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.animation.Expandable;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda16 implements Function3 {
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ TileHapticsViewModel f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Expandable expandableCreateStateAwareExpandable;
        Function3 function3 = this.f$0;
        TileHapticsViewModel tileHapticsViewModel = this.f$1;
        Expandable expandable = (Expandable) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-89321065, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileExpandable.<anonymous> (Tile.kt:375)");
        }
        if (tileHapticsViewModel != null && (expandableCreateStateAwareExpandable = tileHapticsViewModel.createStateAwareExpandable(expandable)) != null) {
            expandable = expandableCreateStateAwareExpandable;
        }
        function3.invoke(expandable, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
