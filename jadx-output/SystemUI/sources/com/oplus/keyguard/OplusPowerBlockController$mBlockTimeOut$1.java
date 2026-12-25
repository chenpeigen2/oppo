package com.oplus.keyguard;

import android.view.View;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPowerBlockController$mBlockTimeOut$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPowerBlockController this$0;

    public /* synthetic */ OplusPowerBlockController$mBlockTimeOut$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotificationShadeWindowView notificationShadeWindowView;
        switch (this.$r8$classId) {
            case 0:
                this.this$0.mScreenTurnedOff = false;
                this.this$0.screenFinishedSleep = false;
                this.this$0.mFpAuthInScreenOff = false;
                this.this$0.mShowWallpaperBeforeScreenOn = false;
                this.this$0.fpUnlockingInScreenOff = false;
                this.this$0.updatePowerBlock(OplusPowerBlockController.REASON_BLOCK_TIMEOUT);
                break;
            default:
                CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class);
                View viewFindViewById = (centralSurfacesImpl == null || (notificationShadeWindowView = centralSurfacesImpl.getNotificationShadeWindowView()) == null) ? null : notificationShadeWindowView.findViewById(R.id.workshop_aod_anim_mock);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(this.this$0.getTemporaryCovering() ? 0 : 8);
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setAlpha(this.this$0.getTemporaryCovering() ? 1.0f : 0.0f);
                }
                NotificationShadeWindowController notificationShadeWindowController = (NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class);
                if (notificationShadeWindowController != null) {
                    ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).reapplyCurrentState();
                    break;
                }
                break;
        }
    }
}
