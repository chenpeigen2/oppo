package com.oplus.systemui.notification.headsup;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.Dependency;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.keyguard.ChargeUtils;
import com.oplus.systemui.notification.extend.OplusNotificationEx;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusHeadsUpManagerExImpl extends OplusHeadsUpManagerEx implements OplusNotificationEx, CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String HEADS_UP_SNOOZE_TIME = "snooze_time_ms";
    private static final String TAG = "OplusHeadsUpManagerExImpl";
    private Context context;
    private final Handler handler;
    private final Lazy headsUpManager;
    private final NotificationLockscreenUserManager lockscreenUserManager;
    private final ContentObserver settingsObserver;
    public int snoozeLengthMs;
    private final OplusHeadsUpManagerExImpl$userChangedListener$1 userChangedListener;
    public int user = -2;
    public final Uri suppressBannerModeUri = Settings.System.getUriFor(HEADS_UP_SNOOZE_TIME);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.headsup.OplusHeadsUpManagerExImpl$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ OplusHeadsUpManagerExImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            boolean z = ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing;
            OplusHeadsUpManagerExImpl oplusHeadsUpManagerExImpl = this.this$0;
            if (oplusHeadsUpManagerExImpl.getSnoozeLengthMs() == Integer.MAX_VALUE && z) {
                ((HeadsUpManagerImpl) oplusHeadsUpManagerExImpl.headsUpManager.get()).cleanSnoozePkgs(ChargeUtils.UPDATE_ANIM_SCREEN_OFF);
            }
        }
    }

    public OplusHeadsUpManagerExImpl(Context context, final Handler handler, NotificationLockscreenUserManager notificationLockscreenUserManager, Lazy lazy) {
        this.context = context;
        this.handler = handler;
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.headsUpManager = lazy;
        OplusHeadsUpManagerExImpl$userChangedListener$1 oplusHeadsUpManagerExImpl$userChangedListener$1 = new OplusHeadsUpManagerExImpl$userChangedListener$1();
        oplusHeadsUpManagerExImpl$userChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userChangedListener = oplusHeadsUpManagerExImpl$userChangedListener$1;
        this.settingsObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.notification.headsup.OplusHeadsUpManagerExImpl$settingsObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                this.this$0.loadSnoozeMode("snooze mode changed");
                ((HeadsUpManagerImpl) this.this$0.headsUpManager.get()).cleanSnoozePkgs("settings changed");
            }
        };
    }

    @Override // com.oplus.systemui.notification.headsup.OplusHeadsUpManagerEx
    public int getSnoozeLengthMs() {
        return this.snoozeLengthMs;
    }

    public final void loadSnoozeMode(String str) {
        int intForUser = Settings.System.getIntForUser(this.context.getContentResolver(), HEADS_UP_SNOOZE_TIME, 0, this.user);
        if (intForUser == -1) {
            intForUser = Integer.MAX_VALUE;
        }
        setSnoozeLengthMs(intForUser);
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("loadSnoozeMode: time:", getSnoozeLengthMs(), this.user, ", user:", ", reason:");
        sbM.append(str);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
    }

    @Override // com.oplus.systemui.notification.headsup.OplusHeadsUpManagerEx
    public void onHeadsUpSnoozed(StatusBarNotification statusBarNotification) {
        int snoozeLengthMs = getSnoozeLengthMs() == Integer.MAX_VALUE ? -1 : getSnoozeLengthMs();
        Context context = this.context;
        int i = this.user;
        String packageName = statusBarNotification.getPackageName();
        int uid = statusBarNotification.getUid();
        Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationStatisticUtil", Fragment$5$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m(i, "onHeadsUpSnooze : userid:", ", pkg:", packageName, "("), uid, snoozeLengthMs, "), time:"));
        }
        HashMap map = new HashMap();
        map.put("user_id", String.valueOf(i));
        map.put("pkg", packageName);
        map.put("uid", String.valueOf(uid));
        map.put("policy", String.valueOf(snoozeLengthMs));
        OplusTrackProxyUtil.onCommon(context, "20082", "oplus_heads_up_notification_snooze", map);
    }

    public void setSnoozeLengthMs(int i) {
        this.snoozeLengthMs = i;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).addUserChangedListener(this.userChangedListener);
        loadSnoozeMode("init");
        this.context.getContentResolver().registerContentObserver(this.suppressBannerModeUri, false, this.settingsObserver, this.user);
        KeyguardStateController keyguardStateController = (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass1);
    }
}
