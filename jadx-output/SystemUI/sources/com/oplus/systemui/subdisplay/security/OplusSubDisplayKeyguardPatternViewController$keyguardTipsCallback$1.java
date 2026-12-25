package com.oplus.systemui.subdisplay.security;

import android.text.TextUtils;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.subdisplay.security.SubKeyboardTipController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardPatternViewController$keyguardTipsCallback$1 implements SubKeyboardTipController.KeyguardTipsCallback {
    public /* synthetic */ OplusSubDisplayKeyguardPatternViewController this$0;

    @Override // com.oplus.systemui.subdisplay.security.SubKeyboardTipController.KeyguardTipsCallback
    public final void updateKeyguardTips(String str) {
        OplusSubDisplayKeyguardPatternViewController oplusSubDisplayKeyguardPatternViewController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("SubDisplayKeyguardPatternView->updateKeyguardTips: tipTitle=", str, "OplusSubDisplayKeyguardInputViewController-->", "SystemUi--Keyguard");
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AutoConfigTextView tipTextView = ((OplusSubDisplayKeyguardPatternView) oplusSubDisplayKeyguardPatternViewController.mView).getTipTextView();
        if (tipTextView != null) {
            tipTextView.setText(str);
        }
        AutoConfigTextView tipTextView2 = ((OplusSubDisplayKeyguardPatternView) oplusSubDisplayKeyguardPatternViewController.mView).getTipTextView();
        if (tipTextView2 != null) {
            tipTextView2.setVisibility(0);
        }
    }
}
