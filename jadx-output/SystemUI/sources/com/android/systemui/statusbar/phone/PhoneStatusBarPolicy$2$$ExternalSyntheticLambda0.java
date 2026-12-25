package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.PhoneStatusBarPolicy;
import com.android.systemui.statusbar.policy.UserInfoControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PhoneStatusBarPolicy.AnonymousClass2 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PhoneStatusBarPolicy.AnonymousClass2 anonymousClass2 = this.f$0;
        switch (i) {
            case 0:
                ((UserInfoControllerImpl) PhoneStatusBarPolicy.this.mUserInfoController).reloadUserInfo();
                break;
            default:
                PhoneStatusBarPolicy phoneStatusBarPolicy = PhoneStatusBarPolicy.this;
                boolean z = PhoneStatusBarPolicy.DEBUG;
                phoneStatusBarPolicy.updateAlarm();
                PhoneStatusBarPolicy.this.updateProfileIcon();
                PhoneStatusBarPolicy.this.onUserSetupChanged();
                break;
        }
    }
}
