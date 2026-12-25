package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch;

import android.content.pm.LauncherApps;
import android.view.WindowManager;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.ActivityStartedHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.IQuickLaunchListener;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchContainer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QuickLaunchManager$eventListener$1 implements IQuickLaunchListener {
    public /* synthetic */ QuickLaunchManager this$0;

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.IQuickLaunchListener
    public final void touchUp(int i, QuickLaunchItem quickLaunchItem, boolean z) {
        LauncherApps launcherApps;
        QuickLaunchManager quickLaunchManager = this.this$0;
        quickLaunchManager.alreadySentFastGlidedDelay = false;
        quickLaunchManager.removeAllMessages();
        if (i != -1) {
            quickLaunchManager.updateWindowScreenOrientation();
            QuickLaunchContainer quickLaunchContainer = quickLaunchManager.quickLaunchView;
            quickLaunchContainer.getClass();
            if (quickLaunchContainer.isAttachedToWindow()) {
                WindowManager windowManager = quickLaunchManager.getWindowManager();
                QuickLaunchContainer quickLaunchContainer2 = quickLaunchManager.quickLaunchView;
                quickLaunchContainer2.getClass();
                windowManager.updateViewLayout(quickLaunchContainer2, quickLaunchManager.getLp());
            }
            if (i == 101 || z) {
                ActivityStartedHelper.INSTANCE.startFpQLEditActivity(quickLaunchManager.getContext(), i, FingerSwitchHelper.Companion.getInstance(quickLaunchManager.getContext()).isQuickLaunchEnable);
            } else if (quickLaunchItem != null && !quickLaunchItem.isItemEmpty && (launcherApps = quickLaunchManager.getLauncherApps()) != null) {
                ActivityStartedHelper.INSTANCE.startActivity(quickLaunchManager.getContext(), launcherApps, i, quickLaunchItem);
            }
        }
        quickLaunchManager.uiHandler.sendEmptyMessageDelayed(100, 250L);
    }
}
