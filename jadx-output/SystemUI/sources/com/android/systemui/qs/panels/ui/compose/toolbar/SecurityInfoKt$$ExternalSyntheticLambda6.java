package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsSecurityButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecurityInfoKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ FooterActionsSecurityButtonViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        FooterActionsSecurityButtonViewModel footerActionsSecurityButtonViewModel = this.f$1;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        if (z) {
            SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, footerActionsSecurityButtonViewModel.getModel().getText());
        }
        return Unit.INSTANCE;
    }
}
