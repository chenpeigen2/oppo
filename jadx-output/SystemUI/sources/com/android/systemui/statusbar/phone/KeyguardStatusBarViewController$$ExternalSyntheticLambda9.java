package com.android.systemui.statusbar.phone;

import com.android.systemui.R;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    public /* synthetic */ KeyguardStatusBarViewController$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        switch (i) {
            case 0:
                TintedIconManager tintedIconManager = keyguardStatusBarViewController.mTintedIconManager;
                if (tintedIconManager != null) {
                    tintedIconManager.setBlockList(keyguardStatusBarViewController.getBlockedIcons());
                    break;
                }
                break;
            default:
                boolean zIsUserSwitcherEnabled = keyguardStatusBarViewController.mUserManager.isUserSwitcherEnabled(keyguardStatusBarViewController.getResources().getBoolean(R.bool.qs_show_user_switcher_for_single_user));
                Executor executor = keyguardStatusBarViewController.mMainExecutor;
                KeyguardStatusBarViewController$$ExternalSyntheticLambda13 keyguardStatusBarViewController$$ExternalSyntheticLambda13 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda13();
                keyguardStatusBarViewController$$ExternalSyntheticLambda13.f$0 = keyguardStatusBarViewController;
                keyguardStatusBarViewController$$ExternalSyntheticLambda13.f$1 = zIsUserSwitcherEnabled;
                VarHandle.storeStoreFence();
                executor.execute(keyguardStatusBarViewController$$ExternalSyntheticLambda13);
                break;
        }
    }
}
