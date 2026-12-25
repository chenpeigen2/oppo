package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.util.kotlin.WithPrev;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarHeadsUpChangeListener$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ StatusBarHeadsUpChangeListener f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        StatusBarHeadsUpChangeListener statusBarHeadsUpChangeListener = this.f$0;
        WithPrev withPrev = (WithPrev) obj;
        StatusBarWindowControllerStore statusBarWindowControllerStore = statusBarHeadsUpChangeListener.mStatusBarWindowControllerStore;
        int iIntValue = ((Integer) withPrev.getPreviousValue()).intValue();
        int iIntValue2 = ((Integer) withPrev.getNewValue()).intValue();
        if (iIntValue != iIntValue2 && statusBarHeadsUpChangeListener.mHeadsUpManager.hasPinnedHeadsUp()) {
            StatusBarWindowController statusBarWindowController = (StatusBarWindowController) statusBarWindowControllerStore.forDisplay(iIntValue);
            if (statusBarWindowController != null) {
                ((StatusBarWindowControllerImpl) statusBarWindowController).setForceStatusBarVisible(false, "HeadsUpChangeListener#onDisplayChanged");
            }
            StatusBarWindowController statusBarWindowController2 = (StatusBarWindowController) statusBarWindowControllerStore.forDisplay(iIntValue2);
            if (statusBarWindowController2 != null) {
                ((StatusBarWindowControllerImpl) statusBarWindowController2).setForceStatusBarVisible(true, "HeadsUpChangeListener#onDisplayChanged");
            }
        }
    }
}
