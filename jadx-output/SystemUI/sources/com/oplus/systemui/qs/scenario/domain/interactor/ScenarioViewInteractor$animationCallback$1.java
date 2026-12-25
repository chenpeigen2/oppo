package com.oplus.systemui.qs.scenario.domain.interactor;

import com.oplus.systemui.qs.scenario.domain.animation.ScenarioDialogAnimationManager;
import com.oplusos.systemui.common.scenario.QSScenarioAnimListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScenarioViewInteractor$animationCallback$1 implements QSScenarioAnimListener {
    public /* synthetic */ ScenarioViewInteractor this$0;

    @Override // com.oplusos.systemui.common.scenario.QSScenarioAnimListener
    public final void onAnimatorEnd(float f) {
        ScenarioDialogAnimationManager scenarioDialogAnimationManager;
        ScenarioViewInteractor scenarioViewInteractor = this.this$0;
        if (f == 0.0f && (scenarioDialogAnimationManager = scenarioViewInteractor.dialogAnimationManager) != null && scenarioDialogAnimationManager.isLaunching) {
            scenarioViewInteractor.viewDialogInteractor.dismissDialog("instant");
        }
    }

    @Override // com.oplusos.systemui.common.scenario.QSScenarioAnimListener
    public final void onAnimatorStart(float f) {
        this.this$0.showDialog(false, null);
    }
}
