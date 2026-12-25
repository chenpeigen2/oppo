package com.oplus.systemui.shade;

import com.android.systemui.topui.TopUiController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusNotificationShadeWindowControllerExImpl this$0;

    public /* synthetic */ OplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((TopUiController) this.this$0.topUiController.get()).setRequestTopUi(this.this$0.upgradeUxFlag, OplusNotificationShadeWindowControllerExImpl.SHADE_TOP_UI_TAG);
                break;
            default:
                this.this$0.delayCancelUxForUnlockScene = false;
                break;
        }
    }
}
