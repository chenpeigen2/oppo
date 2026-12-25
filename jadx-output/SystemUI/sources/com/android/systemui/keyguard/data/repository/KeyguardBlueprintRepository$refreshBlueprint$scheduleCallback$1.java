package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.util.Assert;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1 implements Runnable {
    public /* synthetic */ KeyguardBlueprintRepository this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.getAssert().getClass();
        Assert.isMainThread();
        IntraBlueprintTransition.Config targetTransitionConfig = this.this$0.getTargetTransitionConfig();
        if (targetTransitionConfig != null) {
            KeyguardBlueprintRepository keyguardBlueprintRepository = this.this$0;
            if (!keyguardBlueprintRepository.getRefreshTransition().tryEmit(targetTransitionConfig)) {
                Logger logger = keyguardBlueprintRepository.logger;
                KeyguardBlueprintRepository$$ExternalSyntheticLambda0 keyguardBlueprintRepository$$ExternalSyntheticLambda0 = new KeyguardBlueprintRepository$$ExternalSyntheticLambda0(2);
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, keyguardBlueprintRepository$$ExternalSyntheticLambda0, null);
                logMessageObtain.setStr1(String.valueOf(targetTransitionConfig));
                logger.getBuffer().commit(logMessageObtain);
            }
        }
        this.this$0.setTargetTransitionConfig(null);
    }
}
