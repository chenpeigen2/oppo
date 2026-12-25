package com.oplus.systemui.statusbar.phone.workfile;

import com.android.systemui.statusbar.phone.worklife.OPWLBHelper;
import com.oplus.systemui.statusbar.phone.OplusPhoneStatusBarPolicyExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 implements Runnable {
    public /* synthetic */ int $wlbEnabled;
    public /* synthetic */ OPWLBHelperImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$wlbEnabled == 1 && OPWLBHelperImpl.access$isAdminUser(this.this$0)) {
            OPWLBHelper.IStatusBarIconChange iStatusBarIconChange = this.this$0.mStatusBarIconChangeListener;
            if (iStatusBarIconChange != null) {
                ((OplusPhoneStatusBarPolicyExImpl) iStatusBarIconChange).onShowWLBStatusBarIcon();
                return;
            }
            return;
        }
        OPWLBHelper.IStatusBarIconChange iStatusBarIconChange2 = this.this$0.mStatusBarIconChangeListener;
        if (iStatusBarIconChange2 != null) {
            ((OplusPhoneStatusBarPolicyExImpl) iStatusBarIconChange2).onHideWLBStatusBarIcon();
        }
    }
}
