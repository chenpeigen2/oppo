package com.oplus.systemui.qs.scenario.domain.animation;

import android.util.Log;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioDialogAnimationManager$configChangeCallback$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ScenarioDialogAnimationManager this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onOrientationChanged(int i) {
        ScenarioDialogAnimationManager scenarioDialogAnimationManager = this.this$0;
        boolean zIsRunning = scenarioDialogAnimationManager.isRunning();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "ScenarioDialogAnimationManager-->".concat("onOrientationChanged: value = " + scenarioDialogAnimationManager.value + ", isRunning = " + zIsRunning));
        }
        if (zIsRunning) {
            scenarioDialogAnimationManager.onAnimatorEnd(scenarioDialogAnimationManager.value > 0.6f ? 1.0f : 0.0f);
        }
    }
}
