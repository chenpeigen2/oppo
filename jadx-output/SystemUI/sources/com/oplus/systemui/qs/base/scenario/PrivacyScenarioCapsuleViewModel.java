package com.oplus.systemui.qs.base.scenario;

import android.view.View;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface PrivacyScenarioCapsuleViewModel {
    StateFlow getCapsuleState();

    StateFlow getPrivacyAppName();

    StateFlow getPrivacyPermGroup();

    StateFlow getScenarioCapsuleDrawable();

    Flow getScenarioIconRes();

    Flow getScenarioLightAction();

    StateFlow getScenarioName();

    StateFlow getScenarioPermGroup();

    StateFlow getShowCapsule();

    StateFlow getShowSecurity();

    StateFlow getShowSpacer();

    Flow getTextColorRes();

    StateFlow isTextMarqueeEnable();

    boolean onCapsuleClick(View view);

    void setListening(boolean z);
}
