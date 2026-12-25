package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.view.View;
import com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation;
import com.oplus.systemui.qs.scenario.domain.model.ScenarioAssistantNavigationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioDialogViewBinder$bind$1$1 implements View.OnClickListener {
    public /* synthetic */ ScenarioAssistantNavigation $navigation;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (((ScenarioAssistantNavigationImpl) this.$navigation).navigateBack()) {
            return;
        }
        ((ScenarioAssistantNavigationImpl) this.$navigation).dismissDialog();
    }
}
