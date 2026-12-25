package com.android.systemui.statusbar.phone;

import android.graphics.drawable.Drawable;
import com.android.systemui.statusbar.policy.UserInfoController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda2 implements UserInfoController.OnUserInfoChangedListener {
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // com.android.systemui.statusbar.policy.UserInfoController.OnUserInfoChangedListener
    public final void onUserInfoChanged(String str, Drawable drawable, String str2) {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        int i = KeyguardStatusBarViewController.$r8$clinit;
        ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).mMultiUserAvatar.setImageDrawable(drawable);
    }
}
