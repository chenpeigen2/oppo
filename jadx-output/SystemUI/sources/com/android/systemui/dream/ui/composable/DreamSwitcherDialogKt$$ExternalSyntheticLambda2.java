package com.android.systemui.dream.ui.composable;

import com.android.systemui.dreams.ui.model.DreamItemUiModel;
import com.android.systemui.dreams.ui.viewmodel.DreamDialogController;
import com.android.systemui.dreams.ui.viewmodel.DreamSwitcherDialogViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSwitcherDialogKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((Function1) this.f$0).invoke((DreamItemUiModel) this.f$1);
                return Unit.INSTANCE;
            case 1:
                ((Function1) this.f$0).invoke((DreamItemUiModel) this.f$1);
                return Unit.INSTANCE;
            default:
                return ((DreamSwitcherDialogViewModel.Factory) this.f$0).create((DreamDialogController) this.f$1);
        }
    }
}
