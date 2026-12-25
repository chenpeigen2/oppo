package com.oplus.systemui.subdisplay.keyguard;

import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.subdisplay.security.AutoConfigCOUIButton;
import com.oplus.systemui.subdisplay.security.OplusSubDisplayBouncerController;
import com.oplus.systemui.subdisplay.security.SubKeyguardForbidTipController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayKeyguardTipView$keyguardTipsCallback$1 implements SubKeyguardForbidTipController.KeyguardTipsCallback {
    public /* synthetic */ SubDisplayKeyguardTipView this$0;

    @Override // com.oplus.systemui.subdisplay.security.SubKeyguardForbidTipController.KeyguardTipsCallback
    public final void updateKeyguardTips(String str, String str2) {
        SubDisplayKeyguardTipView subDisplayKeyguardTipView = this.this$0;
        AutoConfigCOUIButton autoConfigCOUIButton = subDisplayKeyguardTipView.inputPasswordButton;
        if (autoConfigCOUIButton != null) {
            OplusSubDisplayBouncerController oplusSubDisplayBouncerController = subDisplayKeyguardTipView.subDisplayBouncerController;
            autoConfigCOUIButton.setEnabled((oplusSubDisplayBouncerController != null ? oplusSubDisplayBouncerController.getCurrentSecurityMode() : null) != KeyguardSecurityModel.SecurityMode.LOCK_DEAD);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("mTipsTitle ", str, "SubDisplayKeyguardTipView-->", "SystemUi--Keyguard");
        }
        SubDisplayKeyguardTipView.access$updateTips(subDisplayKeyguardTipView, str, str2);
    }
}
