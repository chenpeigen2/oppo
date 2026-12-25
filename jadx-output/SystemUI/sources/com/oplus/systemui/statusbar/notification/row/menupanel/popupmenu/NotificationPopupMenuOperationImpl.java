package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.widget.Toast;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import com.android.systemui.util.HeadsUpToZoomUtils;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl;
import com.oplus.systemui.notification.row.menupanel.snoozepanel.SettingsPanelHelper;
import com.oplus.systemui.notification.utlils.NotificationZoomStartUtil;
import com.oplus.systemui.notification.utlils.OplusNotificationUtil;
import com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl$requestSystemUiSwipeBoost$1;
import com.oplus.systemui.statusbar.notification.helper.SmallAppHelper;
import com.oplus.systemui.statusbar.notification.row.OplusNotificationGutsManagerExt;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogController;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl;
import com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.notification.commercialize.CommercialBlackListManager;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationPopupMenuOperationImpl extends NotificationPopupMenuOperation {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationPopupMenuOperation";
    private final Lazy barService$delegate;
    private final Context context;
    public boolean isCloseChannel;
    private final MetricsLogger metricsLogger;
    private final NotifCollection notifCollection;
    private final dagger.Lazy notificationActivityStarterLazy;
    private final NotificationTopDialogController notificationTopDialogController;
    private final Lazy notificationTopListManage$delegate;
    private final OsenseHelper osenseHelper;
    private final SettingsPanelHelper settingsPanelHelper;
    private final ShadeController shadeController;
    private Toast toast;
    private final UserTracker userTracker;
    private final NotificationVisibilityProvider visibilityProvider;
    private final VisualStabilityCoordinator visualStabilityCoordinator;
    private final VisualStabilityProvider visualStabilityProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public NotificationPopupMenuOperationImpl(Context context, MetricsLogger metricsLogger, NotifCollection notifCollection, NotificationVisibilityProvider notificationVisibilityProvider, VisualStabilityProvider visualStabilityProvider, OsenseHelper osenseHelper, VisualStabilityCoordinator visualStabilityCoordinator, NotificationTopDialogController notificationTopDialogController, ShadeController shadeController, dagger.Lazy lazy, SettingsPanelHelper settingsPanelHelper, UserTracker userTracker) {
        this.context = context;
        this.metricsLogger = metricsLogger;
        this.notifCollection = notifCollection;
        this.visibilityProvider = notificationVisibilityProvider;
        this.visualStabilityProvider = visualStabilityProvider;
        this.osenseHelper = osenseHelper;
        this.visualStabilityCoordinator = visualStabilityCoordinator;
        this.notificationTopDialogController = notificationTopDialogController;
        this.shadeController = shadeController;
        this.notificationActivityStarterLazy = lazy;
        this.settingsPanelHelper = settingsPanelHelper;
        this.userTracker = userTracker;
        NotificationPopupMenuOperationImpl$$ExternalSyntheticLambda0 notificationPopupMenuOperationImpl$$ExternalSyntheticLambda0 = new NotificationPopupMenuOperationImpl$$ExternalSyntheticLambda0();
        notificationPopupMenuOperationImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationTopListManage$delegate = LazyKt__LazyJVMKt.lazy(notificationPopupMenuOperationImpl$$ExternalSyntheticLambda0);
        this.barService$delegate = LazyKt__LazyJVMKt.lazy(new NotificationPopupMenuOperationImpl$$ExternalSyntheticLambda1());
    }

    private final IStatusBarService getBarService() {
        return (IStatusBarService) this.barService$delegate.getValue();
    }

    private final NotificationTopListManage getNotificationTopListManage() {
        return (NotificationTopListManage) this.notificationTopListManage$delegate.getValue();
    }

    public final void dismissLikeSwipe(ExpandableNotificationRow expandableNotificationRow) {
        try {
            this.notifCollection.dismissNotification(expandableNotificationRow.getEntry(), new DismissedByUserStats(3, this.visibilityProvider.obtain(expandableNotificationRow.getEntry(), true)));
        } catch (RemoteException e) {
            Log.e(TAG, Log.getStackTraceString(e));
        } catch (IllegalStateException e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
        } catch (Exception e3) {
            Log.e(TAG, Log.getStackTraceString(e3));
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation
    public void doOperation(NotificationPopupMenuOperation.Operation operation, ExpandableNotificationRow expandableNotificationRow) throws Resources.NotFoundException, PendingIntent.CanceledException {
        NotificationPopupMenuOperation.Operation operation2;
        String id;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusNotificationEntryEx ex = expandableNotificationRow.getEntry().getEx();
            String encryptionKey = ex != null ? ex.getEncryptionKey() : null;
            StringBuilder sb = new StringBuilder("doOperation: menuOperation=");
            operation2 = operation;
            sb.append(operation2);
            sb.append(", ");
            sb.append(encryptionKey);
            Log.d("SystemUi--Notification", "NotificationPopupMenuOperation-->".concat(sb.toString()));
        } else {
            operation2 = operation;
        }
        switch (operation2.ordinal()) {
            case 0:
                setNotificationTop(expandableNotificationRow, true);
                break;
            case 1:
                setNotificationTop(expandableNotificationRow, false);
                break;
            case 2:
                setNotificationSilent(expandableNotificationRow, true);
                break;
            case 3:
                NotificationEntry entry = expandableNotificationRow.getEntry();
                StatusBarNotification sbn = entry.getSbn();
                if (sbn != null) {
                    NotificationChannel channel = entry.getChannel();
                    if (channel == null || (id = channel.getId()) == null) {
                        Notification notification = sbn.getNotification();
                        String channelId = notification != null ? notification.getChannelId() : null;
                        if (channelId != null) {
                            id = channelId;
                        }
                    }
                    ((NotificationCenterHelper) DependencyEx.sDependency.getDependency(NotificationCenterHelper.class)).setChannelUnimportant(sbn.getPackageName(), sbn.getUid(), id, -1);
                    break;
                }
                break;
            case 4:
                this.shadeController.animateCollapseShade(0);
                Notification notification2 = expandableNotificationRow.getEntry().getSbn().getNotification();
                PendingIntent pendingIntent = notification2.contentIntent;
                if (pendingIntent == null) {
                    pendingIntent = notification2.fullScreenIntent;
                }
                if (pendingIntent == null || !pendingIntent.isActivity()) {
                    pendingIntent = null;
                }
                if (pendingIntent != null) {
                    OsenseHelperImpl osenseHelperImpl = (OsenseHelperImpl) this.osenseHelper;
                    osenseHelperImpl.getClass();
                    OsenseHelperImpl$requestSystemUiSwipeBoost$1 osenseHelperImpl$requestSystemUiSwipeBoost$1 = new OsenseHelperImpl$requestSystemUiSwipeBoost$1();
                    osenseHelperImpl$requestSystemUiSwipeBoost$1.$enable = true;
                    osenseHelperImpl$requestSystemUiSwipeBoost$1.$timeout = 800;
                    osenseHelperImpl$requestSystemUiSwipeBoost$1.this$0 = osenseHelperImpl;
                    VarHandle.storeStoreFence();
                    SystemUIThreadUtil.runOnWorkThread(osenseHelperImpl$requestSystemUiSwipeBoost$1);
                    try {
                        if (!HeadsUpToZoomUtils.isZoomOneHandMode(this.context)) {
                            NotificationZoomStartUtil.startZoomFromNotification(pendingIntent.getIntent(), expandableNotificationRow.getEntry().getKey(), Integer.valueOf(expandableNotificationRow.getEntry().getSbn().getUserId()), this.context.getPackageName(), 20, expandableNotificationRow.getEntry().getSbn().getOpPkg(), false);
                            Object obj = this.notificationActivityStarterLazy.get();
                            StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = obj instanceof StatusBarNotificationActivityStarter ? (StatusBarNotificationActivityStarter) obj : null;
                            if (statusBarNotificationActivityStarter == null || !statusBarNotificationActivityStarter.mActivityStarterEx.scheduleAutoCancelDismissal(statusBarNotificationActivityStarter, expandableNotificationRow.getEntry(), expandableNotificationRow)) {
                                OplusNotificationUtil.notifyClickToNms(expandableNotificationRow.getEntry().getKey());
                            }
                            NotificationStatisticUtil.onNotificationClickToZoom(expandableNotificationRow.getContext(), expandableNotificationRow.getEntry().getSbn(), expandableNotificationRow.mRowEx.getPackageFromPendingIntent(expandableNotificationRow));
                            break;
                        } else {
                            pendingIntent.send();
                            Toast toast = this.toast;
                            Context context = this.context;
                            if (toast == null) {
                                this.toast = Toast.makeText(context, context.getResources().getString(R.string.one_hand_mode_not_support_small_reply), 0);
                            } else {
                                toast.setText(context.getResources().getString(R.string.one_hand_mode_not_support_small_reply));
                            }
                            Toast toast2 = this.toast;
                            if (toast2 != null) {
                                toast2.show();
                                break;
                            }
                        }
                    } catch (PendingIntent.CanceledException unused) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "NotificationPopupMenuOperation-->zoom reply wrong CanceledException");
                            return;
                        }
                        return;
                    } catch (RemoteException unused2) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "NotificationPopupMenuOperation-->zoom reply wrong RemoteException");
                            return;
                        }
                        return;
                    } catch (SecurityException unused3) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "NotificationPopupMenuOperation-->zoom reply wrong SecurityException");
                            return;
                        }
                        return;
                    }
                }
                break;
            case 5:
                this.settingsPanelHelper.resolveSnoozeClick();
                break;
            case 6:
                setNotificationSilent(expandableNotificationRow, false);
                break;
            case 7:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    OplusNotificationEntryEx ex2 = expandableNotificationRow.getEntry().getEx();
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("gotoSetting: ", ex2 != null ? ex2.getEncryptionKey() : null, "NotificationPopupMenuOperation-->", "SystemUi--Notification");
                }
                this.metricsLogger.action(205);
                IStatusBarService barService = getBarService();
                if (barService != null) {
                    barService.onNotificationSettingsViewed(expandableNotificationRow.getEntry().getKey());
                }
                int userId = this.userTracker.getUserId();
                int uid = expandableNotificationRow.getEntry().getSbn().getUid();
                boolean zAreEqual = Intrinsics.areEqual(expandableNotificationRow.getEntry().getSbn().getPackageName(), "com.android.systemui");
                Context context2 = this.context;
                dagger.Lazy lazy = this.notificationActivityStarterLazy;
                if (!zAreEqual) {
                    OplusNotificationGutsManagerExt.INSTANCE.startOplusAppNotificationSettingsActivity(context2, (NotificationActivityStarter) lazy.get(), uid, expandableNotificationRow);
                    break;
                } else {
                    OplusNotificationGutsManagerExt.INSTANCE.startOplusAppNotificationSettingsActivity(context2, (NotificationActivityStarter) lazy.get(), UserHandle.getUid(userId, UserHandle.getAppId(uid)), expandableNotificationRow);
                    break;
                }
            case 8:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    OplusNotificationEntryEx ex3 = expandableNotificationRow.getEntry().getEx();
                    Log.d("SystemUi--Notification", KeyguardSettingProvider$$ExternalSyntheticOutline0.m("closeNotification: ", ex3 != null ? ex3.getEncryptionKey() : null, ", isCloseChannel=", this.isCloseChannel, "NotificationPopupMenuOperation-->"));
                }
                NotificationCenterHelper notificationCenterHelper = (NotificationCenterHelper) DependencyEx.sDependency.getDependency(NotificationCenterHelper.class);
                SmallAppHelper.Companion companion = SmallAppHelper.Companion;
                if (!companion.isSmallApp(expandableNotificationRow.getEntry().getSbn())) {
                    NotificationEntry entry2 = expandableNotificationRow.getEntry();
                    Context context3 = this.context;
                    entry2.getClass();
                    if (!OplusNotificationCommercializeControl.isChannelInWhiteList(context3, entry2) && !this.isCloseChannel) {
                        notificationCenterHelper.setNotificationsEnabledWithImportanceLockForPackage(entry2.getSbn().getPackageName(), expandableNotificationRow.getEntry().getSbn().getUid(), false, 102);
                        break;
                    } else {
                        String packageName = entry2.getSbn().getPackageName();
                        int uid2 = expandableNotificationRow.getEntry().getSbn().getUid();
                        NotificationChannel channel2 = entry2.getChannel();
                        notificationCenterHelper.switchNotificationChannel(packageName, uid2, channel2 != null ? channel2.getId() : null, "channel", false, 101);
                        if ((entry2.getSbn().getNotification().flags & 64) != 0) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                                OplusNotificationEntryEx ex4 = entry2.getEx();
                                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("closeNotification: FGS notification, dismiss like swipe, ", ex4 != null ? ex4.getEncryptionKey() : null, "NotificationPopupMenuOperation-->", "SystemUi--Notification");
                            }
                            dismissLikeSwipe(expandableNotificationRow);
                            break;
                        }
                    }
                } else {
                    companion.setSmallAppNotify(this.context, false, expandableNotificationRow.getEntry().getSbn());
                    dismissLikeSwipe(expandableNotificationRow);
                    break;
                }
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                break;
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation
    public final boolean isCloseChannel() {
        return this.isCloseChannel;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation
    public boolean isJumpActivity(NotificationPopupMenuOperation.Operation operation) {
        return operation == NotificationPopupMenuOperation.Operation.NOTIFICATION_TO_ZOOM || operation == NotificationPopupMenuOperation.Operation.NOTIFICATION_SETTING;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation
    public void setCloseChannel(boolean z) {
        this.isCloseChannel = z;
    }

    public final void setNotificationSilent(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusNotificationEntryEx ex = expandableNotificationRow.getEntry().getEx();
            Log.d("SystemUi--Notification", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("setNotificationSilent: isSilent=", ", ", ex != null ? ex.getEncryptionKey() : null, z, "NotificationPopupMenuOperation-->"));
        }
        try {
            StatusBarNotification sbn = expandableNotificationRow.getEntry().getSbn();
            ((NotificationCenterHelper) DependencyEx.sDependency.getDependency(NotificationCenterHelper.class)).setStowOption(sbn.getPackageName(), sbn.getUid(), z ? -1 : 1);
            this.visualStabilityProvider.setReorderingAllowed(true);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationPopupMenuOperation-->setNotificationSilent: isReorderingAllowed, Because the importance has changed,");
            }
            this.visualStabilityCoordinator.temporarilyAllowSectionChanges(expandableNotificationRow.getEntry(), SystemClock.uptimeMillis());
            String packageName = sbn.getPackageName();
            if (packageName != null) {
                CommercialBlackListManager.Companion.addExemption(packageName, this.context);
            }
        } catch (RemoteException unused) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationPopupMenuOperation--> setNotificationSilent failed");
            }
        }
    }

    public final void setNotificationTop(ExpandableNotificationRow expandableNotificationRow, boolean z) throws Resources.NotFoundException {
        StatusBarNotification sbn;
        String packageName;
        NotificationEntry representativeEntry;
        StatusBarNotification sbn2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusNotificationEntryEx ex = expandableNotificationRow.getEntry().getEx();
            Log.d("SystemUi--Notification", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("setNotificationTop: isTopped=", ", ", ex != null ? ex.getEncryptionKey() : null, z, "NotificationPopupMenuOperation-->"));
        }
        try {
            this.visualStabilityProvider.setReorderingAllowed(true);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationPopupMenuOperation-->setNotificationTop: isReorderingAllowed");
            }
            int integer = this.context.getResources().getInteger(R.integer.notification_top_max_num);
            NotificationEntry representativeEntry2 = expandableNotificationRow.getEntry().getRepresentativeEntry();
            if (representativeEntry2 == null || (sbn = representativeEntry2.getSbn()) == null || (packageName = sbn.getPackageName()) == null || (representativeEntry = expandableNotificationRow.getEntry().getRepresentativeEntry()) == null || (sbn2 = representativeEntry.getSbn()) == null) {
                return;
            }
            int uid = sbn2.getUid();
            NotificationTopListManage notificationTopListManage = getNotificationTopListManage();
            Integer numValueOf = notificationTopListManage != null ? Integer.valueOf(((NotificationTopListManageImpl) notificationTopListManage).getNotificationTopNum()) : null;
            if (numValueOf != null && numValueOf.intValue() >= integer && z) {
                this.notificationTopDialogController.showDialog(packageName, Integer.valueOf(uid));
                return;
            }
            NotificationTopListManage notificationTopListManage2 = getNotificationTopListManage();
            if (notificationTopListManage2 != null) {
                ((NotificationTopListManageImpl) notificationTopListManage2).notificationTopOperation(this.context, packageName, Integer.valueOf(uid), z);
            }
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, Log.getStackTraceString(e), null, 8);
        }
    }
}
