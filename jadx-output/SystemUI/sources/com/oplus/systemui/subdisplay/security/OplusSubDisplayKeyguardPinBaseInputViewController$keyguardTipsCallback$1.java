package com.oplus.systemui.subdisplay.security;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.subdisplay.security.SubKeyboardTipController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardPinBaseInputViewController$keyguardTipsCallback$1 implements SubKeyboardTipController.KeyguardTipsCallback {
    public /* synthetic */ OplusSubDisplayKeyguardPinBaseInputViewController this$0;

    @Override // com.oplus.systemui.subdisplay.security.SubKeyboardTipController.KeyguardTipsCallback
    public final void updateKeyguardTips(String str) {
        SubKeyboardTipController.Companion companion = SubKeyboardTipController.Companion;
        OplusSubDisplayKeyguardPinBaseInputViewController oplusSubDisplayKeyguardPinBaseInputViewController = this.this$0;
        String defaultTipTitle = companion.getInstance(oplusSubDisplayKeyguardPinBaseInputViewController.getContext()).getDefaultTipTitle();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(defaultTipTitle, "OplusSubDisplayKeyguardAbsKeyInputViewController-->", "SystemUi--Keyguard", KeyguardLogger$$ExternalSyntheticOutline0.m("updateKeyguardTips: tipTitle=", str, ", entry.isEmpty=", oplusSubDisplayKeyguardPinBaseInputViewController.inputEntry().length() == 0, ", getDefaultTipTitle="));
        }
        if (!(Intrinsics.areEqual(str, defaultTipTitle) && oplusSubDisplayKeyguardPinBaseInputViewController.inputEntry().length() == 0) && Intrinsics.areEqual(str, defaultTipTitle)) {
            oplusSubDisplayKeyguardPinBaseInputViewController.updateInputWidget(false);
            AutoConfigTextView tipTextView = ((OplusSubDisplayKeyguardPinBaseInputView) oplusSubDisplayKeyguardPinBaseInputViewController.mView).getTipTextView();
            if (tipTextView != null) {
                tipTextView.setVisibility(4);
                return;
            }
            return;
        }
        AutoConfigTextView tipTextView2 = ((OplusSubDisplayKeyguardPinBaseInputView) oplusSubDisplayKeyguardPinBaseInputViewController.mView).getTipTextView();
        if (tipTextView2 != null) {
            tipTextView2.setText(str);
        }
        oplusSubDisplayKeyguardPinBaseInputViewController.updateInputWidget(true);
        AutoConfigTextView tipTextView3 = ((OplusSubDisplayKeyguardPinBaseInputView) oplusSubDisplayKeyguardPinBaseInputViewController.mView).getTipTextView();
        if (tipTextView3 != null) {
            tipTextView3.setVisibility(0);
        }
    }
}
