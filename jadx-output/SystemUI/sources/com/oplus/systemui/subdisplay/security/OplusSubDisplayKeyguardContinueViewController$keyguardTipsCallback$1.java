package com.oplus.systemui.subdisplay.security;

import android.text.TextUtils;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.systemui.subdisplay.security.SubContinueTipController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1 implements SubContinueTipController.KeyguardTipsCallback {
    public /* synthetic */ OplusSubDisplayKeyguardContinueViewController this$0;

    public final void updateExpandLottieViewVisible(boolean z) {
        OplusSubDisplayKeyguardContinueViewController oplusSubDisplayKeyguardContinueViewController = this.this$0;
        View view = oplusSubDisplayKeyguardContinueViewController.mView;
        if (z) {
            LottieAnimationView lottieAnimationView = ((OplusSubDisplayKeyguardContinueView) view).getLottieAnimationView();
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(4);
            }
            COUITextView expandView = ((OplusSubDisplayKeyguardContinueView) oplusSubDisplayKeyguardContinueViewController.mView).getExpandView();
            if (expandView != null) {
                expandView.setVisibility(4);
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView2 = ((OplusSubDisplayKeyguardContinueView) view).getLottieAnimationView();
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        COUITextView expandView2 = ((OplusSubDisplayKeyguardContinueView) oplusSubDisplayKeyguardContinueViewController.mView).getExpandView();
        if (expandView2 != null) {
            expandView2.setVisibility(0);
        }
    }

    @Override // com.oplus.systemui.subdisplay.security.SubContinueTipController.KeyguardTipsCallback
    public final void updateKeyguardTips(String str, String str2) {
        COUITextView tvInfo;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("mTipsTitle ", str, "OplusSubDisplayKeyguardInputViewController-->", "SystemUi--Keyguard");
        }
        OplusSubDisplayKeyguardContinueViewController oplusSubDisplayKeyguardContinueViewController = this.this$0;
        if (!TextUtils.isEmpty(str) && (tvInfo = ((OplusSubDisplayKeyguardContinueView) oplusSubDisplayKeyguardContinueViewController.mView).getTvInfo()) != null) {
            tvInfo.setText(str);
        }
        COUITextView tvDescription = ((OplusSubDisplayKeyguardContinueView) oplusSubDisplayKeyguardContinueViewController.mView).getTvDescription();
        if (tvDescription != null) {
            tvDescription.setVisibility(TextUtils.isEmpty(str2) ? 8 : 0);
        }
        COUITextView tvDescription2 = ((OplusSubDisplayKeyguardContinueView) oplusSubDisplayKeyguardContinueViewController.mView).getTvDescription();
        if (tvDescription2 != null) {
            tvDescription2.setText(str2);
        }
    }
}
