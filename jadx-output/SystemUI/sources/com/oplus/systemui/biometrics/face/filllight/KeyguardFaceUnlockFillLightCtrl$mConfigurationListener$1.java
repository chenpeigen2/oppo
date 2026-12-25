package com.oplus.systemui.biometrics.face.filllight;

import android.content.res.Configuration;
import android.util.Log;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardFaceUnlockFillLightCtrl$mConfigurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ KeyguardFaceUnlockFillLightCtrl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onConfigurationChanged orientation:", configuration.orientation, keyguardFaceUnlockFillLightCtrl.mCurrentOrientation, ", mCurrentOrientation:", "KeyguardFaceUnlockFillLightCtrl-->"));
        }
        int i = keyguardFaceUnlockFillLightCtrl.mCurrentOrientation;
        int i2 = configuration.orientation;
        if (i != i2) {
            keyguardFaceUnlockFillLightCtrl.mCurrentOrientation = i2;
            if (SystemUIThreadUtil.getMainHandler().hasCallbacks(keyguardFaceUnlockFillLightCtrl.mResolutionChangedRunnable)) {
                return;
            }
            SystemUIThreadUtil.runOnUiThreadAtFront(keyguardFaceUnlockFillLightCtrl.mResolutionChangedRunnable);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onSmallestScreenWidthChanged() {
        KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->onSmallestScreenWidthChanged");
        }
        if (SystemUIThreadUtil.getMainHandler().hasCallbacks(keyguardFaceUnlockFillLightCtrl.mResolutionChangedRunnable)) {
            return;
        }
        SystemUIThreadUtil.runOnUiThreadAtFront(keyguardFaceUnlockFillLightCtrl.mResolutionChangedRunnable);
    }
}
