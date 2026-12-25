package com.oplus.systemui.common.manager;

import android.content.res.Configuration;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusKeyguardOrientationManager$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OplusKeyguardOrientationManager this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        OplusKeyguardOrientationManager oplusKeyguardOrientationManager = this.this$0;
        int currentRotation = oplusKeyguardOrientationManager.getCurrentRotation();
        boolean zAccess$isOnKeyguard = OplusKeyguardOrientationManager.access$isOnKeyguard(oplusKeyguardOrientationManager);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusKeyguardOrientationManager-->", "SystemUi--Common", FloatList$$ExternalSyntheticOutline0.m("onConfigChanged rotation ", oplusKeyguardOrientationManager.currentRotation, currentRotation, " -> ", ", onKeyguard:"), zAccess$isOnKeyguard);
        }
        if (currentRotation != oplusKeyguardOrientationManager.currentRotation) {
            oplusKeyguardOrientationManager.currentRotation = currentRotation;
            if (zAccess$isOnKeyguard) {
                OplusKeyguardOrientationManager.access$executeFadeAnimation(oplusKeyguardOrientationManager, currentRotation);
            }
        }
    }
}
