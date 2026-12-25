package com.android.systemui.statusbar.policy;

import android.app.IActivityManager;
import android.app.role.OnRoleHoldersChangedListener;
import android.app.role.RoleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.database.ExecutorContentObserver;
import android.media.projection.MediaProjectionInfo;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.os.Trace;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.telephony.TelephonyManager;
import android.util.ArraySet;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.FrameworkStatsLog;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.settings.GlobalSettings;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class SensitiveNotificationProtectionControllerImpl implements SensitiveNotificationProtectionController {
    public static final List SENSITIVE_EXEMPT_PACKAGES = List.of("com.oplus.olc", "com.coloros.translate.engine", "com.oplus.cast", "com.oplus.games", "com.oplus.screenrecorder", "com.oplus.ocar");
    public SensitiveNotificatioMediaProjectionSession mActiveMediaProjectionSession;
    public final SensitiveNotificationProtectionControllerLogger mLogger;

    @VisibleForTesting
    final MediaProjectionManager.Callback mMediaProjectionCallback;
    public final PackageManager mPackageManager;
    public volatile MediaProjectionInfo mProjection;

    @VisibleForTesting
    final OnRoleHoldersChangedListener mRoleHoldersChangedListener;
    public final RoleManager mRoleManager;
    public final ArraySet mSessionProtectionExemptPackages = new ArraySet();
    public final ArraySet mNotificationProtectionExemptPackages = new ArraySet();
    public final ListenerSet mListeners = new ListenerSet();
    public ArraySet mNotificationProtectionExemptByRolePackages = new ArraySet();
    public boolean mDisableScreenShareProtections = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements OnRoleHoldersChangedListener {
        public /* synthetic */ SensitiveNotificationProtectionControllerImpl this$0;

        public final void onRoleHoldersChanged(String str, UserHandle userHandle) {
            if (str.equals("android.app.role.COMPANION_DEVICE_APP_STREAMING")) {
                List roleHoldersAsUser = this.this$0.mRoleManager.getRoleHoldersAsUser(str, userHandle);
                ArraySet arraySet = new ArraySet();
                Iterator it = roleHoldersAsUser.iterator();
                while (it.hasNext()) {
                    arraySet.add(new RoleHolder(userHandle, (String) it.next()));
                }
                this.this$0.mNotificationProtectionExemptByRolePackages = arraySet;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 extends ExecutorContentObserver {
        public final /* synthetic */ Handler val$mainHandler;
        public final /* synthetic */ GlobalSettings val$settings;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Executor executor, GlobalSettings globalSettings, Handler handler) {
            super(executor);
            this.val$settings = globalSettings;
            this.val$mainHandler = handler;
        }

        public final void onChange(boolean z) {
            super.onChange(z);
            boolean z2 = this.val$settings.getInt("disable_screen_share_protections_for_apps_and_notifications", 0) != 0;
            Handler handler = this.val$mainHandler;
            SensitiveNotificationProtectionControllerImpl$3$$ExternalSyntheticLambda0 sensitiveNotificationProtectionControllerImpl$3$$ExternalSyntheticLambda0 = new SensitiveNotificationProtectionControllerImpl$3$$ExternalSyntheticLambda0();
            sensitiveNotificationProtectionControllerImpl$3$$ExternalSyntheticLambda0.f$0 = this;
            sensitiveNotificationProtectionControllerImpl$3$$ExternalSyntheticLambda0.f$1 = z2;
            VarHandle.storeStoreFence();
            handler.post(sensitiveNotificationProtectionControllerImpl$3$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class RoleHolder {
        public final String mPackageName;
        public final UserHandle mUserHandle;

        public RoleHolder(UserHandle userHandle, String str) {
            this.mPackageName = str;
            this.mUserHandle = userHandle;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof RoleHolder) {
                RoleHolder roleHolder = (RoleHolder) obj;
                if (Objects.equals(this.mPackageName, roleHolder.mPackageName) && Objects.equals(this.mUserHandle, roleHolder.mUserHandle)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.mPackageName, this.mUserHandle);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class SensitiveNotificatioMediaProjectionSession {
        public boolean mExempt;
        public int mProjectionAppUid;
        public long mSessionId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.ContentObserver, com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl$3] */
    public SensitiveNotificationProtectionControllerImpl(Context context, GlobalSettings globalSettings, MediaProjectionManager mediaProjectionManager, IActivityManager iActivityManager, PackageManager packageManager, TelephonyManager telephonyManager, RoleManager roleManager, Handler handler, Executor executor, SensitiveNotificationProtectionControllerLogger sensitiveNotificationProtectionControllerLogger) {
        MediaProjectionManager.Callback callback = new MediaProjectionManager.Callback() { // from class: com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl.1
            public final void onStart(MediaProjectionInfo mediaProjectionInfo) {
                int packageUidAsUser;
                Trace.beginSection("SNPC.onProjectionStart");
                try {
                    SensitiveNotificationProtectionControllerImpl sensitiveNotificationProtectionControllerImpl = SensitiveNotificationProtectionControllerImpl.this;
                    List list = SensitiveNotificationProtectionControllerImpl.SENSITIVE_EXEMPT_PACKAGES;
                    sensitiveNotificationProtectionControllerImpl.updateProjectionStateAndNotifyListeners(mediaProjectionInfo);
                    SensitiveNotificationProtectionControllerImpl sensitiveNotificationProtectionControllerImpl2 = SensitiveNotificationProtectionControllerImpl.this;
                    sensitiveNotificationProtectionControllerImpl2.mLogger.logProjectionStart(sensitiveNotificationProtectionControllerImpl2.isSensitiveStateActive(), mediaProjectionInfo.getPackageName());
                    try {
                        packageUidAsUser = SensitiveNotificationProtectionControllerImpl.this.mPackageManager.getPackageUidAsUser(mediaProjectionInfo.getPackageName(), mediaProjectionInfo.getUserHandle().getIdentifier());
                    } catch (PackageManager.NameNotFoundException unused) {
                        Log.w("SNPC", "Package " + mediaProjectionInfo.getPackageName() + " not found");
                        packageUidAsUser = -1;
                    }
                    int i = packageUidAsUser;
                    SensitiveNotificationProtectionControllerImpl sensitiveNotificationProtectionControllerImpl3 = SensitiveNotificationProtectionControllerImpl.this;
                    long jNextLong = new Random().nextLong();
                    boolean z = !SensitiveNotificationProtectionControllerImpl.this.isSensitiveStateActive();
                    SensitiveNotificatioMediaProjectionSession sensitiveNotificatioMediaProjectionSession = new SensitiveNotificatioMediaProjectionSession();
                    sensitiveNotificatioMediaProjectionSession.mSessionId = jNextLong;
                    sensitiveNotificatioMediaProjectionSession.mProjectionAppUid = i;
                    sensitiveNotificatioMediaProjectionSession.mExempt = z;
                    VarHandle.storeStoreFence();
                    sensitiveNotificationProtectionControllerImpl3.mActiveMediaProjectionSession = sensitiveNotificatioMediaProjectionSession;
                    FrameworkStatsLog.write(830, jNextLong, i, z, 1, 1);
                } finally {
                    Trace.endSection();
                }
            }

            public final void onStop(MediaProjectionInfo mediaProjectionInfo) {
                Trace.beginSection("SNPC.onProjectionStop");
                try {
                    SensitiveNotificationProtectionControllerImpl.this.mLogger.logProjectionStop();
                    SensitiveNotificationProtectionControllerImpl sensitiveNotificationProtectionControllerImpl = SensitiveNotificationProtectionControllerImpl.this;
                    SensitiveNotificatioMediaProjectionSession sensitiveNotificatioMediaProjectionSession = sensitiveNotificationProtectionControllerImpl.mActiveMediaProjectionSession;
                    if (sensitiveNotificatioMediaProjectionSession != null) {
                        FrameworkStatsLog.write(830, sensitiveNotificatioMediaProjectionSession.mSessionId, sensitiveNotificatioMediaProjectionSession.mProjectionAppUid, sensitiveNotificatioMediaProjectionSession.mExempt, 2, 1);
                        sensitiveNotificationProtectionControllerImpl.mActiveMediaProjectionSession = null;
                    }
                    SensitiveNotificationProtectionControllerImpl.this.updateProjectionStateAndNotifyListeners(null);
                } finally {
                    Trace.endSection();
                }
            }
        };
        this.mMediaProjectionCallback = callback;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRoleHoldersChangedListener = anonymousClass2;
        this.mLogger = sensitiveNotificationProtectionControllerLogger;
        this.mPackageManager = packageManager;
        this.mRoleManager = roleManager;
        ?? anonymousClass3 = new AnonymousClass3(executor, globalSettings, handler);
        globalSettings.registerContentObserverSync("disable_screen_share_protections_for_apps_and_notifications", (ContentObserver) anonymousClass3);
        SensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda0 sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda0 = new SensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda0();
        sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda0.f$0 = anonymousClass3;
        VarHandle.storeStoreFence();
        executor.execute(sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda0);
        SensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda1 sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda1 = new SensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda1();
        sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda1.f$1 = context;
        sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda1.f$2 = iActivityManager;
        sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda1.f$3 = telephonyManager;
        sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda1.f$4 = handler;
        VarHandle.storeStoreFence();
        executor.execute(sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda1);
        mediaProjectionManager.addCallback(callback, handler);
        roleManager.addOnRoleHoldersChangedListenerAsUser(executor, anonymousClass2, UserHandle.ALL);
    }

    public final boolean isSensitiveStateActive() {
        return this.mProjection != null;
    }

    public final void registerSensitiveStateListener(Runnable runnable) {
        this.mListeners.addIfAbsent(runnable);
    }

    public final boolean shouldProtectNotification(NotificationEntry notificationEntry) {
        MediaProjectionInfo mediaProjectionInfo;
        if (isSensitiveStateActive() && (mediaProjectionInfo = this.mProjection) != null) {
            StatusBarNotification sbn = notificationEntry.getSbn();
            if ((!sbn.getNotification().isFgsOrUij() || !sbn.getPackageName().equals(mediaProjectionInfo.getPackageName())) && !UserHandle.isCore(sbn.getUid()) && !this.mNotificationProtectionExemptPackages.contains(sbn.getPackageName())) {
                boolean z = notificationEntry.getSbn().getNotification().visibility == 0;
                boolean z2 = notificationEntry.getRanking().getChannel() != null && notificationEntry.getRanking().getChannel().getLockscreenVisibility() == 0;
                if (z || z2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateProjectionStateAndNotifyListeners(android.media.projection.MediaProjectionInfo r9) {
        /*
            r8 = this;
            com.android.systemui.util.Assert.isMainThread()
            boolean r0 = r8.isSensitiveStateActive()
            boolean r1 = r8.mDisableScreenShareProtections
            r2 = 0
            java.lang.String r3 = "SNPC"
            if (r1 == 0) goto L16
            java.lang.String r9 = "Screen share protections disabled"
            android.util.Log.w(r3, r9)
        L13:
            r9 = r2
            goto La2
        L16:
            java.lang.String r1 = "Screen share protections exempt for package "
            if (r9 == 0) goto L3a
            android.util.ArraySet r4 = r8.mSessionProtectionExemptPackages
            java.lang.String r5 = r9.getPackageName()
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L3a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r1)
            java.lang.String r9 = r9.getPackageName()
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            android.util.Log.w(r3, r9)
            goto L13
        L3a:
            if (r9 == 0) goto L63
            java.lang.String r4 = r9.getPackageName()
            android.content.pm.PackageManager r5 = r8.mPackageManager
            java.lang.String r6 = "android.permission.RECORD_SENSITIVE_CONTENT"
            int r4 = r5.checkPermission(r6, r4)
            if (r4 != 0) goto L63
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r1)
            java.lang.String r9 = r9.getPackageName()
            r4.append(r9)
            java.lang.String r9 = " via permission"
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            android.util.Log.w(r3, r9)
            goto L13
        L63:
            if (r9 == 0) goto L93
            android.util.ArraySet r4 = r8.mNotificationProtectionExemptByRolePackages
            com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl$RoleHolder r5 = new com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl$RoleHolder
            java.lang.String r6 = r9.getPackageName()
            android.os.UserHandle r7 = r9.getUserHandle()
            r5.<init>(r7, r6)
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L93
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r1)
            java.lang.String r9 = r9.getPackageName()
            r4.append(r9)
            java.lang.String r9 = " via role(s) held"
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            android.util.Log.w(r3, r9)
            goto L13
        L93:
            if (r9 == 0) goto La2
            android.app.ActivityOptions$LaunchCookie r1 = r9.getLaunchCookie()
            if (r1 == 0) goto La2
            java.lang.String r9 = "Screen share protections exempt for single app screenshare"
            android.util.Log.w(r3, r9)
            goto L13
        La2:
            r8.mProjection = r9
            if (r0 != 0) goto Lae
            boolean r9 = r8.isSensitiveStateActive()
            if (r9 == 0) goto Lad
            goto Lae
        Lad:
            return
        Lae:
            com.android.systemui.util.ListenerSet r8 = r8.mListeners
            com.android.systemui.accessibility.floatingmenu.MenuListViewTouchHandler$$ExternalSyntheticLambda0 r9 = new com.android.systemui.accessibility.floatingmenu.MenuListViewTouchHandler$$ExternalSyntheticLambda0
            r9.<init>()
            r8.forEach(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl.updateProjectionStateAndNotifyListeners(android.media.projection.MediaProjectionInfo):void");
    }
}
