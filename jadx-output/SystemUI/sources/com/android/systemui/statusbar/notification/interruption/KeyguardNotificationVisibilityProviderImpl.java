package com.android.systemui.statusbar.notification.interruption;

import android.app.NotificationChannel;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.qs.OplusNoDisturbListener;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardNotificationVisibilityProviderImpl implements CoreStartable, KeyguardNotificationVisibilityProvider {
    private final GlobalSettings globalSettings;
    private final Handler handler;
    public boolean hideSilentNotificationsOnLockscreen;
    private final HighPriorityProvider highPriorityProvider;
    public Lazy keyguardNotificationVisibilityProviderEx;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final KeyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    private final NotificationLockscreenUserManager lockscreenUserManager;
    private final ListenerSet onStateChangedListeners = new ListenerSet();
    private final Lazy secureLockDeviceInteractor;
    private final SecureSettings secureSettings;
    private final Uri showSilentNotifsUri;
    private final SysuiStatusBarStateController statusBarStateController;
    private final UserTracker userTracker;
    private final KeyguardNotificationVisibilityProviderImpl$userTrackerCallback$1 userTrackerCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProviderImpl$start$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ KeyguardNotificationVisibilityProviderImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged(this.this$0, "onKeyguardShowingChanged");
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onUnlockedChanged() {
            KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged(this.this$0, "onUnlockedChanged");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProviderImpl$start$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardNotificationVisibilityProviderImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged(this.this$0, "onStatusBarStateChanged");
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onUpcomingStateChanged(int i) {
            KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged(this.this$0, "onStatusBarUpcomingStateChanged");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProviderImpl$start$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged((KeyguardNotificationVisibilityProviderImpl) this.receiver, (String) obj);
            return Unit.INSTANCE;
        }
    }

    public KeyguardNotificationVisibilityProviderImpl(Handler handler, KeyguardStateController keyguardStateController, NotificationLockscreenUserManager notificationLockscreenUserManager, KeyguardUpdateMonitor keyguardUpdateMonitor, HighPriorityProvider highPriorityProvider, SysuiStatusBarStateController sysuiStatusBarStateController, UserTracker userTracker, SecureSettings secureSettings, GlobalSettings globalSettings, Lazy lazy) {
        this.handler = handler;
        this.keyguardStateController = keyguardStateController;
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.highPriorityProvider = highPriorityProvider;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.userTracker = userTracker;
        this.secureSettings = secureSettings;
        this.globalSettings = globalSettings;
        this.secureLockDeviceInteractor = lazy;
        this.showSilentNotifsUri = secureSettings.getUriFor("lock_screen_show_silent_notifications");
        KeyguardNotificationVisibilityProviderImpl$userTrackerCallback$1 keyguardNotificationVisibilityProviderImpl$userTrackerCallback$1 = new KeyguardNotificationVisibilityProviderImpl$userTrackerCallback$1();
        keyguardNotificationVisibilityProviderImpl$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = keyguardNotificationVisibilityProviderImpl$userTrackerCallback$1;
        KeyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1 keyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1 = new KeyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1();
        keyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = keyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1;
    }

    public static final void access$notifyStateChanged(KeyguardNotificationVisibilityProviderImpl keyguardNotificationVisibilityProviderImpl, String str) {
        Iterator<E> it = keyguardNotificationVisibilityProviderImpl.onStateChangedListeners.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(str);
        }
    }

    public static final boolean userSettingsDisallowNotification$disallowForUser(KeyguardNotificationVisibilityProviderImpl keyguardNotificationVisibilityProviderImpl, NotificationEntry notificationEntry, int i) {
        if (keyguardNotificationVisibilityProviderImpl.keyguardUpdateMonitor.isUserInLockdown(i)) {
            return true;
        }
        if (!((NotificationLockscreenUserManagerImpl) keyguardNotificationVisibilityProviderImpl.lockscreenUserManager).isLockscreenPublicMode(i)) {
            return false;
        }
        if (((OplusKeyguardNotificationVisibilityProviderEx) keyguardNotificationVisibilityProviderImpl.getKeyguardNotificationVisibilityProviderEx().get()).isRankingVisibilityOverrideSecret(notificationEntry)) {
            return true;
        }
        NotificationChannel channel = notificationEntry.getRanking().getChannel();
        return (channel != null && channel.getLockscreenVisibility() == -1) || !((NotificationLockscreenUserManagerImpl) keyguardNotificationVisibilityProviderImpl.lockscreenUserManager).userAllowsNotificationsInPublic(i);
    }

    @Override // com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProvider
    public void addOnStateChangedListener(Consumer<String> consumer) {
        this.onStateChangedListeners.addIfAbsent(consumer);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isLockedOrLocking", Boolean.valueOf(isLockedOrLocking()));
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "keyguardStateController.isShowing", Boolean.valueOf(((KeyguardStateControllerImpl) this.keyguardStateController).mShowing));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "statusBarStateController.currentOrUpcomingState", Integer.valueOf(this.statusBarStateController.getCurrentOrUpcomingState()));
            indentingPrintWriterAsIndenting.decreaseIndent();
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "hideSilentNotificationsOnLockscreen", Boolean.valueOf(this.hideSilentNotificationsOnLockscreen));
        } catch (Throwable th) {
            indentingPrintWriterAsIndenting.decreaseIndent();
            throw th;
        }
    }

    public final Lazy getKeyguardNotificationVisibilityProviderEx() {
        Lazy lazy = this.keyguardNotificationVisibilityProviderEx;
        if (lazy != null) {
            return lazy;
        }
        return null;
    }

    public final boolean isLockedOrLocking() {
        return ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing || this.statusBarStateController.getCurrentOrUpcomingState() == 1;
    }

    public final void readShowSilentNotificationSetting() {
        this.hideSilentNotificationsOnLockscreen = !this.secureSettings.getBoolForUser("lock_screen_show_silent_notifications", false, -2);
    }

    @Override // com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProvider
    public void removeOnStateChangedListener(Consumer<String> consumer) {
        this.onStateChangedListeners.remove(consumer);
    }

    public final void setKeyguardNotificationVisibilityProviderEx(Lazy lazy) {
        this.keyguardNotificationVisibilityProviderEx = lazy;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProvider
    public boolean shouldHideNotification(NotificationEntry notificationEntry) {
        ListEntry listEntryAsListEntry;
        NotificationEntry representativeEntry;
        if (isLockedOrLocking()) {
            if (!((OplusKeyguardNotificationVisibilityProviderEx) getKeyguardNotificationVisibilityProviderEx().get()).shouldForceHideNotification(notificationEntry)) {
                if (!((OplusKeyguardNotificationVisibilityProviderEx) getKeyguardNotificationVisibilityProviderEx().get()).shouldTryForceShowNotification(notificationEntry)) {
                    if (!((OplusKeyguardNotificationVisibilityProviderEx) getKeyguardNotificationVisibilityProviderEx().get()).shouldHideNotification(notificationEntry) && ((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).mShowLockscreenNotifications && !((Boolean) ((SecureLockDeviceInteractor) this.secureLockDeviceInteractor.get()).isSecureLockDeviceEnabled().getValue()).booleanValue()) {
                        int currentUserId = this.lockscreenUserManager.getCurrentUserId();
                        int identifier = notificationEntry.getSbn().getUser().getIdentifier();
                        if (!(userSettingsDisallowNotification$disallowForUser(this, notificationEntry, currentUserId) ? true : (identifier == -1 || identifier == currentUserId) ? false : userSettingsDisallowNotification$disallowForUser(this, notificationEntry, identifier)) && notificationEntry.getSbn().getNotification().visibility != -1 && (((OplusKeyguardNotificationVisibilityProviderEx) getKeyguardNotificationVisibilityProviderEx().get()).shouldShowSilentNotification() || this.highPriorityProvider.isHighPriority(notificationEntry, false) || (((listEntryAsListEntry = notificationEntry.asListEntry()) == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null || !representativeEntry.mRanking.isAmbient()) && (NotificationUtilsKt.isWechatCallingNotification(notificationEntry) || (!this.hideSilentNotificationsOnLockscreen && !((OplusKeyguardNotificationVisibilityProviderEx) getKeyguardNotificationVisibilityProviderEx().get()).shouldHideSilentNotification(notificationEntry)))))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        readShowSilentNotificationSetting();
        KeyguardStateController keyguardStateController = this.keyguardStateController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass1);
        this.keyguardUpdateMonitor.registerCallback(this.keyguardUpdateMonitorCallback);
        final Handler handler = this.handler;
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProviderImpl$start$settingsObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                if (Intrinsics.areEqual(uri, this.this$0.showSilentNotifsUri)) {
                    this.this$0.readShowSilentNotificationSetting();
                }
                if (this.this$0.isLockedOrLocking()) {
                    KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged(this.this$0, "Settings " + uri + " changed");
                }
            }
        };
        this.secureSettings.registerContentObserverForUserSync("lock_screen_show_notifications", contentObserver, -1);
        this.secureSettings.registerContentObserverForUserSync("lock_screen_allow_private_notifications", true, contentObserver, -1);
        this.globalSettings.registerContentObserverSync(OplusNoDisturbListener.ZEN_MODE_SETTING, contentObserver);
        this.secureSettings.registerContentObserverForUserSync("lock_screen_show_silent_notifications", contentObserver, -1);
        SysuiStatusBarStateController sysuiStatusBarStateController = this.statusBarStateController;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        sysuiStatusBarStateController.addCallback(anonymousClass2);
        this.userTracker.addCallback(this.userTrackerCallback, new HandlerExecutor(this.handler));
        ((OplusKeyguardNotificationVisibilityProviderEx) getKeyguardNotificationVisibilityProviderEx().get()).onStartEx(new AnonymousClass3(1, this, KeyguardNotificationVisibilityProviderImpl.class, "notifyStateChanged", "notifyStateChanged(Ljava/lang/String;)V", 0));
    }
}
