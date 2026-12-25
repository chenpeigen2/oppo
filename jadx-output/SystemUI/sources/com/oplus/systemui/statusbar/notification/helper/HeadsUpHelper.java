package com.oplus.systemui.statusbar.notification.helper;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.statusbar.notification.collection.NotificationCenterManagerEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.window.shared.model.StatusBarWindowState;
import com.oplus.confinemode.OplusConfineModeManager;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.notification.envelope.EnvelopeHelper;
import com.oplus.systemui.notification.interruption.gamespace.QSNoDisturbObserver;
import com.oplus.systemui.notification.notificationcenter.NotificationCenterManager;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguardImpl;
import com.oplus.systemui.statusbar.observer.GameBarrageObserver;
import com.oplus.systemui.statusbar.observer.GameModeObserver;
import com.oplus.systemui.statusbar.observer.GameSpaceObserver;
import com.oplus.systemui.statusbar.observer.InCallUIFloatingWindowObserver;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.common.multiuser.MultiUserManager;
import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.Util;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class HeadsUpHelper {
    public final AnonymousClass2 mConfigurationListener;
    public final Context mContext;
    PerDisplayRepository mDisplaySubComponentRepository;
    EnvelopeHelper mEnvelopeHelper;
    public boolean mEnvelopeShow;
    public final GameBarrageObserver mGameBarrageObserver;
    public final GameModeObserver mGameModeObserver;
    public final GameSpaceObserver mGameSpaceObserver;
    public final String[] mGameSpaceWhitelist;
    public final InCallUIFloatingWindowObserver mInCallUIFloatingWindowObserver;
    public final AnonymousClass1 mMultiUserListener;
    NotificationCenterHelper mNotificationCenterHelper;
    Lazy mNotificationDependOnKeyguard;
    public int mOrientation;
    public final QSNoDisturbObserver mQSNoDisturbObserver;
    ShadeDisplaysRepository mShadeDisplaysRepository;
    SmallAppHelper mSmallAppHelper;
    public String[] mSupportDanmakuPkg;
    public String mThirdPartTelAppPkg;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.helper.HeadsUpHelper$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements IMultiUserListener {
        public /* synthetic */ HeadsUpHelper this$0;

        @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
        public final void onSwitched(int i) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "HeadsUpHelper", "on user switched update danmake value");
            }
            this.this$0.mGameBarrageObserver.onChange(false, null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.helper.HeadsUpHelper$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ HeadsUpHelper this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.mOrientation = configuration.orientation;
        }
    }

    public HeadsUpHelper(Context context, GameSpaceObserver gameSpaceObserver, QSNoDisturbObserver qSNoDisturbObserver, GameBarrageObserver gameBarrageObserver, InCallUIFloatingWindowObserver inCallUIFloatingWindowObserver, ConfigurationController configurationController) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mEnvelopeShow = false;
        new HashMap();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mContext = context;
        this.mGameSpaceWhitelist = context.getResources().getStringArray(R.array.heads_up_game_space_whitelist);
        this.mGameSpaceObserver = gameSpaceObserver;
        this.mQSNoDisturbObserver = qSNoDisturbObserver;
        gameSpaceObserver.getClass();
        ObserverDispatcher.getInstance().registerObserver(Settings.Global.getUriFor("disturb_for_game_space_mode_flag"), gameSpaceObserver, -1);
        gameSpaceObserver.isInGameSpaceDisturb = gameSpaceObserver.inGameSpaceDisturb();
        qSNoDisturbObserver.getClass();
        ObserverDispatcher.getInstance().registerObserver(Settings.Secure.getUriFor("qs_no_disturb"), qSNoDisturbObserver, -1);
        qSNoDisturbObserver.isInGameSpaceDisturb = qSNoDisturbObserver.isBannerBlockedByQS();
        GameModeObserver gameModeObserver = new GameModeObserver();
        this.mGameModeObserver = gameModeObserver;
        gameModeObserver.register(context, false);
        this.mInCallUIFloatingWindowObserver = inCallUIFloatingWindowObserver;
        inCallUIFloatingWindowObserver.observe();
        Settings.Secure.getIntForUser(context.getContentResolver(), "qs_no_disturb", -1, -2);
        this.mGameBarrageObserver = gameBarrageObserver;
        gameBarrageObserver.observe();
        MultiUserManager.getInstance().addListener(anonymousClass1);
        this.mOrientation = context.getResources().getConfiguration().orientation;
        configurationController.addCallback(anonymousClass2);
    }

    public boolean getEnvelopeShow() {
        return this.mEnvelopeShow;
    }

    public final int getImportance(NotificationEntry notificationEntry) {
        StatusBarNotification sbn = notificationEntry.getSbn();
        int importance = notificationEntry.getImportance();
        int i = 3;
        if (SmallAppHelper.Companion.isSmallApp(sbn)) {
            if (LogUtil.getNormalDebug()) {
                StringBuilder sb = new StringBuilder("shouldHeadsUp:unimportant notification: ");
                sb.append(notificationEntry.getEx().getEncryptionKey());
                sb.append(",smallAppImportance: ");
                sb.append(this.mSmallAppHelper.getImportanceOfSmallApp(sbn, 3));
                sb.append(",sbn-importance:");
                sb.append(notificationEntry.getImportance());
                sb.append(",priority:");
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(sbn.getNotification().priority, LogUtil.TAG_NOTIFICATION, "HeadsUpHelper", sb);
            }
            importance = this.mSmallAppHelper.getImportanceOfSmallApp(sbn, importance);
        }
        if (importance == 0 || !(sbn.getNotification().getChannelId() == null || "miscellaneous".equals(sbn.getNotification().getChannelId()))) {
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(importance, "Notification--getImportance oriImportance = ", ",vibrate:");
                sbM.append(Arrays.toString(sbn.getNotification().vibrate));
                sbM.append(",sound:");
                sbM.append(sbn.getNotification().sound);
                Log.d("HeadsUpHelper", sbM.toString());
            }
            return importance;
        }
        boolean z = (sbn.getNotification().vibrate == null && sbn.getNotification().sound == null && (sbn.getNotification().defaults & 2) == 0 && (sbn.getNotification().defaults & 1) == 0) ? false : true;
        boolean z2 = sbn.getNotification().priority >= 1;
        boolean z3 = "com.tencent.mm".equals(sbn.getPackageName()) && !sbn.isOngoing() && sbn.getNotification().priority >= 0;
        if ((z && z2) || z3) {
            i = 4;
        } else if (!z2 && !z && importance > 2) {
            i = 2;
        } else if ((!z2 || z || importance <= 3) && (z2 || importance <= 3)) {
            i = importance;
        }
        int i2 = sbn.getNotification().fullScreenIntent == null ? i : 4;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("Notification--getImportance oriImportance = ", i2, ",isNoisy:", ",isHigh:", z);
            sbM2.append(z2);
            sbM2.append(",fullIntent:");
            ChildHelper$$ExternalSyntheticOutline0.m("HeadsUpHelper", sbM2, sbn.getNotification().fullScreenIntent != null);
        }
        return i2;
    }

    public String getThirdPartTelAppPkg() {
        return this.mThirdPartTelAppPkg;
    }

    public boolean getTopIsFullscreen() {
        StatusBarWindowState statusBarWindowState = StatusBarWindowState.Showing;
        StatusBarWindowState statusBarWindowState2 = (StatusBarWindowState) ((ReferenceSysUIDisplaySubcomponent) ((PerDisplayInstanceRepositoryImpl) this.mDisplaySubComponentRepository).getOrDefault(((Integer) this.mShadeDisplaysRepository.getDisplayId().getValue()).intValue())).getStatusBarWindowStateRepository().getWindowState().getValue();
        boolean z = statusBarWindowState2 == StatusBarWindowState.Hidden || statusBarWindowState2 == StatusBarWindowState.Hiding;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "HeadsUpHelper", "getTopIsFullscreen = " + z + ", statusBarWindowState = " + statusBarWindowState2);
        }
        return z;
    }

    public final boolean isThirdPartInCallNotification(StatusBarNotification statusBarNotification) {
        if (statusBarNotification == null || statusBarNotification.getNotification().fullScreenIntent == null || !SystemDialogReceiver.REASON_CALL.equals(statusBarNotification.getNotification().category) || "com.android.incallui".equals(statusBarNotification.getPackageName()) || "com.google.android.dialer".equals(statusBarNotification.getPackageName())) {
            return false;
        }
        this.mThirdPartTelAppPkg = statusBarNotification.getPackageName();
        return true;
    }

    public void setEnvelopeShow(boolean z) {
        this.mEnvelopeShow = z;
    }

    public final boolean shouldPeekByOS(StatusBarNotification statusBarNotification) {
        ((NotificationDependOnKeyguardImpl) ((NotificationDependOnKeyguard) this.mNotificationDependOnKeyguard.get())).getClass();
        LockDeadUtil.INSTANCE.getClass();
        if (!LockDeadUtil.isLockDeadState) {
            Uri uri = Util.ROM_UPDATE_CONTENT_URI;
            if (ChildrenModeObserver.getInstance().mIsChildrenMode) {
                if (LogUtil.getNormalDebug()) {
                    Log.d("HeadsUpHelper", "Notification--No peeking: suppress by os policy--isChildrenMode");
                    return false;
                }
            } else if (!suppress(statusBarNotification)) {
                ((NotificationDependOnKeyguardImpl) ((NotificationDependOnKeyguard) this.mNotificationDependOnKeyguard.get())).isKeyguardShowing();
                if (this.mInCallUIFloatingWindowObserver.getShowing()) {
                    if (LogUtil.getNormalDebug()) {
                        Log.d("HeadsUpHelper", "Notification--No peeking: suppress by os policy--suppressForCall");
                        return false;
                    }
                } else if (this.mEnvelopeShow) {
                    if (LogUtil.getNormalDebug()) {
                        Log.d("HeadsUpHelper", "Notification--No peeking: suppress by os policy--envelopeShow");
                        return false;
                    }
                } else {
                    if (!suppressForThirdPartInCall(statusBarNotification)) {
                        return true;
                    }
                    if (LogUtil.getNormalDebug()) {
                        Log.d("HeadsUpHelper", "Notification--No peeking: suppress by os policy--suppressForThirdPartInCall");
                    }
                }
            } else if (LogUtil.getNormalDebug()) {
                Log.d("HeadsUpHelper", "Notification--No peeking: suppress by os policy--suppress");
                return false;
            }
        } else if (LogUtil.getNormalDebug()) {
            Log.d("HeadsUpHelper", "Notification--No peeking: suppress by os policy--lockDeadState");
            return false;
        }
        return false;
    }

    public final boolean suppress(StatusBarNotification statusBarNotification) {
        String packageName = statusBarNotification.getPackageName();
        String string = statusBarNotification.getNotification().extras.getString("small_app_package", "");
        if (SmallAppHelper.isSmallApp(statusBarNotification) && this.mSmallAppHelper.suppressForSmallApp(string)) {
            if (LogUtil.getNormalDebug()) {
                Fragment$5$$ExternalSyntheticOutline0.m("Notification--suppress-smallApp ,smallAppPkg:", string, "HeadsUpHelper");
                return true;
            }
        } else {
            if (!((SmartDriverHelper) ((NotificationCenterManager) DependencyEx.sDependency.getDependency(NotificationCenterManagerEx.class)).getHelper()).getSmartDriverBannerBlocked(packageName)) {
                return false;
            }
            if (LogUtil.getNormalDebug()) {
                Log.d("HeadsUpHelper", "Notification--suppressForSmartDrive");
            }
        }
        return true;
    }

    public final boolean suppressForGameSpaceOrSA(String str, StatusBarNotification statusBarNotification) {
        boolean z;
        String string;
        if (!Arrays.asList(this.mGameSpaceWhitelist).contains(str)) {
            boolean z2 = this.mGameModeObserver.isInGameMode;
            QSNoDisturbObserver qSNoDisturbObserver = this.mQSNoDisturbObserver;
            if (z2) {
                boolean zIsThirdPartInCallNotification = isThirdPartInCallNotification(statusBarNotification);
                boolean z3 = OplusConfineModeManager.getInstance().getConfineMode() == 8;
                boolean z4 = !zIsThirdPartInCallNotification || z3;
                z = this.mGameSpaceObserver.isInGameSpaceDisturb && z4;
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m(" keyword : isThirdPartyCall = ", " , isGameFocusModeOn = ", " , shouldSuppressThirdPartCall = ", zIsThirdPartInCallNotification, z3);
                sbM.append(z4);
                string = sbM.toString();
            } else {
                z = qSNoDisturbObserver.isInGameSpaceDisturb;
                string = "";
            }
            if (z) {
                if (statusBarNotification != null) {
                    statusBarNotification.getKey();
                }
                StringBuilder sbM2 = RowView$$ExternalSyntheticOutline0.m("Notification--suppressForGameSpaceOrSA isSuppress:true isGameMode:", " mIsBlockBannerByQS:", z2);
                sbM2.append(qSNoDisturbObserver.isInGameSpaceDisturb);
                sbM2.append(string);
                LogUtil.i(LogUtil.TAG_NOTIFICATION, "HeadsUpHelper", sbM2.toString());
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016d A[Catch: Exception -> 0x0183, NoSuchMethodError -> 0x01a4, TryCatch #5 {Exception -> 0x0183, NoSuchMethodError -> 0x01a4, blocks: (B:80:0x0162, B:82:0x016d, B:84:0x0175, B:86:0x017b, B:99:0x0194, B:91:0x0185, B:93:0x018b, B:95:0x018e), top: B:124:0x0162 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0185 A[Catch: Exception -> 0x0183, NoSuchMethodError -> 0x01a4, TryCatch #5 {Exception -> 0x0183, NoSuchMethodError -> 0x01a4, blocks: (B:80:0x0162, B:82:0x016d, B:84:0x0175, B:86:0x017b, B:99:0x0194, B:91:0x0185, B:93:0x018b, B:95:0x018e), top: B:124:0x0162 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean suppressForThirdPartInCall(android.service.notification.StatusBarNotification r10) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.helper.HeadsUpHelper.suppressForThirdPartInCall(android.service.notification.StatusBarNotification):boolean");
    }
}
