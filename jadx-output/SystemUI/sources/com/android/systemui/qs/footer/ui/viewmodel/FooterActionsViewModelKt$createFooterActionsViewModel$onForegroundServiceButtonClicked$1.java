package com.android.systemui.qs.footer.ui.viewmodel;

import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FooterActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ FooterActionsInteractor $footerActionsInteractor;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        this.$footerActionsInteractor.showForegroundServicesDialog(this.$expandable);
        return false;
    }
}
