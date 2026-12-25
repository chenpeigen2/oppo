package com.android.systemui.qs.external.ui.viewmodel;

import com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileRequestDialogViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TileRequestDialogViewModel f$0;

    public /* synthetic */ TileRequestDialogViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TileRequestDialogViewModel tileRequestDialogViewModel = this.f$0;
        switch (i) {
            case 0:
                return TileUiStateKt.toUiState(tileRequestDialogViewModel.getState(), tileRequestDialogViewModel.dialogContext.getResources());
            default:
                return TileUiStateKt.toIconProvider(tileRequestDialogViewModel.getState());
        }
    }
}
