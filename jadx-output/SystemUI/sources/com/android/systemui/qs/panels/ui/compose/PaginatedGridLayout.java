package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.PaginatedGridViewModel;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PaginatedGridLayout implements GridLayout {
    private final PaginatableGridLayout delegateGridLayout;
    private final PaginatedGridViewModel.Factory viewModelFactory;

    public static Unit $r8$lambda$ixeMF87VWdByfzhvocBrdR8sAs0(List list, PaginatedGridLayout paginatedGridLayout, ContentScope contentScope, Function0 function0, int i, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1682422617, i2, -1, "com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout.TileGrid.<anonymous>.<anonymous> (PaginatedGridLayout.kt:139)");
        }
        paginatedGridLayout.delegateGridLayout.TileGrid(contentScope, (List) list.get(i), Modifier.Companion, function0, false, composer, 24960);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public PaginatedGridLayout(PaginatedGridViewModel.Factory factory, PaginatableGridLayout paginatableGridLayout) {
        this.viewModelFactory = factory;
        this.delegateGridLayout = paginatableGridLayout;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.GridLayout
    public void EditTileGrid(List<EditTileViewModel> list, Modifier modifier, Function2 function2, Function1 function1, Function1 function12, Function0 function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1967745697);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function12) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i2 |= (2097152 & i) == 0 ? composerStartRestartGroup.changed(this) : composerStartRestartGroup.changedInstance(this) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if (composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1967745697, i2, -1, "com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout.EditTileGrid (PaginatedGridLayout.kt:0)");
            }
            this.delegateGridLayout.EditTileGrid(list, modifier, function2, function1, function12, function0, composerStartRestartGroup, i2 & 524286);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PaginatedGridLayout$$ExternalSyntheticLambda0 paginatedGridLayout$$ExternalSyntheticLambda0 = new PaginatedGridLayout$$ExternalSyntheticLambda0();
            paginatedGridLayout$$ExternalSyntheticLambda0.f$0 = this;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$1 = list;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$2 = modifier;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$3 = function2;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$4 = function1;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$5 = function12;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$6 = function0;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$7 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(paginatedGridLayout$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0181  */
    @Override // com.android.systemui.qs.panels.ui.compose.GridLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void TileGrid(com.android.compose.animation.scene.ContentScope r32, java.util.List<com.android.systemui.qs.panels.ui.viewmodel.TileViewModel> r33, androidx.compose.ui.Modifier r34, kotlin.jvm.functions.Function0 r35, boolean r36, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout.TileGrid(com.android.compose.animation.scene.ContentScope, java.util.List, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.Composer, int):void");
    }
}
