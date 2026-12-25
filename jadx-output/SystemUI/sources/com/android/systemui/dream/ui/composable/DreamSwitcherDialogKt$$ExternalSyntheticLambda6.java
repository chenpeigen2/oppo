package com.android.systemui.dream.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.dreams.ui.viewmodel.DreamDialogController;
import com.android.systemui.dreams.ui.viewmodel.DreamSwitcherDialogViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSwitcherDialogKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ DreamSwitcherDialogKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                DreamSwitcherDialogViewModel.Factory factory = (DreamSwitcherDialogViewModel.Factory) this.f$0;
                DreamDialogController dreamDialogController = (DreamDialogController) this.f$1;
                int i = this.f$2;
                ((Integer) obj2).intValue();
                DreamSwitcherDialogKt.DreamSwitcherDialog(factory, dreamDialogController, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                DreamSwitcherDialogKt.DreamActionRow(this.f$2, (String) this.f$0, (Function0) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
