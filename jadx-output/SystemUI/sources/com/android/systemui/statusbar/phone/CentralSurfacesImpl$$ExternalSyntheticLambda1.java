package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.Notification;
import android.app.PendingIntent;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.util.EventLog;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.startingsurface.StartingSurface;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CentralSurfacesImpl f$0;

    public /* synthetic */ CentralSurfacesImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws PendingIntent.CanceledException {
        int i = this.$r8$classId;
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        switch (i) {
            case 0:
                centralSurfacesImpl.setBrightnessMirrorShowing(((Boolean) obj).booleanValue());
                break;
            case 1:
                UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
                CentralSurfacesImpl$$ExternalSyntheticLambda0 centralSurfacesImpl$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$$ExternalSyntheticLambda0();
                centralSurfacesImpl$$ExternalSyntheticLambda0.f$0 = centralSurfacesImpl;
                VarHandle.storeStoreFence();
                ((Bubbles) obj).setExpandListener(centralSurfacesImpl$$ExternalSyntheticLambda0);
                break;
            case 2:
                UiEventLogger uiEventLogger2 = CentralSurfacesImpl.sUiEventLogger;
                CentralSurfacesImpl$$ExternalSyntheticLambda0 centralSurfacesImpl$$ExternalSyntheticLambda02 = new CentralSurfacesImpl$$ExternalSyntheticLambda0();
                centralSurfacesImpl$$ExternalSyntheticLambda02.f$0 = centralSurfacesImpl;
                VarHandle.storeStoreFence();
                ((StartingSurface) obj).setSysuiProxy(centralSurfacesImpl$$ExternalSyntheticLambda02);
                break;
            case 3:
                NotificationEntry notificationEntry = (NotificationEntry) obj;
                UiEventLogger uiEventLogger3 = CentralSurfacesImpl.sUiEventLogger;
                StatusBarNotification sbn = notificationEntry.getSbn();
                Notification notification = sbn.getNotification();
                if (notification.fullScreenIntent != null) {
                    try {
                        EventLog.writeEvent(36003, sbn.getKey());
                        centralSurfacesImpl.mPowerInteractor.wakeUpForFullScreenIntent(sbn.getPackageName());
                        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                        notification.fullScreenIntent.send(activityOptionsMakeBasic.toBundle());
                        notificationEntry.interruption = true;
                        notificationEntry.lastFullScreenIntentLaunchTime = SystemClock.elapsedRealtime();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        return;
                    }
                }
                break;
            case 4:
                UiEventLogger uiEventLogger4 = CentralSurfacesImpl.sUiEventLogger;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                centralSurfacesImpl.mBrightnessMirrorVisible = zBooleanValue;
                centralSurfacesImpl.mShadeController.setBrightnessMirrorVisible(zBooleanValue);
                ((OplusSeparateNotificationAndQSEx) centralSurfacesImpl.mSeparateNotificationAndQS.get()).setBrightnessMirrorVisible(centralSurfacesImpl.mBrightnessMirrorVisible);
                centralSurfacesImpl.updateScrimController();
                break;
            case 5:
                centralSurfacesImpl.mNotificationShadeWindowController.setScrimsVisibility(((Integer) obj).intValue());
                break;
            case 6:
                UiEventLogger uiEventLogger5 = CentralSurfacesImpl.sUiEventLogger;
                CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda5 = new CentralSurfacesImpl$$ExternalSyntheticLambda5(8);
                centralSurfacesImpl$$ExternalSyntheticLambda5.f$0 = centralSurfacesImpl;
                VarHandle.storeStoreFence();
                if (!((Boolean) obj).booleanValue()) {
                    centralSurfacesImpl$$ExternalSyntheticLambda5.run();
                    break;
                } else {
                    centralSurfacesImpl.mLightRevealScrim.post(centralSurfacesImpl$$ExternalSyntheticLambda5);
                    break;
                }
            default:
                Boolean bool = (Boolean) obj;
                UiEventLogger uiEventLogger6 = CentralSurfacesImpl.sUiEventLogger;
                if (bool.booleanValue() != centralSurfacesImpl.mIsIdleOnCommunal) {
                    centralSurfacesImpl.mIsIdleOnCommunal = bool.booleanValue();
                    centralSurfacesImpl.updateScrimController();
                    break;
                }
                break;
        }
    }
}
