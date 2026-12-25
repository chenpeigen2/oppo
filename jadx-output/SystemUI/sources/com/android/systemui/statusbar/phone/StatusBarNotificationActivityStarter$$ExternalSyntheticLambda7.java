package com.android.systemui.statusbar.phone;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.wmshell.BubblesManager;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ ExpandableNotificationRow f$2;
    public /* synthetic */ PendingIntent f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;

    @Override // java.lang.Runnable
    public final void run() {
        RemoteInputController remoteInputController;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = this.f$0;
        ShadeController shadeController = statusBarNotificationActivityStarter.mShadeController;
        NotificationEntry notificationEntry = this.f$1;
        ExpandableNotificationRow expandableNotificationRow = this.f$2;
        PendingIntent pendingIntent = this.f$3;
        boolean z = this.f$4;
        boolean z2 = this.f$5;
        OplusStatusBarNotificationActivityStarterEx oplusStatusBarNotificationActivityStarterEx = statusBarNotificationActivityStarter.mActivityStarterEx;
        Handler handler = statusBarNotificationActivityStarter.mMainThreadHandler;
        String key = notificationEntry.getKey();
        StatusBarNotificationActivityStarterLogger statusBarNotificationActivityStarterLogger = statusBarNotificationActivityStarter.mLogger;
        statusBarNotificationActivityStarterLogger.logHandleClickAfterPanelCollapsed(notificationEntry);
        try {
            ActivityManager.getService().resumeAppSwitches();
        } catch (RemoteException unused) {
        }
        if (z && (notificationEntry.getSbn().getNotification().flags & 16) == 16) {
            int identifier = pendingIntent.getCreatorUserHandle().getIdentifier();
            if (statusBarNotificationActivityStarter.mLockPatternUtils.isSeparateProfileChallengeEnabled(identifier) && statusBarNotificationActivityStarter.mKeyguardManager.isDeviceLocked(identifier) && statusBarNotificationActivityStarter.mStatusBarRemoteInputCallback.startWorkChallengeIfNecessary(identifier, pendingIntent.getIntentSender(), key)) {
                statusBarNotificationActivityStarter.removeHunAfterClick(expandableNotificationRow);
                OplusNotificationLogger.logNotificationClick("click not work: entry = " + key + " , reason = separate work challenge");
                shadeController.collapseOnMainThread();
                return;
            }
        }
        Intent intentPutExtra = null;
        CharSequence charSequence = !TextUtils.isEmpty(notificationEntry.remoteInputText) ? notificationEntry.remoteInputText : null;
        if (!TextUtils.isEmpty(charSequence) && ((remoteInputController = statusBarNotificationActivityStarter.mRemoteInputManager.mRemoteInputController) == null || !remoteInputController.mSpinning.containsKey(key))) {
            intentPutExtra = new Intent().putExtra("android.remoteInputDraft", charSequence.toString());
        }
        boolean zCanBubble = notificationEntry.mRanking.canBubble();
        if (zCanBubble) {
            statusBarNotificationActivityStarterLogger.logExpandingBubble(notificationEntry);
            OplusNotificationLogger.logNotificationClick("click work and won't jump to the app, but will expand the bubble , : entry = " + key + " , reason = expand bubble");
            statusBarNotificationActivityStarter.removeHunAfterClick(expandableNotificationRow);
            if (statusBarNotificationActivityStarter.mBubblesManagerOptional.isPresent()) {
                if (Looper.getMainLooper().isCurrentThread()) {
                    BubblesManager bubblesManager = (BubblesManager) statusBarNotificationActivityStarter.mBubblesManagerOptional.get();
                    bubblesManager.mBubbles.expandStackAndSelectBubble(bubblesManager.notifToBubbleEntry(notificationEntry));
                    shadeController.collapseShade();
                } else {
                    StatusBarNotificationActivityStarter$$ExternalSyntheticLambda1 statusBarNotificationActivityStarter$$ExternalSyntheticLambda1 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda1(1);
                    statusBarNotificationActivityStarter$$ExternalSyntheticLambda1.f$0 = statusBarNotificationActivityStarter;
                    statusBarNotificationActivityStarter$$ExternalSyntheticLambda1.f$1 = notificationEntry;
                    VarHandle.storeStoreFence();
                    handler.post(statusBarNotificationActivityStarter$$ExternalSyntheticLambda1);
                }
            }
        } else {
            statusBarNotificationActivityStarter.startNotificationIntent(pendingIntent, intentPutExtra, notificationEntry, expandableNotificationRow, z2, z, false);
        }
        oplusStatusBarNotificationActivityStarterEx.onNotiifcationClickEvent(notificationEntry.getSbn().getPackageName(), z, notificationEntry.getSbn().getOpPkg());
        if (z || zCanBubble) {
            ((AssistManager) statusBarNotificationActivityStarter.mAssistManagerLazy.get()).hideAssist();
        }
        NotificationVisibility notificationVisibilityObtain = statusBarNotificationActivityStarter.mVisibilityProvider.obtain(notificationEntry, true);
        if (!zCanBubble && (notificationEntry.getSbn().getNotification().flags & 16) == 16) {
            NotifCollection.FutureDismissal futureDismissalRegisterFutureDismissal = ((OnUserInteractionCallbackImpl) statusBarNotificationActivityStarter.mOnUserInteractionCallback).registerFutureDismissal(notificationEntry, 1);
            StatusBarNotificationActivityStarter$$ExternalSyntheticLambda5 statusBarNotificationActivityStarter$$ExternalSyntheticLambda5 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda5(1);
            statusBarNotificationActivityStarter$$ExternalSyntheticLambda5.f$0 = statusBarNotificationActivityStarter;
            statusBarNotificationActivityStarter$$ExternalSyntheticLambda5.f$1 = futureDismissalRegisterFutureDismissal;
            VarHandle.storeStoreFence();
            handler.post(statusBarNotificationActivityStarter$$ExternalSyntheticLambda5);
            oplusStatusBarNotificationActivityStarterEx.onRemoveNotification(1, expandableNotificationRow);
        }
        statusBarNotificationActivityStarter.mClickNotifier.onNotificationClick(key, notificationVisibilityObtain);
        statusBarNotificationActivityStarter.mIsCollapsingToShowActivityOverLockscreen = false;
    }
}
