package com.oplus.systemui.shade;

import android.content.res.Resources;
import android.os.Trace;
import android.view.ViewGroup;
import com.android.systemui.shade.NotificationPanelViewController;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationPanelViewControllerExImp$onTrackingStarted$2$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_run;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shade.NotificationPanelViewControllerExImp$onTrackingStarted$2$1$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.lang.Runnable
        public final void run() {
            Trace.traceBegin(8L, "onTrackingStarted composeKeyguard");
            KeyguardRapidUnlockUtils.Companion.getInstance().composeKeyguard(true, "onTrackingStarted");
            Trace.traceEnd(8L);
        }
    }

    public /* synthetic */ NotificationPanelViewControllerExImp$onTrackingStarted$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        ViewGroup view;
        switch (this.$r8$classId) {
            case 0:
                ((ViewGroup) this.$this_run).postOnAnimation(AnonymousClass1.INSTANCE);
                break;
            case 1:
                ((NotificationPanelViewControllerExImp) this.$this_run).updateLockscreenNotificationBottomPadding();
                NotificationPanelViewControllerExImp notificationPanelViewControllerExImp = (NotificationPanelViewControllerExImp) this.$this_run;
                notificationPanelViewControllerExImp.onNotificationExpectedHeightChanged(((KeyguardStyleClockControllerImpl) notificationPanelViewControllerExImp.keyguardStyleClockController.get()).getLatestNotificationHeight());
                ((NotificationPanelViewControllerExImp) this.$this_run).notificationStackScrollLayoutController.getView().mAnimateNextTopPaddingChange = true;
                break;
            case 2:
                ((NotificationPanelViewControllerExImp) this.$this_run).updateLockscreenNotificationBottomPadding();
                break;
            case 3:
                NotificationPanelViewController base = ((NotificationPanelViewControllerExImp) this.$this_run).getBase();
                if (base != null) {
                    base.updateExpandedHeightToMaxHeight();
                    break;
                }
                break;
            default:
                NotificationPanelViewController base2 = ((NotificationPanelViewControllerExImp) this.$this_run).getBase();
                if (base2 != null && (view = base2.getView()) != null) {
                    view.requestLayout();
                    break;
                }
                break;
        }
    }
}
