package com.oplus.systemui.statusbar.notification.helper;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationCenterManagerEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.wm.shell.bubbles.Bubbles;
import com.oplus.systemui.notification.notificationcenter.NotificationCenterManager;
import com.oplus.systemui.statusbar.notification.dnd.seedling.DndSeedling;
import com.oplus.systemui.statusbar.observer.LockScreenNotificationEnableSinkingObserver;
import com.oplus.systemui.statusbar.observer.LockScreenNotificationStyleObserver;
import com.oplus.systemui.statusbar.observer.ZenModeKeyguardSettingsObserver;
import com.oplus.systemui.statusbar.observer.ZenModeSettingsObserver;
import com.oplusos.systemui.common.feature.ChargingFeatureOption;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.common.multiuser.MultiUserManager;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationKeyguardHelper {
    Lazy mAfterSaleModeAlertHelper;
    Optional<Bubbles> mBubblesOptional;
    public final Context mContext;
    Lazy mDndAlertHelper;
    Lazy mEnvelopeHelper;
    public boolean mHideForCharge;
    public final LockScreenNotificationEnableSinkingObserver mLockScreenNotificationEnableSinkingObserver;
    public int mLockScreenNotificationState;
    public final LockScreenNotificationStyleObserver mLockScreenNotificationStyleObserver;
    public final Handler mMainHandler;
    public final AnonymousClass1 mMultiUserListener;
    public final AnonymousClass2 mNotifFilter;
    Lazy mNotifPipeline;
    Lazy mNotificationCenterHelper;
    public final NotificationKeyguardHelper$$ExternalSyntheticLambda0 mResetChargeStateRunnable;
    public final StatusBarStateController mStatusBarStateController;
    public final ZenModeKeyguardSettingsObserver mZenModeKeyguardObserver;
    public final ZenModeSettingsObserver mZenModeObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements IMultiUserListener {
        public /* synthetic */ NotificationKeyguardHelper this$0;

        @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
        public final void onSwitched(int i) {
            LogUtil.i(LogUtil.TAG_NOTIFICATION, "NotificationKeyguardHel", "on user switched update dnd settings");
            this.this$0.updateNotificationLockScreenState();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 extends NotifFilter {
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class LockScreenNotificationObserver extends ContentObserver {
        public LockScreenNotificationObserver() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            NotificationKeyguardHelper.this.updateNotificationLockScreenState();
        }
    }

    public NotificationKeyguardHelper(Context context, DndSeedling dndSeedling) {
        ZenModeSettingsObserver zenModeSettingsObserver = new ZenModeSettingsObserver();
        this.mZenModeObserver = zenModeSettingsObserver;
        ZenModeKeyguardSettingsObserver zenModeKeyguardSettingsObserver = new ZenModeKeyguardSettingsObserver();
        this.mZenModeKeyguardObserver = zenModeKeyguardSettingsObserver;
        LockScreenNotificationObserver lockScreenNotificationObserver = new LockScreenNotificationObserver();
        LockScreenNotificationStyleObserver lockScreenNotificationStyleObserver = new LockScreenNotificationStyleObserver();
        this.mLockScreenNotificationStyleObserver = lockScreenNotificationStyleObserver;
        LockScreenNotificationEnableSinkingObserver lockScreenNotificationEnableSinkingObserver = new LockScreenNotificationEnableSinkingObserver();
        this.mLockScreenNotificationEnableSinkingObserver = lockScreenNotificationEnableSinkingObserver;
        this.mStatusBarStateController = (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
        this.mMainHandler = (Handler) Dependency.sDependency.getDependencyInner(Dependency.MAIN_HANDLER);
        NotificationKeyguardHelper$$ExternalSyntheticLambda0 notificationKeyguardHelper$$ExternalSyntheticLambda0 = new NotificationKeyguardHelper$$ExternalSyntheticLambda0();
        notificationKeyguardHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetChargeStateRunnable = notificationKeyguardHelper$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifFilter = new AnonymousClass2("NotificationKeyguardHelupdateNotificationsNoneFilter");
        this.mContext = context;
        ObserverDispatcher.getInstance().init(context);
        Uri uriFor = Settings.Secure.getUriFor("keyguard_notification_visibility");
        zenModeSettingsObserver.register(context, false);
        zenModeKeyguardSettingsObserver.registerForUserSwitch(context, -1, false);
        lockScreenNotificationStyleObserver.registerForUserSwitch(context, -1, false);
        lockScreenNotificationEnableSinkingObserver.registerForUserSwitch(context, -1, false);
        ObserverDispatcher.getInstance().registerObserver(uriFor, lockScreenNotificationObserver, -1);
        MultiUserManager.getInstance().addListener(anonymousClass1);
        dndSeedling.init();
        updateNotificationLockScreenState();
    }

    public final void addFinalizeFilter() {
        ((NotifPipeline) this.mNotifPipeline.get()).addFinalizeFilter(this.mNotifFilter);
    }

    public Lazy getEnvelopeHelper() {
        return this.mEnvelopeHelper;
    }

    public int getLockScreenNotificationStyle() {
        return this.mLockScreenNotificationStyleObserver.getLockScreenNotificationStyle();
    }

    public Lazy getNotifPipeline() {
        return this.mNotifPipeline;
    }

    public final boolean isWhiteListNotificationOnKeyguard(NotificationEntry notificationEntry) {
        boolean z;
        SmartDriverHelper smartDriverHelper = (SmartDriverHelper) ((NotificationCenterManager) DependencyEx.sDependency.getDependency(NotificationCenterManagerEx.class)).getHelper();
        smartDriverHelper.getClass();
        if (notificationEntry.getSbn() == null || notificationEntry.getSbn().getNotification() == null) {
            z = false;
        } else {
            z = smartDriverHelper.mSmartDriverPkg.equals(notificationEntry.getSbn().getPackageName()) && "smart_drive_channel".equals(notificationEntry.getSbn().getNotification().getChannelId()) && !notificationEntry.getSbn().isClearable();
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("isSmartDriveChannelNotification:", ",notification:", z);
                sbM.append(notificationEntry.getEx().getEncryptionKey());
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "Notification--SmartDriverHelper", sbM.toString());
            }
        }
        return z || ((DndAlertHelper) this.mDndAlertHelper.get()).isDNDNoticeChannelNotification(notificationEntry) || ((AfterSaleModeAlertHelper) this.mAfterSaleModeAlertHelper.get()).isAfterSaleModeNoticeChannelNotification(notificationEntry);
    }

    public final void resetNotificationForCharge() {
        ChargingFeatureOption.INSTANCE.getClass();
        if (ChargingFeatureOption.isSupportFullscreenChargeAnim()) {
            return;
        }
        boolean normalDebug = LogUtil.getNormalDebug();
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        if (normalDebug) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationKeyguardHel", "resetNotificationForCharge mHideForCharge " + this.mHideForCharge + "  getState = " + statusBarStateController.getState());
        }
        if (this.mHideForCharge) {
            Handler handler = this.mMainHandler;
            NotificationKeyguardHelper$$ExternalSyntheticLambda0 notificationKeyguardHelper$$ExternalSyntheticLambda0 = this.mResetChargeStateRunnable;
            if (handler.hasCallbacks(notificationKeyguardHelper$$ExternalSyntheticLambda0)) {
                handler.removeCallbacks(notificationKeyguardHelper$$ExternalSyntheticLambda0);
            }
            this.mHideForCharge = false;
            int state = statusBarStateController.getState();
            if (state == 1 || state == 2) {
                this.mNotifFilter.invalidateList("updateNotificationsNoneFilter");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldShowOnKeyguard(android.service.notification.StatusBarNotification r11) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper.shouldShowOnKeyguard(android.service.notification.StatusBarNotification):boolean");
    }

    public final void updateNotificationLockScreenState() {
        if (this.mContext != null) {
            NotificationFeatureOption.INSTANCE.getClass();
            this.mLockScreenNotificationState = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "keyguard_notification_visibility", NotificationFeatureOption.isDefaultLockScreenNotificationContentHidden ? 2 : 1, KeyguardUpdateMonitor.getCurrentUser());
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mLockScreenNotificationState, LogUtil.TAG_NOTIFICATION, "NotificationKeyguardHel", new StringBuilder("updateNotificationLockScreenState: "));
            }
        }
    }
}
