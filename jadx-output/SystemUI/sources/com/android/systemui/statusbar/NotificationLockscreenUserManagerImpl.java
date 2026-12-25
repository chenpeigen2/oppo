package com.android.systemui.statusbar;

import android.app.ActivityOptions;
import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.UserInfo;
import android.database.ContentObserver;
import android.database.ExecutorContentObserver;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.StatsEvent;
import android.util.StatsLog;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.DejankUtils;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.statusbar.OplusNotificationLockscreenUserManagerExImpl;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationLockscreenUserManagerImpl implements Dumpable, NotificationLockscreenUserManager, StatusBarStateController.StateListener {
    public final AnonymousClass1 mAllUsersReceiver;
    public final Executor mBackgroundExecutor;
    public final AnonymousClass1 mBaseBroadcastReceiver;
    public final NotificationClickNotifier mClickNotifier;
    public final Lazy mCommonNotifCollectionLazy;
    protected final AtomicBoolean mConnectedToWifi;
    public final Context mContext;
    public final SparseArray mCurrentManagedProfiles;
    public final SparseArray mCurrentProfiles;
    public int mCurrentUserId;
    public final DevicePolicyManager mDevicePolicyManager;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final KeyguardManager mKeyguardManager;
    public final AnonymousClass1 mKeyguardReceiver;
    public final KeyguardStateController mKeyguardStateController;
    protected final AtomicLong mLastLockTime;
    protected final AtomicLong mLastWifiConnectionTime;
    public final LockPatternUtils mLockPatternUtils;
    public final Collection mLockScreenUris;
    protected final AtomicBoolean mLocked;
    public final AnonymousClass5 mLockscreenSettingsObserver;
    public final Executor mMainExecutor;
    public final Lazy mNotificationLockscreenUserManagerEx;
    public final AtomicLong mOtpRedactionRequiredLockTimeMs;
    public NotificationPresenter mPresenter;
    public final AtomicBoolean mRedactOtpOnWifi;
    public final SecureSettings mSecureSettings;
    public boolean mShowLockscreenNotifications;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserManager mUserManager;
    public final Lazy mVisibilityProviderLazy;
    public static final Uri SHOW_LOCKSCREEN = Settings.Secure.getUriFor("lock_screen_show_notifications");
    public static final Uri SHOW_PRIVATE_LOCKSCREEN = Settings.Secure.getUriFor("lock_screen_allow_private_notifications");
    public static final Uri REDACT_OTP_ON_WIFI = Settings.Secure.getUriFor("redact_otp_on_wifi");
    public static final Uri OTP_REDACTION_LOCK_TIME = Settings.Secure.getUriFor("otp_redaction_lock_time");
    public static final long DEFAULT_LOCK_TIME_FOR_SENSITIVE_REDACTION_MS = 600000;
    public final Object mLock = new Object();
    public final SparseBooleanArray mLockscreenPublicMode = new SparseBooleanArray();
    public final SparseBooleanArray mUsersWithSeparateWorkChallenge = new SparseBooleanArray();
    public final SparseBooleanArray mUsersAllowingPrivateNotifications = new SparseBooleanArray();
    public final SparseBooleanArray mUsersAllowingNotifications = new SparseBooleanArray();
    public final SparseBooleanArray mUsersDpcAllowingNotifications = new SparseBooleanArray();
    public final SparseBooleanArray mUsersUsersAllowingNotifications = new SparseBooleanArray();
    public boolean mKeyguardAllowingNotifications = true;
    public final SparseBooleanArray mUsersDpcAllowingPrivateNotifications = new SparseBooleanArray();
    public final SparseBooleanArray mUsersUsersAllowingPrivateNotifications = new SparseBooleanArray();
    public final SparseBooleanArray mUsersInLockdownLatestResult = new SparseBooleanArray();
    public final SparseBooleanArray mShouldHideNotifsLatestResult = new SparseBooleanArray();
    public final List mListeners = new ArrayList();
    public int mState = 0;
    public final ListenerSet mNotifStateChangedListeners = new ListenerSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 extends BroadcastReceiver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ NotificationLockscreenUserManagerImpl this$0;

        public /* synthetic */ AnonymousClass1(NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl, int i) {
            this.$r8$classId = i;
            this.this$0 = notificationLockscreenUserManagerImpl;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) throws IntentSender.SendIntentException {
            boolean zUpdateDpcSettings = false;
            switch (this.$r8$classId) {
                case 0:
                    if ("android.app.action.KEYGUARD_PRIVATE_NOTIFICATIONS_CHANGED".equals(intent.getAction())) {
                        this.this$0.mKeyguardAllowingNotifications = intent.getBooleanExtra("android.app.extra.KM_PRIVATE_NOTIFS_ALLOWED", false);
                        if (this.this$0.mCurrentUserId == getSendingUserId() && this.this$0.updateLockscreenNotificationSetting()) {
                            this.this$0.notifyNotificationStateChanged();
                            break;
                        }
                    }
                    break;
                case 1:
                    if ("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED".equals(intent.getAction())) {
                        int sendingUserId = getSendingUserId();
                        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = this.this$0;
                        if (sendingUserId == -1) {
                            sendingUserId = notificationLockscreenUserManagerImpl.mCurrentUserId;
                            List aliveUsers = notificationLockscreenUserManagerImpl.mUserManager.getAliveUsers();
                            for (int size = aliveUsers.size() - 1; size >= 0; size--) {
                                zUpdateDpcSettings |= this.this$0.updateDpcSettings(((UserInfo) aliveUsers.get(size)).id);
                            }
                        } else {
                            zUpdateDpcSettings = notificationLockscreenUserManagerImpl.updateDpcSettings(sendingUserId);
                        }
                        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl2 = this.this$0;
                        if (notificationLockscreenUserManagerImpl2.mCurrentUserId == sendingUserId) {
                            zUpdateDpcSettings |= notificationLockscreenUserManagerImpl2.updateLockscreenNotificationSetting();
                        }
                        if (zUpdateDpcSettings) {
                            this.this$0.notifyNotificationStateChanged();
                            break;
                        }
                    }
                    break;
                default:
                    String action = intent.getAction();
                    if (Objects.equals(action, "android.intent.action.USER_REMOVED")) {
                        int intExtra = intent.getIntExtra("android.intent.extra.user_handle", -1);
                        if (intExtra != -1) {
                            Iterator it = this.this$0.mListeners.iterator();
                            while (it.hasNext()) {
                                ((NotificationLockscreenUserManager.UserChangedListener) it.next()).onUserRemoved(intExtra);
                            }
                        }
                        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl3 = this.this$0;
                        Uri uri = NotificationLockscreenUserManagerImpl.SHOW_LOCKSCREEN;
                        notificationLockscreenUserManagerImpl3.updateCurrentProfilesCache();
                        break;
                    } else {
                        boolean zEquals = Objects.equals(action, "android.intent.action.USER_ADDED");
                        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl4 = this.this$0;
                        if (zEquals) {
                            Uri uri2 = NotificationLockscreenUserManagerImpl.SHOW_LOCKSCREEN;
                            notificationLockscreenUserManagerImpl4.updateCurrentProfilesCache();
                            int intExtra2 = intent.getIntExtra("android.intent.extra.user_handle", -10000);
                            Executor executor = this.this$0.mBackgroundExecutor;
                            NotificationLockscreenUserManagerImpl$3$$ExternalSyntheticLambda0 notificationLockscreenUserManagerImpl$3$$ExternalSyntheticLambda0 = new NotificationLockscreenUserManagerImpl$3$$ExternalSyntheticLambda0();
                            notificationLockscreenUserManagerImpl$3$$ExternalSyntheticLambda0.f$0 = this;
                            notificationLockscreenUserManagerImpl$3$$ExternalSyntheticLambda0.f$1 = intExtra2;
                            VarHandle.storeStoreFence();
                            executor.execute(notificationLockscreenUserManagerImpl$3$$ExternalSyntheticLambda0);
                            break;
                        } else {
                            Uri uri3 = NotificationLockscreenUserManagerImpl.SHOW_LOCKSCREEN;
                            if (!Objects.equals(action, "android.intent.action.PROFILE_AVAILABLE") && !Objects.equals(action, "android.intent.action.PROFILE_UNAVAILABLE")) {
                                if (Objects.equals(action, "com.android.systemui.statusbar.work_challenge_unlocked_notification_action")) {
                                    IntentSender intentSender = (IntentSender) intent.getParcelableExtra("android.intent.extra.INTENT");
                                    String stringExtra = intent.getStringExtra("android.intent.extra.INDEX");
                                    if (intentSender != null) {
                                        try {
                                            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                                            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                                            this.this$0.mContext.startIntentSender(intentSender, null, 0, 0, 0, activityOptionsMakeBasic.toBundle());
                                        } catch (IntentSender.SendIntentException unused) {
                                        }
                                    }
                                    if (stringExtra != null) {
                                        this.this$0.mClickNotifier.onNotificationClick(stringExtra, ((NotificationVisibilityProvider) this.this$0.mVisibilityProviderLazy.get()).obtain(stringExtra, true));
                                        break;
                                    }
                                }
                            } else {
                                this.this$0.updateCurrentProfilesCache();
                                break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    public NotificationLockscreenUserManagerImpl(Context context, BroadcastDispatcher broadcastDispatcher, DevicePolicyManager devicePolicyManager, UserManager userManager, UserTracker userTracker, Lazy lazy, Lazy lazy2, NotificationClickNotifier notificationClickNotifier, Lazy lazy3, KeyguardManager keyguardManager, StatusBarStateController statusBarStateController, Executor executor, Executor executor2, DeviceProvisionedController deviceProvisionedController, KeyguardStateController keyguardStateController, SecureSettings secureSettings, DumpManager dumpManager, LockPatternUtils lockPatternUtils, FeatureFlagsClassic featureFlagsClassic, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, CoroutineScope coroutineScope) {
        ArrayList arrayList = new ArrayList();
        this.mLockScreenUris = arrayList;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, 0);
        this.mKeyguardReceiver = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(this, 1);
        this.mAllUsersReceiver = anonymousClass12;
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(this, 2);
        this.mBaseBroadcastReceiver = anonymousClass13;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass4;
        this.mCurrentProfiles = new SparseArray();
        this.mCurrentManagedProfiles = new SparseArray();
        this.mLastLockTime = new AtomicLong(-1L);
        this.mLocked = new AtomicBoolean(true);
        this.mLastWifiConnectionTime = new AtomicLong(-1L);
        this.mConnectedToWifi = new AtomicBoolean(false);
        this.mRedactOtpOnWifi = new AtomicBoolean(true);
        this.mOtpRedactionRequiredLockTimeMs = new AtomicLong(DEFAULT_LOCK_TIME_FOR_SENSITIVE_REDACTION_MS);
        this.mCurrentUserId = 0;
        this.mContext = context;
        this.mMainExecutor = executor;
        this.mBackgroundExecutor = executor2;
        this.mDevicePolicyManager = devicePolicyManager;
        this.mUserManager = userManager;
        this.mCurrentUserId = userTracker.getUserId();
        this.mVisibilityProviderLazy = lazy;
        this.mCommonNotifCollectionLazy = lazy2;
        this.mClickNotifier = notificationClickNotifier;
        statusBarStateController.addCallback(this);
        this.mLockPatternUtils = lockPatternUtils;
        this.mKeyguardManager = keyguardManager;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mSecureSettings = secureSettings;
        this.mKeyguardStateController = keyguardStateController;
        Uri uri = SHOW_LOCKSCREEN;
        arrayList.add(uri);
        Uri uri2 = SHOW_PRIVATE_LOCKSCREEN;
        arrayList.add(uri2);
        Uri uri3 = REDACT_OTP_ON_WIFI;
        arrayList.add(uri3);
        Uri uri4 = OTP_REDACTION_LOCK_TIME;
        arrayList.add(uri4);
        this.mNotificationLockscreenUserManagerEx = lazy5;
        ((OplusNotificationLockscreenUserManagerEx) lazy5.get()).init(this);
        dumpManager.registerDumpable(this);
        this.mLockscreenSettingsObserver = new AnonymousClass5(this, executor2, 0);
        new AnonymousClass5(this, executor, 1);
        context.getContentResolver().registerContentObserver(uri, false, this.mLockscreenSettingsObserver, -1);
        context.getContentResolver().registerContentObserver(uri2, true, this.mLockscreenSettingsObserver, -1);
        secureSettings.registerContentObserverAsync(uri3, (ContentObserver) this.mLockscreenSettingsObserver);
        secureSettings.registerContentObserverAsync(uri4, (ContentObserver) this.mLockscreenSettingsObserver);
        IntentFilter intentFilter = new IntentFilter("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED");
        UserHandle userHandle = UserHandle.ALL;
        broadcastDispatcher.registerReceiver(anonymousClass12, intentFilter, executor2, userHandle);
        broadcastDispatcher.registerReceiver(anonymousClass1, new IntentFilter("android.app.action.KEYGUARD_PRIVATE_NOTIFICATIONS_CHANGED"), executor2, userHandle);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.USER_ADDED");
        intentFilter2.addAction("android.intent.action.USER_REMOVED");
        intentFilter2.addAction("android.intent.action.USER_UNLOCKED");
        intentFilter2.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
        intentFilter2.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
        intentFilter2.addAction("android.intent.action.PROFILE_AVAILABLE");
        intentFilter2.addAction("android.intent.action.PROFILE_UNAVAILABLE");
        broadcastDispatcher.registerReceiver(anonymousClass13, intentFilter2, null, userHandle);
        IntentFilter intentFilter3 = new IntentFilter();
        intentFilter3.addAction("com.android.systemui.statusbar.work_challenge_unlocked_notification_action");
        context.registerReceiver(anonymousClass13, intentFilter3, "com.android.systemui.permission.SELF", null, 2);
        userTracker.addCallback(anonymousClass4, executor);
        this.mCurrentUserId = userTracker.getUserId();
        updateCurrentProfilesCache();
        NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5 notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5 = new NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5(0);
        notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor2.execute(notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5);
        if (coroutineScope != null) {
            NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda0 notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda0 = new NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda0();
            notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda0.f$0 = this;
            notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda0.f$1 = coroutineScope;
            notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda0.f$2 = lazy6;
            notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda0.f$3 = lazy7;
            VarHandle.storeStoreFence();
            executor.execute(notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda0);
        }
    }

    public final void addUserChangedListener(NotificationLockscreenUserManager.UserChangedListener userChangedListener) {
        this.mListeners.add(userChangedListener);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("NotificationLockscreenUserManager state:");
        printWriter.print("  mCurrentUserId=");
        printWriter.println(this.mCurrentUserId);
        printWriter.print("  mShowLockscreenNotifications=");
        printWriter.println(this.mShowLockscreenNotifications);
        printWriter.print("  mCurrentProfiles=");
        synchronized (this.mLock) {
            try {
                for (int size = this.mCurrentProfiles.size() - 1; size >= 0; size += -1) {
                    printWriter.print("" + ((UserInfo) this.mCurrentProfiles.valueAt(size)).id + " ");
                }
            } finally {
            }
        }
        printWriter.println();
        printWriter.print("  mCurrentManagedProfiles=");
        synchronized (this.mLock) {
            try {
                for (int size2 = this.mCurrentManagedProfiles.size() - 1; size2 >= 0; size2 += -1) {
                    printWriter.print("" + ((UserInfo) this.mCurrentManagedProfiles.valueAt(size2)).id + " ");
                }
            } finally {
            }
        }
        printWriter.println();
        printWriter.print("  mLockscreenPublicMode=");
        printWriter.println(this.mLockscreenPublicMode);
        printWriter.print("  mUsersWithSeparateWorkChallenge=");
        printWriter.println(this.mUsersWithSeparateWorkChallenge);
        printWriter.print("  mUsersAllowingPrivateNotifications=");
        printWriter.println(this.mUsersAllowingPrivateNotifications);
        printWriter.print("  mUsersAllowingNotifications=");
        printWriter.println(this.mUsersAllowingNotifications);
        printWriter.print("  mUsersInLockdownLatestResult=");
        printWriter.println(this.mUsersInLockdownLatestResult);
        printWriter.print("  mShouldHideNotifsLatestResult=");
        printWriter.println(this.mShouldHideNotifsLatestResult);
        printWriter.print("  mUsersDpcAllowingNotifications=");
        printWriter.println(this.mUsersDpcAllowingNotifications);
        printWriter.print("  mUsersUsersAllowingNotifications=");
        printWriter.println(this.mUsersUsersAllowingNotifications);
        printWriter.print("  mKeyguardAllowingNotifications=");
        printWriter.println(this.mKeyguardAllowingNotifications);
        printWriter.print("  mUsersDpcAllowingPrivateNotifications=");
        printWriter.println(this.mUsersDpcAllowingPrivateNotifications);
        printWriter.print("  mUsersUsersAllowingPrivateNotifications=");
        printWriter.println(this.mUsersUsersAllowingPrivateNotifications);
    }

    @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager
    public SparseArray<UserInfo> getCurrentProfiles() {
        return this.mCurrentProfiles;
    }

    @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager
    public int getCurrentUserId() {
        return this.mCurrentUserId;
    }

    public final int getRedactionType(NotificationEntry notificationEntry) {
        int i;
        boolean z;
        Lazy lazy = this.mNotificationLockscreenUserManagerEx;
        OplusNotificationLockscreenUserManagerEx oplusNotificationLockscreenUserManagerEx = (OplusNotificationLockscreenUserManagerEx) lazy.get();
        oplusNotificationLockscreenUserManagerEx.getClass();
        if (oplusNotificationLockscreenUserManagerEx instanceof OplusNotificationLockscreenUserManagerExImpl) {
            return ((OplusNotificationLockscreenUserManagerEx) lazy.get()).needsRedaction(notificationEntry, this.mCurrentUserId, this.mCurrentManagedProfiles) ? 1 : 0;
        }
        int userId = notificationEntry.getSbn().getUserId();
        boolean z2 = ((this.mCurrentManagedProfiles.contains(userId) || userAllowsPrivateNotificationsInPublic(this.mCurrentUserId)) && userAllowsPrivateNotificationsInPublic(userId)) ? false : true;
        boolean z3 = notificationEntry.getSbn().getNotification().visibility == 0;
        String key = notificationEntry.getSbn().getKey();
        Lazy lazy2 = this.mCommonNotifCollectionLazy;
        if (lazy2.get() == null) {
            Log.wtf("LockscreenUserManager", "mEntryManager was null!", new Throwable());
            return 1;
        }
        NotificationEntry entry = ((CommonNotifCollection) lazy2.get()).getEntry(key);
        if (entry != null && entry.getRanking().getChannel() != null && entry.getRanking().getChannel().getLockscreenVisibility() == 0) {
            return 1;
        }
        if ((z3 && z2) || !this.mKeyguardAllowingNotifications) {
            return 1;
        }
        if (notificationEntry.getRanking() == null || !notificationEntry.getRanking().hasSensitiveContent()) {
            i = 0;
            z = false;
        } else {
            long when = notificationEntry.getSbn().getNotification().getWhen();
            long jMin = Math.min(notificationEntry.getSbn().getNotification().getWhen(), System.currentTimeMillis() - (SystemClock.elapsedRealtime() - notificationEntry.getCreationTime()));
            boolean z4 = this.mLocked.get();
            long j = this.mLastLockTime.get();
            boolean z5 = this.mConnectedToWifi.get();
            long j2 = this.mLastWifiConnectionTime.get();
            if (this.mRedactOtpOnWifi.get()) {
                z = z4;
            } else {
                z = z5 ? false : z4;
                if (jMin < j2) {
                    z = false;
                }
            }
            if (jMin < this.mOtpRedactionRequiredLockTimeMs.get() + j) {
                z = false;
            }
            i = 0;
            int iMin = (int) Math.min(2147483647L, Math.max(-2147483648L, when - jMin));
            int iMin2 = (int) Math.min(2147483647L, Math.max(-2147483648L, j - jMin));
            int iMin3 = (int) Math.min(2147483647L, Math.max(-2147483648L, j2 - jMin));
            StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
            builderNewBuilder.setAtomId(1032);
            builderNewBuilder.writeBoolean(z);
            builderNewBuilder.writeInt(iMin);
            builderNewBuilder.writeBoolean(z4);
            builderNewBuilder.writeInt(iMin2);
            builderNewBuilder.writeBoolean(z5);
            builderNewBuilder.writeInt(iMin3);
            builderNewBuilder.usePooledBuffer();
            StatsLog.write(builderNewBuilder.build());
        }
        if (z) {
            return 2;
        }
        return i;
    }

    public final boolean isAnyProfilePublicMode() {
        synchronized (this.mLock) {
            try {
                for (int size = this.mCurrentProfiles.size() - 1; size >= 0; size--) {
                    if (isLockscreenPublicMode(((UserInfo) this.mCurrentProfiles.valueAt(size)).id)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isCurrentProfile(int i) {
        boolean z;
        synchronized (this.mLock) {
            if (i != -1) {
                try {
                    z = this.mCurrentProfiles.get(i) != null;
                } finally {
                }
            }
        }
        return z;
    }

    public final boolean isLockscreenPublicMode(int i) {
        SparseBooleanArray sparseBooleanArray = this.mLockscreenPublicMode;
        return i == -1 ? sparseBooleanArray.get(this.mCurrentUserId, false) : sparseBooleanArray.get(i, false);
    }

    public final void notifyNotificationStateChanged() {
        boolean zIsCurrentThread = Looper.getMainLooper().isCurrentThread();
        ListenerSet listenerSet = this.mNotifStateChangedListeners;
        if (zIsCurrentThread) {
            Iterator<Object> it = listenerSet.iterator();
            while (it.hasNext()) {
                ((NotificationLockscreenUserManager.NotificationStateChangedListener) it.next()).onNotificationStateChanged();
            }
            return;
        }
        Iterator<Object> it2 = listenerSet.iterator();
        while (it2.hasNext()) {
            NotificationLockscreenUserManager.NotificationStateChangedListener notificationStateChangedListener = (NotificationLockscreenUserManager.NotificationStateChangedListener) it2.next();
            Executor executor = this.mMainExecutor;
            Objects.requireNonNull(notificationStateChangedListener);
            NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5 notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5 = new NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5(2);
            notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5.f$0 = notificationStateChangedListener;
            VarHandle.storeStoreFence();
            executor.execute(notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        this.mState = i;
        updatePublicMode();
    }

    public void setLockscreenPublicMode(boolean z, int i) {
        this.mLockscreenPublicMode.put(i, z);
    }

    public void setShowLockscreenNotifications(boolean z) {
        this.mShowLockscreenNotifications = z;
    }

    @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager
    public void setUpWithPresenter(NotificationPresenter notificationPresenter) {
        this.mPresenter = notificationPresenter;
    }

    public final void updateCurrentProfilesCache() {
        synchronized (this.mLock) {
            try {
                this.mCurrentProfiles.clear();
                this.mCurrentManagedProfiles.clear();
                UserManager userManager = this.mUserManager;
                if (userManager != null) {
                    for (UserInfo userInfo : userManager.getProfiles(this.mCurrentUserId)) {
                        this.mCurrentProfiles.put(userInfo.id, userInfo);
                        if ("android.os.usertype.profile.MANAGED".equals(userInfo.userType)) {
                            this.mCurrentManagedProfiles.put(userInfo.id, userInfo);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Executor executor = this.mMainExecutor;
        NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5 notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5 = new NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5(1);
        notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5);
    }

    public final boolean updateDpcSettings(int i) {
        boolean z = this.mUsersDpcAllowingNotifications.get(i);
        boolean z2 = this.mUsersDpcAllowingPrivateNotifications.get(i);
        int keyguardDisabledFeatures = this.mDevicePolicyManager.getKeyguardDisabledFeatures(null, i);
        boolean z3 = (keyguardDisabledFeatures & 4) == 0;
        boolean z4 = (keyguardDisabledFeatures & 8) == 0;
        this.mUsersDpcAllowingNotifications.put(i, z3);
        this.mUsersDpcAllowingPrivateNotifications.put(i, z4);
        return (z == z3 && z2 == z4) ? false : true;
    }

    public final boolean updateLockscreenNotificationSetting() {
        Lazy lazy = this.mNotificationLockscreenUserManagerEx;
        OplusNotificationLockscreenUserManagerEx oplusNotificationLockscreenUserManagerEx = (OplusNotificationLockscreenUserManagerEx) lazy.get();
        oplusNotificationLockscreenUserManagerEx.getClass();
        if (oplusNotificationLockscreenUserManagerEx instanceof OplusNotificationLockscreenUserManagerExImpl) {
            return ((OplusNotificationLockscreenUserManagerEx) lazy.get()).updateLockscreenNotificationSetting(this.mCurrentUserId);
        }
        boolean z = this.mUsersUsersAllowingNotifications.get(this.mCurrentUserId);
        boolean z2 = this.mUsersDpcAllowingNotifications.get(this.mCurrentUserId, true);
        boolean z3 = this.mShowLockscreenNotifications;
        setShowLockscreenNotifications(z && z2);
        return z3 != this.mShowLockscreenNotifications;
    }

    public final void updatePublicMode() {
        int i = this.mState;
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        boolean z = i != 0 || ((KeyguardStateControllerImpl) keyguardStateController).mShowing;
        boolean z2 = z && ((KeyguardStateControllerImpl) keyguardStateController).mSecure;
        SparseArray<UserInfo> currentProfiles = getCurrentProfiles();
        SparseBooleanArray sparseBooleanArrayClone = this.mLockscreenPublicMode.clone();
        SparseBooleanArray sparseBooleanArrayClone2 = this.mUsersWithSeparateWorkChallenge.clone();
        this.mUsersWithSeparateWorkChallenge.clear();
        for (int size = currentProfiles.size() - 1; size >= 0; size--) {
            int i2 = currentProfiles.valueAt(size).id;
            NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda1 notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda1 = new NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda1();
            notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda1.f$0 = this;
            notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda1.f$1 = i2;
            VarHandle.storeStoreFence();
            boolean zBooleanValue = ((Boolean) DejankUtils.whitelistIpcs(notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda1)).booleanValue();
            setLockscreenPublicMode((z2 || i2 == getCurrentUserId() || !zBooleanValue || !this.mLockPatternUtils.isSecure(i2)) ? z2 : z || this.mKeyguardManager.isDeviceLocked(i2), i2);
            this.mUsersWithSeparateWorkChallenge.put(i2, zBooleanValue);
        }
        if (this.mLockscreenPublicMode.equals(sparseBooleanArrayClone) && this.mUsersWithSeparateWorkChallenge.equals(sparseBooleanArrayClone2)) {
            return;
        }
        notifyNotificationStateChanged();
    }

    public final boolean userAllowsNotificationsInPublic(int i) {
        if (i == -1 || this.mCurrentManagedProfiles.contains(i)) {
            i = this.mCurrentUserId;
        }
        if (this.mUsersUsersAllowingNotifications.indexOfKey(i) < 0) {
            Log.wtf("LockscreenUserManager", "Asking for show notifs setting too early", new Throwable());
            this.mUsersUsersAllowingNotifications.get(i);
            this.mUsersUsersAllowingNotifications.put(i, this.mSecureSettings.getIntForUser("lock_screen_show_notifications", 1, i) != 0);
        }
        if (this.mUsersDpcAllowingNotifications.indexOfKey(i) < 0) {
            Log.wtf("LockscreenUserManager", "Asking for show notifs dpm override too early", new Throwable());
            updateDpcSettings(i);
        }
        return this.mUsersUsersAllowingNotifications.get(i) && this.mUsersDpcAllowingNotifications.get(i);
    }

    public final boolean userAllowsPrivateNotificationsInPublic(int i) {
        if (i == -1) {
            i = this.mCurrentUserId;
        }
        if (this.mUsersUsersAllowingPrivateNotifications.indexOfKey(i) < 0) {
            Log.i("LockscreenUserManager", "Asking for redact notifs setting too early", new Throwable());
            return false;
        }
        if (this.mUsersDpcAllowingPrivateNotifications.indexOfKey(i) >= 0) {
            return this.mUsersUsersAllowingPrivateNotifications.get(i) && this.mUsersDpcAllowingPrivateNotifications.get(i) && this.mKeyguardAllowingNotifications;
        }
        Log.i("LockscreenUserManager", "Asking for redact notifs dpm override too early", new Throwable());
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass4 implements UserTracker.Callback {
        public /* synthetic */ NotificationLockscreenUserManagerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanged(int i, Context context) {
            super.onUserChanged(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanging(int i, Context context) {
            NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = this.this$0;
            notificationLockscreenUserManagerImpl.mCurrentUserId = i;
            notificationLockscreenUserManagerImpl.updateCurrentProfilesCache();
            notificationLockscreenUserManagerImpl.updateLockscreenNotificationSetting();
            notificationLockscreenUserManagerImpl.updatePublicMode();
            NotificationPresenter notificationPresenter = notificationLockscreenUserManagerImpl.mPresenter;
            if (notificationPresenter != null) {
                StatusBarNotificationPresenter statusBarNotificationPresenter = (StatusBarNotificationPresenter) notificationPresenter;
                statusBarNotificationPresenter.mHeadsUpManager.setUser(notificationLockscreenUserManagerImpl.mCurrentUserId);
                statusBarNotificationPresenter.mCommandQueue.animateCollapsePanels();
                statusBarNotificationPresenter.mMediaManager.clearCurrentMediaNotification();
            } else {
                Log.w("LockscreenUserManager", "user switch before setup with presenter", new Exception());
            }
            Iterator it = notificationLockscreenUserManagerImpl.mListeners.iterator();
            while (it.hasNext()) {
                ((NotificationLockscreenUserManager.UserChangedListener) it.next()).onUserChanged(notificationLockscreenUserManagerImpl.mCurrentUserId);
            }
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass5 extends ExecutorContentObserver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ NotificationLockscreenUserManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass5(NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl, Executor executor, int i) {
            super(executor);
            this.$r8$classId = i;
            this.this$0 = notificationLockscreenUserManagerImpl;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onChange(boolean r10, java.util.Collection r11, int r12, android.os.UserHandle r13) {
            /*
                r9 = this;
                int r0 = r9.$r8$classId
                switch(r0) {
                    case 0: goto L9;
                    default: goto L5;
                }
            L5:
                super/*android.database.ContentObserver*/.onChange(r10, r11, r12, r13)
                return
            L9:
                java.util.Iterator r10 = r11.iterator()
                r11 = 0
                r12 = r11
            Lf:
                boolean r0 = r10.hasNext()
                if (r0 == 0) goto Lcc
                java.lang.Object r0 = r10.next()
                android.net.Uri r0 = (android.net.Uri) r0
                android.net.Uri r1 = com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl.SHOW_LOCKSCREEN
                boolean r1 = r1.equals(r0)
                r2 = 1
                if (r1 == 0) goto L48
                com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r0 = r9.this$0
                int r1 = r13.getIdentifier()
                android.util.SparseBooleanArray r3 = r0.mUsersUsersAllowingNotifications
                boolean r3 = r3.get(r1)
                com.android.systemui.util.settings.SecureSettings r4 = r0.mSecureSettings
                java.lang.String r5 = "lock_screen_show_notifications"
                int r4 = r4.getIntForUser(r5, r2, r1)
                if (r4 == 0) goto L3c
                r4 = r2
                goto L3d
            L3c:
                r4 = r11
            L3d:
                android.util.SparseBooleanArray r0 = r0.mUsersUsersAllowingNotifications
                r0.put(r1, r4)
                if (r4 == r3) goto L45
                goto L46
            L45:
                r2 = r11
            L46:
                r12 = r12 | r2
                goto Lf
            L48:
                android.net.Uri r1 = com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl.SHOW_PRIVATE_LOCKSCREEN
                boolean r1 = r1.equals(r0)
                if (r1 == 0) goto L71
                com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r0 = r9.this$0
                int r1 = r13.getIdentifier()
                android.util.SparseBooleanArray r3 = r0.mUsersUsersAllowingPrivateNotifications
                boolean r3 = r3.get(r1)
                com.android.systemui.util.settings.SecureSettings r4 = r0.mSecureSettings
                java.lang.String r5 = "lock_screen_allow_private_notifications"
                int r4 = r4.getIntForUser(r5, r11, r1)
                if (r4 == 0) goto L68
                r4 = r2
                goto L69
            L68:
                r4 = r11
            L69:
                android.util.SparseBooleanArray r0 = r0.mUsersUsersAllowingPrivateNotifications
                r0.put(r1, r4)
                if (r4 == r3) goto L45
                goto L46
            L71:
                android.net.Uri r1 = com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl.REDACT_OTP_ON_WIFI
                boolean r1 = r1.equals(r0)
                if (r1 == 0) goto L9f
                com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r0 = r9.this$0
                java.util.concurrent.atomic.AtomicBoolean r1 = r0.mRedactOtpOnWifi
                boolean r1 = r1.get()
                com.android.systemui.util.settings.SecureSettings r3 = r0.mSecureSettings
                android.os.UserHandle r4 = android.os.Process.myUserHandle()
                int r4 = r4.getIdentifier()
                java.lang.String r5 = "redact_otp_on_wifi"
                int r3 = r3.getIntForUser(r5, r11, r4)
                if (r3 == 0) goto L96
                r3 = r2
                goto L97
            L96:
                r3 = r11
            L97:
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.mRedactOtpOnWifi
                r0.set(r3)
                if (r1 == r3) goto L45
                goto L46
            L9f:
                android.net.Uri r1 = com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl.OTP_REDACTION_LOCK_TIME
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto Lf
                com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r0 = r9.this$0
                java.util.concurrent.atomic.AtomicLong r1 = r0.mOtpRedactionRequiredLockTimeMs
                long r3 = r1.get()
                com.android.systemui.util.settings.SecureSettings r1 = r0.mSecureSettings
                long r5 = com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl.DEFAULT_LOCK_TIME_FOR_SENSITIVE_REDACTION_MS
                android.os.UserHandle r7 = android.os.Process.myUserHandle()
                int r7 = r7.getIdentifier()
                java.lang.String r8 = "otp_redaction_lock_time"
                long r5 = r1.getLongForUser(r8, r5, r7)
                java.util.concurrent.atomic.AtomicLong r0 = r0.mOtpRedactionRequiredLockTimeMs
                r0.set(r5)
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 == 0) goto L45
                goto L46
            Lcc:
                com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r10 = r9.this$0
                int r10 = r10.mCurrentUserId
                int r11 = r13.getIdentifier()
                if (r10 != r11) goto Ldd
                com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r10 = r9.this$0
                boolean r10 = r10.updateLockscreenNotificationSetting()
                r12 = r12 | r10
            Ldd:
                if (r12 == 0) goto Le4
                com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r9 = r9.this$0
                r9.notifyNotificationStateChanged()
            Le4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl.AnonymousClass5.onChange(boolean, java.util.Collection, int, android.os.UserHandle):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onChange(boolean z, Collection collection, int i) {
            switch (this.$r8$classId) {
                case 0:
                    List users = this.this$0.mUserManager.getUsers();
                    for (int size = users.size() - 1; size >= 0; size--) {
                        onChange(z, collection, i, ((UserInfo) users.get(size)).getUserHandle());
                    }
                    break;
                default:
                    super/*android.database.ContentObserver*/.onChange(z, collection, i);
                    break;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onChange(boolean z) {
            switch (this.$r8$classId) {
                case 1:
                    this.this$0.updateLockscreenNotificationSetting();
                    ((DeviceProvisionedControllerImpl) this.this$0.mDeviceProvisionedController).isDeviceProvisioned();
                    break;
                default:
                    super/*android.database.ContentObserver*/.onChange(z);
                    break;
            }
        }
    }
}
