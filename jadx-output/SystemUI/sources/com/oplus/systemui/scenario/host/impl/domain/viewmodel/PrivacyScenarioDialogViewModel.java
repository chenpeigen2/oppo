package com.oplus.systemui.scenario.host.impl.domain.viewmodel;

import com.oplus.systemui.scenario.host.api.data.model.ScenarioInfo;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface PrivacyScenarioDialogViewModel {
    boolean getHasPrivacy();

    SharedFlow getHeaderTips();

    int getPrivacySectionTitleRes();

    StateFlow getRealTimeScenarioInfo();

    ScenarioInfo getScenarioInfo();

    String getSecurityBody();

    String getSecurityTitle();

    boolean getShowSecurity();

    void showHeaderTips(String str);
}
