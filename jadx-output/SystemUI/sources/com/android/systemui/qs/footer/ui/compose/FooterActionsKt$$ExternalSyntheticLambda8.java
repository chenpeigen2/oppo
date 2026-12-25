package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.qs.footer.domain.model.FooterTextButtonModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsForegroundServicesButtonViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FooterTextButtonModel.FooterForegroundServicesButtonModel model;
        int i = this.$r8$classId;
        MutableState mutableState = this.f$0;
        switch (i) {
            case 0:
                FooterActionsForegroundServicesButtonViewModel footerActionsForegroundServicesButtonViewModel = (FooterActionsForegroundServicesButtonViewModel) mutableState.getValue();
                if (footerActionsForegroundServicesButtonViewModel == null || (model = footerActionsForegroundServicesButtonViewModel.getModel()) == null || model.getDisplayText()) {
                }
                break;
        }
        return (FooterActionsButtonViewModel) mutableState.getValue();
    }
}
