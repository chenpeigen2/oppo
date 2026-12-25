package com.android.systemui.statusbar.notification.headsup;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Region;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.EventLog;
import android.util.Log;
import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.SystemBarUtils;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflateDelayStrategy;
import com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener;
import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository;
import com.android.systemui.statusbar.notification.data.repository.HeadsUpRowRepository;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.ShadeTouchableRegionManager;
import com.android.systemui.statusbar.phone.ShadeTouchableRegionManager$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.notification.headsup.OplusHeadsUpManagerEx;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class HeadsUpManagerImpl implements HeadsUpManager, HeadsUpRepository, OnHeadsUpChangedListener {

    @VisibleForTesting
    static final String REASON_ON_EXPANDING_FINISHED = "onExpandingFinished";

    @VisibleForTesting
    static final String REASON_REORDER_ALLOWED = "mOnReorderingAllowedListener";
    public final AccessibilityManagerWrapper mAccessibilityMgr;
    public AnimationStateHandler mAnimationStateHandler;
    public final int mAutoDismissTime;
    public final AvalancheController mAvalancheController;
    public final KeyguardBypassController mBypassController;
    public final Context mContext;

    @VisibleForTesting
    final HashSet<NotificationEntry> mEntriesToRemoveAfterExpand;

    @VisibleForTesting
    final ArraySet<NotificationEntry> mEntriesToRemoveWhenReorderingAllowed;
    public final DelayableExecutor mExecutor;
    public final Lazy mExt;
    public final int mExtensionTime;
    public boolean mHasPinnedNotification;
    public final MutableStateFlow mHeadsUpAnimatingAway;
    public int mHeadsUpInset;
    public boolean mIsShadeOrQsExpanded;
    public final HeadsUpManagerLogger mLogger;
    public final int mMinimumDisplayTimeDefault;
    public final int mMinimumDisplayTimeForUserInitiated;

    @VisibleForTesting
    final OnReorderingAllowedListener mOnReorderingAllowedListener;
    public final HeadsUpManagerImpl$$ExternalSyntheticLambda1 mOnReorderingBannedListener;
    public boolean mReleaseOnExpandFinish;
    public int mSnoozeLengthMs;
    public final ArrayMap mSnoozedPackages;
    public int mStatusBarState;
    public final AnonymousClass3 mStatusBarStateListener;
    public final int mStickyForSomeTimeAutoDismissTime;
    public final HashSet mSwipedOutKeys;
    public final SystemClock mSystemClock;
    public final int mTouchAcceptanceDelay;
    public final Region mTouchableRegion;
    public final MutableStateFlow mTrackingHeadsUp;
    public final UiEventLogger mUiEventLogger;
    public int mUser;
    public final VisualStabilityProvider mVisualStabilityProvider;
    public final ListenerSet mListeners = new ListenerSet();
    public PinnedStatus mPinnedNotificationStatus = PinnedStatus.NotPinned;
    public final List mHeadsUpPhoneListeners = new ArrayList();

    @VisibleForTesting
    final ArrayMap<String, HeadsUpEntry> mHeadsUpEntryMap = new ArrayMap<>();
    public final MutableStateFlow mTopHeadsUpRow = StateFlowKt.MutableStateFlow(null);
    public final MutableStateFlow mHeadsUpNotificationRows = StateFlowKt.MutableStateFlow(new HashSet());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ HeadsUpManagerImpl this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            this.this$0.updateResources$4();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            this.this$0.updateResources$4();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 implements StatusBarStateController.StateListener {
        public /* synthetic */ HeadsUpManagerImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            if (z) {
                return;
            }
            Iterator<HeadsUpEntry> it = this.this$0.getHeadsUpEntryList().iterator();
            while (it.hasNext()) {
                it.next().updateEntry("onDozingChanged(false)", true);
            }
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            HeadsUpManagerImpl headsUpManagerImpl = this.this$0;
            int i2 = 0;
            boolean z = headsUpManagerImpl.mStatusBarState == 1;
            boolean z2 = i == 1;
            headsUpManagerImpl.mStatusBarState = i;
            if (z && !z2 && headsUpManagerImpl.mBypassController.getBypassEnabled()) {
                ArrayList arrayList = new ArrayList();
                for (HeadsUpEntry headsUpEntry : headsUpManagerImpl.getHeadsUpEntryList()) {
                    if (headsUpEntry.mEntry.isBubble() && !headsUpEntry.isSticky()) {
                        arrayList.add(headsUpEntry.mEntry.getKey());
                    }
                }
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    headsUpManagerImpl.removeEntry((String) obj, "mStatusBarStateListener");
                }
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    final class NotificationPeekEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ NotificationPeekEvent[] $VALUES;
        public static final NotificationPeekEvent NOTIFICATION_PEEK;
        private final int mId = 801;

        static {
            NotificationPeekEvent notificationPeekEvent = new NotificationPeekEvent();
            NOTIFICATION_PEEK = notificationPeekEvent;
            $VALUES = new NotificationPeekEvent[]{notificationPeekEvent};
        }

        public static NotificationPeekEvent valueOf(String str) {
            return (NotificationPeekEvent) Enum.valueOf(NotificationPeekEvent.class, str);
        }

        public static NotificationPeekEvent[] values() {
            return (NotificationPeekEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }
    }

    /* renamed from: -$$Nest$smisCriticalCallNotif, reason: not valid java name */
    public static boolean m6750$$Nest$smisCriticalCallNotif(NotificationEntry notificationEntry) {
        Notification notification = notificationEntry.getSbn().getNotification();
        return (notification.isStyle(Notification.CallStyle.class) && notification.extras.getInt("android.callType") == 1) || (notificationEntry.getSbn().isOngoing() && SystemDialogReceiver.REASON_CALL.equals(notification.category));
    }

    public HeadsUpManagerImpl(@NonNull Context context, HeadsUpManagerLogger headsUpManagerLogger, StatusBarStateController statusBarStateController, KeyguardBypassController keyguardBypassController, GroupMembershipManager groupMembershipManager, VisualStabilityProvider visualStabilityProvider, ConfigurationController configurationController, Handler handler, final GlobalSettings globalSettings, SystemClock systemClock, DelayableExecutor delayableExecutor, AccessibilityManagerWrapper accessibilityManagerWrapper, UiEventLogger uiEventLogger, JavaAdapter javaAdapter, ShadeInteractor shadeInteractor, Lazy lazy, AvalancheController avalancheController) {
        Boolean bool = Boolean.FALSE;
        this.mHeadsUpAnimatingAway = StateFlowKt.MutableStateFlow(bool);
        this.mTrackingHeadsUp = StateFlowKt.MutableStateFlow(bool);
        this.mSwipedOutKeys = new HashSet();
        this.mEntriesToRemoveAfterExpand = new HashSet<>();
        this.mEntriesToRemoveWhenReorderingAllowed = new ArraySet<>();
        this.mTouchableRegion = new Region();
        HeadsUpManagerImpl$$ExternalSyntheticLambda0 headsUpManagerImpl$$ExternalSyntheticLambda0 = new HeadsUpManagerImpl$$ExternalSyntheticLambda0();
        headsUpManagerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnReorderingAllowedListener = headsUpManagerImpl$$ExternalSyntheticLambda0;
        HeadsUpManagerImpl$$ExternalSyntheticLambda1 headsUpManagerImpl$$ExternalSyntheticLambda1 = new HeadsUpManagerImpl$$ExternalSyntheticLambda1();
        headsUpManagerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLogger = headsUpManagerLogger;
        this.mExecutor = delayableExecutor;
        this.mSystemClock = systemClock;
        this.mContext = context;
        this.mAccessibilityMgr = accessibilityManagerWrapper;
        this.mUiEventLogger = uiEventLogger;
        this.mAvalancheController = avalancheController;
        this.mExt = lazy;
        HeadsUpManagerImpl$$ExternalSyntheticLambda2 headsUpManagerImpl$$ExternalSyntheticLambda2 = new HeadsUpManagerImpl$$ExternalSyntheticLambda2();
        headsUpManagerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        avalancheController.setBaseEntryMapStr(headsUpManagerImpl$$ExternalSyntheticLambda2);
        HeadsUpManagerImpl$$ExternalSyntheticLambda3 headsUpManagerImpl$$ExternalSyntheticLambda3 = new HeadsUpManagerImpl$$ExternalSyntheticLambda3();
        headsUpManagerImpl$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        avalancheController.setOnCleanup(headsUpManagerImpl$$ExternalSyntheticLambda3);
        this.mBypassController = keyguardBypassController;
        this.mVisualStabilityProvider = visualStabilityProvider;
        Resources resources = context.getResources();
        this.mMinimumDisplayTimeDefault = resources.getInteger(R.integer.heads_up_notification_minimum_time_with_throttling);
        this.mMinimumDisplayTimeForUserInitiated = resources.getInteger(R.integer.heads_up_notification_minimum_time_for_user_initiated);
        this.mStickyForSomeTimeAutoDismissTime = resources.getInteger(R.integer.sticky_heads_up_notification_time);
        this.mAutoDismissTime = resources.getInteger(R.integer.heads_up_notification_decay);
        this.mExtensionTime = resources.getInteger(R.integer.ambient_notification_extension_time);
        this.mTouchAcceptanceDelay = resources.getInteger(R.integer.touch_acceptance_delay);
        this.mSnoozedPackages = new ArrayMap();
        this.mSnoozeLengthMs = globalSettings.getInt("heads_up_snooze_length_ms", resources.getInteger(R.integer.heads_up_default_snooze_length_ms));
        globalSettings.registerContentObserverAsync(globalSettings.getUriFor("heads_up_snooze_length_ms"), false, new ContentObserver(handler) { // from class: com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl.1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                int i = globalSettings.getInt("heads_up_snooze_length_ms", -1);
                if (i > -1) {
                    HeadsUpManagerImpl headsUpManagerImpl = HeadsUpManagerImpl.this;
                    if (i != headsUpManagerImpl.mSnoozeLengthMs) {
                        headsUpManagerImpl.mSnoozeLengthMs = i;
                        headsUpManagerImpl.mLogger.logSnoozeLengthChange(i);
                    }
                }
            }
        });
        statusBarStateController.addCallback(anonymousClass3);
        updateResources$4();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass2);
        StateFlow stateFlowIsAnyExpanded = shadeInteractor.isAnyExpanded();
        HeadsUpManagerImpl$$ExternalSyntheticLambda4 headsUpManagerImpl$$ExternalSyntheticLambda4 = new HeadsUpManagerImpl$$ExternalSyntheticLambda4();
        headsUpManagerImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(stateFlowIsAnyExpanded, headsUpManagerImpl$$ExternalSyntheticLambda4);
        visualStabilityProvider.addPersistentReorderingBannedListener(headsUpManagerImpl$$ExternalSyntheticLambda1);
        visualStabilityProvider.addPersistentReorderingAllowedListener(headsUpManagerImpl$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getEntryMapStr() {
        StringBuilder sb = new StringBuilder("\n mHeadsUpEntryMap: ");
        if (this.mHeadsUpEntryMap.isEmpty()) {
            sb.append("(empty)");
        } else {
            for (HeadsUpEntry headsUpEntry : this.mHeadsUpEntryMap.values()) {
                sb.append("\n  ");
                sb.append(headsUpEntry.mEntry.getKey());
            }
        }
        sb.append("\n mEntriesToRemoveWhenReorderingAllowed: ");
        if (this.mEntriesToRemoveWhenReorderingAllowed.isEmpty()) {
            sb.append("(empty)");
        } else {
            Iterator<NotificationEntry> it = this.mEntriesToRemoveWhenReorderingAllowed.iterator();
            while (it.hasNext()) {
                NotificationEntry next = it.next();
                sb.append("\n  ");
                sb.append(next.getKey());
            }
        }
        return sb.toString();
    }

    @Nullable
    private HeadsUpEntry getTopHeadsUpEntry() {
        HeadsUpEntry headsUpEntry = null;
        if (this.mHeadsUpEntryMap.isEmpty()) {
            return null;
        }
        for (HeadsUpEntry headsUpEntry2 : this.mHeadsUpEntryMap.values()) {
            if (headsUpEntry == null || headsUpEntry2.compareTo(headsUpEntry) < 0) {
                headsUpEntry = headsUpEntry2;
            }
        }
        return headsUpEntry;
    }

    @Nullable
    private HeadsUpEntry getTopHeadsUpEntryPhone() {
        return getTopHeadsUpEntry();
    }

    public static boolean hasFullScreenIntent(NotificationEntry notificationEntry) {
        return (notificationEntry.getSbn().getNotification() == null || notificationEntry.getSbn().getNotification().fullScreenIntent == null) ? false : true;
    }

    public static String snoozeKey(int i, String str) {
        return i + "," + str;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void addHeadsUpPhoneListener(OnHeadsUpPhoneListenerChange onHeadsUpPhoneListenerChange) {
        this.mHeadsUpPhoneListeners.add(onHeadsUpPhoneListenerChange);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void addListener(OnHeadsUpChangedListener onHeadsUpChangedListener) {
        this.mListeners.addIfAbsent(onHeadsUpChangedListener);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void addSwipedOutNotification(String str) {
        this.mSwipedOutKeys.add(str);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean canRemoveImmediately(String str) {
        if (this.mSwipedOutKeys.contains(str)) {
            this.mSwipedOutKeys.remove(str);
            return true;
        }
        HeadsUpEntry headsUpEntry = this.mHeadsUpEntryMap.get(str);
        HeadsUpEntry topHeadsUpEntryPhone = getTopHeadsUpEntryPhone();
        if (headsUpEntry != null && headsUpEntry == topHeadsUpEntryPhone && !headsUpEntry.mUserActionMayIndirectlyRemove) {
            long j = headsUpEntry.mEarliestRemovalTime;
            ((SystemClockImpl) headsUpEntry.this$0.mSystemClock).getClass();
            if (j >= android.os.SystemClock.elapsedRealtime()) {
                ExpandableNotificationRow expandableNotificationRow = headsUpEntry.mEntry.row;
                return expandableNotificationRow != null && expandableNotificationRow.mDismissed;
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void cleanSnoozePkgs(String str) {
        LogUtil.i(LogUtil.TAG_NOTIFICATION, "BaseHeadsUpManager", "cleanSnoozePkgs, reason = " + str);
        this.mSnoozedPackages.clear();
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final int compare(NotificationEntry notificationEntry, NotificationEntry notificationEntry2) {
        if (notificationEntry == null || notificationEntry2 == null) {
            return Boolean.compare(notificationEntry == null, notificationEntry2 == null);
        }
        HeadsUpEntry headsUpEntry = getHeadsUpEntry(notificationEntry.getKey());
        HeadsUpEntry headsUpEntry2 = getHeadsUpEntry(notificationEntry2.getKey());
        if (headsUpEntry == null || headsUpEntry2 == null) {
            return Boolean.compare(headsUpEntry == null, headsUpEntry2 == null);
        }
        return headsUpEntry.compareTo(headsUpEntry2);
    }

    @NonNull
    @VisibleForTesting
    public HeadsUpEntry createHeadsUpEntry(NotificationEntry notificationEntry) {
        HeadsUpEntry headsUpEntry = new HeadsUpEntry();
        headsUpEntry.this$0 = this;
        PinnedStatus pinnedStatus = PinnedStatus.NotPinned;
        headsUpEntry.mPinnedStatus = StateFlowKt.MutableStateFlow(pinnedStatus);
        headsUpEntry.mRequestedPinnedStatus = pinnedStatus;
        Objects.requireNonNull(notificationEntry);
        headsUpEntry.mEntry = notificationEntry;
        HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5 = new HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5(0);
        headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5.f$0 = headsUpEntry;
        headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5.f$1 = notificationEntry;
        VarHandle.storeStoreFence();
        headsUpEntry.mRemoveRunnable = headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5;
        ((SystemClockImpl) this.mSystemClock).getClass();
        headsUpEntry.mPostTime = android.os.SystemClock.elapsedRealtime() + this.mTouchAcceptanceDelay;
        headsUpEntry.updateEntry("init", true);
        this.mEntriesToRemoveWhenReorderingAllowed.add(notificationEntry);
        if (this.mVisualStabilityProvider.isReorderingAllowed) {
            VarHandle.storeStoreFence();
            return headsUpEntry;
        }
        notificationEntry.setSeenInShade(true);
        VarHandle.storeStoreFence();
        return headsUpEntry;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("HeadsUpManager state:");
        printWriter.print("  mTouchAcceptanceDelay=");
        printWriter.println(this.mTouchAcceptanceDelay);
        printWriter.print("  mSnoozeLengthMs=");
        printWriter.println(((OplusHeadsUpManagerEx) this.mExt.get()).getSnoozeLengthMs());
        printWriter.print("  now=");
        ((SystemClockImpl) this.mSystemClock).getClass();
        printWriter.println(android.os.SystemClock.elapsedRealtime());
        printWriter.print("  mUser=");
        printWriter.println(this.mUser);
        Iterator<HeadsUpEntry> it = this.mHeadsUpEntryMap.values().iterator();
        while (it.hasNext()) {
            printWriter.println(it.next().mEntry);
        }
        int size = this.mSnoozedPackages.size();
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  snoozed packages: ", size, printWriter);
        for (int i = 0; i < size; i++) {
            printWriter.print("    ");
            printWriter.print(this.mSnoozedPackages.valueAt(i));
            printWriter.print(", ");
            printWriter.println((String) this.mSnoozedPackages.keyAt(i));
        }
        printWriter.print("  mBarState=");
        printWriter.println(this.mStatusBarState);
        printWriter.print("  mTouchableRegion=");
        printWriter.println(this.mTouchableRegion);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void extendHeadsUp() {
        HeadsUpEntry topHeadsUpEntryPhone = getTopHeadsUpEntryPhone();
        if (topHeadsUpEntryPhone == null || topHeadsUpEntryPhone.extended) {
            return;
        }
        topHeadsUpEntryPhone.extended = true;
        topHeadsUpEntryPhone.updateEntry("extendPulse()", false);
    }

    @Override // com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    @NonNull
    public Flow getActiveHeadsUpRows() {
        return this.mHeadsUpNotificationRows;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    @NonNull
    public Stream<NotificationEntry> getAllEntries() {
        return getHeadsUpEntryList().stream().map(new HeadsUpManagerImpl$$ExternalSyntheticLambda8());
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final long getEarliestRemovalTime(String str) {
        HeadsUpEntry headsUpEntry = this.mHeadsUpEntryMap.get(str);
        if (headsUpEntry == null) {
            return 0L;
        }
        long j = headsUpEntry.mEarliestRemovalTime;
        ((SystemClockImpl) this.mSystemClock).getClass();
        return Math.max(0L, j - android.os.SystemClock.elapsedRealtime());
    }

    @VisibleForTesting
    @Nullable
    public HeadsUpEntry getHeadsUpEntry(@NonNull String str) {
        HeadsUpEntry headsUpEntry = this.mHeadsUpEntryMap.get(str);
        return headsUpEntry != null ? headsUpEntry : this.mAvalancheController.getWaitingEntry(str);
    }

    public List<HeadsUpEntry> getHeadsUpEntryList() {
        ArrayList arrayList = new ArrayList(this.mHeadsUpEntryMap.values());
        arrayList.addAll(this.mAvalancheController.getWaitingEntryList());
        return arrayList;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    @Nullable
    public NotificationEntry getTopEntry() {
        HeadsUpEntry topHeadsUpEntry = getTopHeadsUpEntry();
        if (topHeadsUpEntry != null) {
            return topHeadsUpEntry.mEntry;
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    @NonNull
    public Flow getTopHeadsUpRow() {
        return this.mTopHeadsUpRow;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    @Nullable
    public Region getTouchableRegion() {
        NotificationEntry topEntry = getTopEntry();
        if (!this.mHasPinnedNotification || topEntry == null) {
            return null;
        }
        ExpandableNotificationRow row = topEntry.getRow();
        ExpandableNotificationRow expandableNotificationRow = topEntry.row;
        if (expandableNotificationRow != null && expandableNotificationRow.isChildInGroup() && row.getNotificationParent() != null) {
            row = row.getNotificationParent();
        }
        int[] iArr = new int[2];
        row.getLocationOnScreen(iArr);
        int i = 0;
        int i2 = iArr[0];
        int width = row.getWidth() + i2;
        int intrinsicHeight = row.getIntrinsicHeight();
        int i3 = iArr[1];
        int i4 = this.mHeadsUpInset;
        if (i3 > i4) {
            i = i3;
        } else if (i4 < i3 + intrinsicHeight) {
            i = i4;
        }
        this.mTouchableRegion.set(i2, i, width, i3 + intrinsicHeight);
        if (this.mTouchableRegion.isEmpty()) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("[getTouchableRegion] mTouchableRegion: left = ", i2, i, ",top = ", ",right = ");
            sbM.append(width);
            sbM.append(",bottom = ");
            sbM.append(iArr[1]);
            sbM.append(intrinsicHeight);
            LogUtil.w(LogUtil.TAG_NOTIFICATION, "BaseHeadsUpManager", sbM.toString());
        }
        return this.mTouchableRegion;
    }

    public int getUser() {
        return this.mUser;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean hasMismatchedEntry(NotificationEntry notificationEntry) {
        HeadsUpEntry headsUpEntry = this.mHeadsUpEntryMap.get(notificationEntry.getKey());
        NotificationEntry notificationEntry2 = headsUpEntry != null ? headsUpEntry.mEntry : null;
        return (notificationEntry2 == null || notificationEntry2 == notificationEntry) ? false : true;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean hasNotifications() {
        return (this.mHeadsUpEntryMap.isEmpty() && this.mAvalancheController.getWaitingEntryList().isEmpty()) ? false : true;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean hasPinnedHeadsUp() {
        return this.mHasPinnedNotification;
    }

    @Override // com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    public final StateFlow isHeadsUpAnimatingAway() {
        return this.mHeadsUpAnimatingAway;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean isHeadsUpAnimatingAwayValue() {
        return ((Boolean) this.mHeadsUpAnimatingAway.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager, com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    public final boolean isHeadsUpEntry(String str) {
        return this.mHeadsUpEntryMap.containsKey(str) || this.mAvalancheController.isWaiting(str);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean isPinnedByUser(String str) {
        HeadsUpEntry headsUpEntry = this.mHeadsUpEntryMap.get(str);
        return headsUpEntry != null && headsUpEntry.getPinnedStatus().getValue() == PinnedStatus.PinnedByUser;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean isSnoozed(StatusBarNotification statusBarNotification) {
        String strSnoozeKey = snoozeKey(statusBarNotification.getUid(), statusBarNotification.getPackageName());
        Long l = (Long) this.mSnoozedPackages.get(strSnoozeKey);
        if (l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        ((SystemClockImpl) this.mSystemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        HeadsUpManagerLogger headsUpManagerLogger = this.mLogger;
        if (jLongValue > jElapsedRealtime) {
            headsUpManagerLogger.logIsSnoozedReturned(strSnoozeKey);
            return true;
        }
        headsUpManagerLogger.logPackageUnsnoozed(strSnoozeKey);
        this.mSnoozedPackages.remove(strSnoozeKey);
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean isSticky(String str) {
        HeadsUpEntry headsUpEntry = getHeadsUpEntry(str);
        if (headsUpEntry != null) {
            return headsUpEntry.isSticky();
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    public final Flow isTrackingHeadsUp() {
        return this.mTrackingHeadsUp;
    }

    @VisibleForTesting
    public void onEntryAdded(HeadsUpEntry headsUpEntry, PinnedStatus pinnedStatus) {
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        notificationEntry.setHeadsUp(true);
        NotificationEntry notificationEntry2 = headsUpEntry.mEntry;
        if (notificationEntry2 == null || !shouldHeadsUpBecomePinned(notificationEntry2)) {
            pinnedStatus = PinnedStatus.NotPinned;
        }
        setEntryPinned(headsUpEntry, pinnedStatus, "onEntryAdded");
        EventLog.writeEvent(36001, notificationEntry.getKey(), 1);
        Iterator<Object> it = this.mListeners.iterator();
        while (it.hasNext()) {
            ((OnHeadsUpChangedListener) it.next()).onHeadsUpStateChanged(notificationEntry, true);
        }
        updateTopHeadsUpFlow();
        this.mHeadsUpNotificationRows.setValue(new HashSet(this.mHeadsUpEntryMap.values()));
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void onEntryAnimatingAwayEnded(NotificationEntry notificationEntry) {
        Iterator<Object> it = this.mListeners.iterator();
        while (it.hasNext()) {
            ((OnHeadsUpChangedListener) it.next()).onHeadsUpAnimatingAwayEnded(notificationEntry);
        }
    }

    @VisibleForTesting
    public void onEntryRemoved(@NonNull HeadsUpEntry headsUpEntry, String str) {
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        notificationEntry.setHeadsUp(false);
        setEntryPinned(headsUpEntry, PinnedStatus.NotPinned, "onEntryRemoved");
        EventLog.writeEvent(36001, notificationEntry.getKey(), 0);
        this.mLogger.logNotificationActuallyRemoved(notificationEntry);
        Iterator<Object> it = this.mListeners.iterator();
        while (it.hasNext()) {
            ((OnHeadsUpChangedListener) it.next()).onHeadsUpStateChanged(notificationEntry, false);
        }
        updateTopHeadsUpFlow();
        this.mHeadsUpNotificationRows.setValue(new HashSet(this.mHeadsUpEntryMap.values()));
        if (!str.equals(REASON_REORDER_ALLOWED)) {
            this.mEntriesToRemoveWhenReorderingAllowed.remove(headsUpEntry.mEntry);
        }
        if (str.equals(REASON_ON_EXPANDING_FINISHED)) {
            return;
        }
        this.mEntriesToRemoveAfterExpand.remove(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void onExpandingFinished() {
        if (this.mReleaseOnExpandFinish) {
            releaseAllImmediately(REASON_ON_EXPANDING_FINISHED);
            this.mReleaseOnExpandFinish = false;
        } else {
            Iterator<NotificationEntry> it = getAllEntries().toList().iterator();
            while (it.hasNext()) {
                it.next().setSeenInShade(true);
            }
            Iterator<NotificationEntry> it2 = this.mEntriesToRemoveAfterExpand.iterator();
            while (it2.hasNext()) {
                NotificationEntry next = it2.next();
                if (isHeadsUpEntry(next.getKey())) {
                    removeEntry(next.getKey(), REASON_ON_EXPANDING_FINISHED);
                }
            }
        }
        this.mEntriesToRemoveAfterExpand.clear();
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final PinnedStatus pinnedHeadsUpStatus() {
        return this.mPinnedNotificationStatus;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void releaseAllImmediately(String str) {
        ArraySet arraySet = new ArraySet(this.mHeadsUpEntryMap.keySet());
        List<String> waitingKeys = this.mAvalancheController.getWaitingKeys();
        Iterator it = arraySet.iterator();
        while (it.hasNext()) {
            removeEntry((String) it.next(), str + " (keysToRemove)");
        }
        Iterator<String> it2 = waitingKeys.iterator();
        while (it2.hasNext()) {
            removeEntry(it2.next(), str + " (waitingKeysToRemove)");
        }
    }

    public final void removeEntry(String str, String str2) {
        boolean z;
        HeadsUpEntry waitingEntry = this.mHeadsUpEntryMap.get(str);
        int i = 0;
        AvalancheController avalancheController = this.mAvalancheController;
        if (waitingEntry == null) {
            waitingEntry = avalancheController.getWaitingEntry(str);
            z = true;
        } else {
            z = false;
        }
        HeadsUpManagerImpl$$ExternalSyntheticLambda9 headsUpManagerImpl$$ExternalSyntheticLambda9 = new HeadsUpManagerImpl$$ExternalSyntheticLambda9(i);
        headsUpManagerImpl$$ExternalSyntheticLambda9.f$0 = this;
        headsUpManagerImpl$$ExternalSyntheticLambda9.f$1 = str;
        headsUpManagerImpl$$ExternalSyntheticLambda9.f$2 = str2;
        headsUpManagerImpl$$ExternalSyntheticLambda9.f$3 = z;
        headsUpManagerImpl$$ExternalSyntheticLambda9.f$4 = waitingEntry;
        VarHandle.storeStoreFence();
        avalancheController.delete(waitingEntry, headsUpManagerImpl$$ExternalSyntheticLambda9, str2.concat(" => removeEntry"));
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void removeListener(OnHeadsUpChangedListener onHeadsUpChangedListener) {
        this.mListeners.remove(onHeadsUpChangedListener);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean removeNotification(String str, boolean z, String str2) {
        AvalancheController avalancheController = this.mAvalancheController;
        boolean zIsWaiting = avalancheController.isWaiting(str);
        HeadsUpManagerLogger headsUpManagerLogger = this.mLogger;
        headsUpManagerLogger.logRemoveNotification(str, z, zIsWaiting, str2);
        if (avalancheController.isWaiting(str)) {
            removeEntry(str, "removeNotification (isWaiting)");
            return true;
        }
        HeadsUpEntry headsUpEntry = this.mHeadsUpEntryMap.get(str);
        if (headsUpEntry == null) {
            headsUpManagerLogger.logNullEntry(str, str2);
            return true;
        }
        if (z) {
            removeEntry(str, "removeNotification (releaseImmediately)");
            return true;
        }
        if (canRemoveImmediately(str)) {
            removeEntry(str, "removeNotification (canRemoveImmediately)");
            return true;
        }
        HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 = new HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1(1);
        headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1.f$0 = headsUpEntry;
        VarHandle.storeStoreFence();
        headsUpEntry.scheduleAutoRemovalCallback(headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1, "removeAsSoonAsPossible");
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setAnimationStateHandler(@NonNull AnimationStateHandler animationStateHandler) {
        this.mAnimationStateHandler = animationStateHandler;
    }

    public final void setEntryPinned(HeadsUpEntry headsUpEntry, PinnedStatus pinnedStatus, String str) {
        boolean z;
        PinnedStatus pinnedStatus2;
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        HeadsUpManagerLogger headsUpManagerLogger = this.mLogger;
        headsUpManagerLogger.logSetEntryPinned(notificationEntry, pinnedStatus, str);
        boolean zIsPinned = pinnedStatus.isPinned();
        if (!zIsPinned) {
            headsUpEntry.mWasUnpinned = true;
        }
        if (headsUpEntry.getPinnedStatus().getValue() != pinnedStatus) {
            headsUpEntry.setRowPinnedStatus(pinnedStatus);
            Iterator<String> it = this.mHeadsUpEntryMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                HeadsUpEntry headsUpEntry2 = getHeadsUpEntry(it.next());
                if (headsUpEntry2 != null && headsUpEntry2.mEntry.isRowPinned()) {
                    z = true;
                    break;
                }
            }
            Iterator<String> it2 = this.mHeadsUpEntryMap.keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    pinnedStatus2 = PinnedStatus.NotPinned;
                    break;
                }
                HeadsUpEntry headsUpEntry3 = getHeadsUpEntry(it2.next());
                if (headsUpEntry3.mEntry.isRowPinned()) {
                    pinnedStatus2 = headsUpEntry3.mEntry.getPinnedStatus();
                    break;
                }
            }
            this.mPinnedNotificationStatus = pinnedStatus2;
            boolean z2 = this.mHasPinnedNotification;
            ListenerSet listenerSet = this.mListeners;
            if (z != z2) {
                headsUpManagerLogger.logUpdatePinnedMode(z, pinnedStatus2);
                this.mHasPinnedNotification = z;
                if (z) {
                    MetricsLogger.count(this.mContext, "note_peek", 1);
                }
                Iterator<Object> it3 = listenerSet.iterator();
                while (it3.hasNext()) {
                    ((OnHeadsUpChangedListener) it3.next()).onHeadsUpPinnedModeChanged(z);
                }
            }
            if (zIsPinned) {
                this.mUiEventLogger.logWithInstanceId(NotificationPeekEvent.NOTIFICATION_PEEK, notificationEntry.getSbn().getUid(), notificationEntry.getSbn().getPackageName(), notificationEntry.getSbn().getInstanceId());
            }
            Iterator<Object> it4 = listenerSet.iterator();
            while (it4.hasNext()) {
                OnHeadsUpChangedListener onHeadsUpChangedListener = (OnHeadsUpChangedListener) it4.next();
                if (zIsPinned) {
                    onHeadsUpChangedListener.onHeadsUpPinned(notificationEntry);
                } else {
                    onHeadsUpChangedListener.onHeadsUpUnPinned(notificationEntry);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void setExpanded(String str, ExpandableNotificationRow expandableNotificationRow, boolean z) {
        HeadsUpEntry headsUpEntry = getHeadsUpEntry(str);
        if (headsUpEntry == null || !expandableNotificationRow.getPinnedStatus().isPinned()) {
            return;
        }
        headsUpEntry.setExpanded(z);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void setGutsShown(NotificationEntry notificationEntry, boolean z) {
        HeadsUpEntry headsUpEntry = getHeadsUpEntry(notificationEntry.getKey());
        if (headsUpEntry == null) {
            return;
        }
        if (notificationEntry.isRowPinned() || !z) {
            headsUpEntry.setGutsShownPinned(z);
        }
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager, com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    public void setHeadsUpAnimatingAway(boolean z) {
        MutableStateFlow mutableStateFlow = this.mHeadsUpAnimatingAway;
        if (z != ((Boolean) mutableStateFlow.getValue()).booleanValue()) {
            mutableStateFlow.setValue(Boolean.valueOf(z));
            Iterator it = this.mHeadsUpPhoneListeners.iterator();
            while (it.hasNext()) {
                ShadeTouchableRegionManager shadeTouchableRegionManager = ((ShadeTouchableRegionManager$$ExternalSyntheticLambda0) ((OnHeadsUpPhoneListenerChange) it.next())).f$0;
                if (z) {
                    shadeTouchableRegionManager.updateTouchableRegion();
                } else {
                    View view = shadeTouchableRegionManager.mNotificationPanelView;
                    if (view != null) {
                        shadeTouchableRegionManager.mForceCollapsedUntilLayout = true;
                        ShadeTouchableRegionManager.AnonymousClass3 anonymousClass3 = new ShadeTouchableRegionManager.AnonymousClass3();
                        anonymousClass3.this$0 = shadeTouchableRegionManager;
                        VarHandle.storeStoreFence();
                        view.addOnLayoutChangeListener(anonymousClass3);
                    }
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void setHeadsUpDismissTimerPaused(String str, boolean z) {
        HeadsUpEntry headsUpEntry = getHeadsUpEntry(str);
        if (headsUpEntry != null) {
            headsUpEntry.setPaused(z);
        }
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setHeadsUpGoingAwayAnimationsAllowed(boolean z) {
        AnimationStateHandler animationStateHandler = this.mAnimationStateHandler;
        if (animationStateHandler != null) {
            animationStateHandler.setHeadsUpGoingAwayAnimationsAllowed(z);
        }
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void setPulled(NotificationEntry notificationEntry, boolean z) {
        HeadsUpEntry headsUpEntry = getHeadsUpEntry(notificationEntry.getKey());
        if (headsUpEntry == null || !notificationEntry.isRowPinned()) {
            return;
        }
        headsUpEntry.setPulled(z);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void setRemoteInputActive(NotificationEntry notificationEntry, boolean z) {
        HeadsUpEntry headsUpEntry = this.mHeadsUpEntryMap.get(notificationEntry.getKey());
        if (headsUpEntry == null || headsUpEntry.mRemoteInputActive == z) {
            return;
        }
        headsUpEntry.mRemoteInputActive = z;
        if (z) {
            headsUpEntry.cancelAutoRemovalCallbacks("setRemoteInputActive(true)");
        } else {
            headsUpEntry.updateEntry("setRemoteInputActive(false)", false);
        }
        updateTopHeadsUpFlow();
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setTrackingHeadsUp(boolean z) {
        this.mTrackingHeadsUp.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setUser(int i) {
        this.mUser = i;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setUserActionMayIndirectlyRemove(@NonNull String str) {
        HeadsUpEntry headsUpEntry = getHeadsUpEntry(str);
        if (headsUpEntry != null) {
            headsUpEntry.mUserActionMayIndirectlyRemove = true;
        }
    }

    @VisibleForTesting
    public boolean shouldHeadsUpBecomePinned(@Nullable NotificationEntry notificationEntry) {
        if (notificationEntry != null) {
            boolean z = this.mStatusBarState == 0 && !this.mIsShadeOrQsExpanded;
            if (this.mBypassController.getBypassEnabled()) {
                z |= this.mStatusBarState == 1;
            }
            if (!z) {
                HeadsUpEntry headsUpEntry = getHeadsUpEntry(notificationEntry.getKey());
                if (headsUpEntry == null) {
                    return hasFullScreenIntent(notificationEntry);
                }
                if (!hasFullScreenIntent(notificationEntry) || headsUpEntry.mWasUnpinned) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean shouldSwallowClick(String str) {
        HeadsUpEntry headsUpEntry = getHeadsUpEntry(str);
        if (headsUpEntry == null) {
            return false;
        }
        ((SystemClockImpl) this.mSystemClock).getClass();
        return android.os.SystemClock.elapsedRealtime() < headsUpEntry.mPostTime;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void showNotification(NotificationEntry notificationEntry, boolean z) {
        boolean zHasMismatchedEntry = hasMismatchedEntry(notificationEntry);
        HeadsUpManagerLogger headsUpManagerLogger = this.mLogger;
        if (zHasMismatchedEntry) {
            headsUpManagerLogger.logNotifEntryMismatch("showNotification", notificationEntry);
        }
        HeadsUpEntry headsUpEntryCreateHeadsUpEntry = createHeadsUpEntry(notificationEntry);
        headsUpManagerLogger.logShowNotificationRequest(notificationEntry, z);
        PinnedStatus pinnedStatus = z ? PinnedStatus.PinnedByUser : PinnedStatus.PinnedBySystem;
        headsUpEntryCreateHeadsUpEntry.setRequestedPinnedStatus(pinnedStatus);
        HeadsUpManagerImpl$$ExternalSyntheticLambda9 headsUpManagerImpl$$ExternalSyntheticLambda9 = new HeadsUpManagerImpl$$ExternalSyntheticLambda9(2);
        headsUpManagerImpl$$ExternalSyntheticLambda9.f$0 = this;
        headsUpManagerImpl$$ExternalSyntheticLambda9.f$1 = notificationEntry;
        headsUpManagerImpl$$ExternalSyntheticLambda9.f$3 = z;
        headsUpManagerImpl$$ExternalSyntheticLambda9.f$4 = headsUpEntryCreateHeadsUpEntry;
        headsUpManagerImpl$$ExternalSyntheticLambda9.f$2 = pinnedStatus;
        VarHandle.storeStoreFence();
        this.mAvalancheController.update(headsUpEntryCreateHeadsUpEntry, headsUpManagerImpl$$ExternalSyntheticLambda9, "showNotification");
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void snooze() {
        ArrayList arrayList = new ArrayList(this.mHeadsUpEntryMap.keySet());
        arrayList.addAll(this.mAvalancheController.getWaitingKeys());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            HeadsUpEntry headsUpEntry = getHeadsUpEntry((String) obj);
            if (headsUpEntry != null) {
                String packageName = headsUpEntry.mEntry.getSbn().getPackageName();
                ((OplusHeadsUpManagerEx) this.mExt.get()).onHeadsUpSnoozed(headsUpEntry.mEntry.getSbn());
                String strSnoozeKey = snoozeKey(headsUpEntry.mEntry.getSbn().getUid(), packageName);
                this.mLogger.logPackageSnoozed(strSnoozeKey);
                ArrayMap arrayMap = this.mSnoozedPackages;
                ((SystemClockImpl) this.mSystemClock).getClass();
                arrayMap.put(strSnoozeKey, Long.valueOf(android.os.SystemClock.elapsedRealtime() + ((OplusHeadsUpManagerEx) r5.get()).getSnoozeLengthMs()));
            }
        }
        this.mReleaseOnExpandFinish = true;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager, com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    public final void unpinAll(boolean z, String str) {
        Iterator<String> it = this.mHeadsUpEntryMap.keySet().iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                ((NotifInflateDelayStrategy) DependencyEx.sDependency.getDependency(NotifInflateDelayStrategy.class)).stopWaitAction(1);
                return;
            }
            String next = it.next();
            HeadsUpEntry headsUpEntry = getHeadsUpEntry(next);
            if (headsUpEntry == null) {
                Log.wtf("BaseHeadsUpManager", "Couldn't find entry " + next + " in unpinAll");
            } else {
                this.mLogger.logUnpinEntryRequest(next);
                HeadsUpManagerImpl$$ExternalSyntheticLambda9 headsUpManagerImpl$$ExternalSyntheticLambda9 = new HeadsUpManagerImpl$$ExternalSyntheticLambda9(i);
                headsUpManagerImpl$$ExternalSyntheticLambda9.f$0 = this;
                headsUpManagerImpl$$ExternalSyntheticLambda9.f$1 = next;
                headsUpManagerImpl$$ExternalSyntheticLambda9.f$4 = headsUpEntry;
                headsUpManagerImpl$$ExternalSyntheticLambda9.f$2 = str;
                headsUpManagerImpl$$ExternalSyntheticLambda9.f$3 = z;
                VarHandle.storeStoreFence();
                this.mAvalancheController.delete(headsUpEntry, headsUpManagerImpl$$ExternalSyntheticLambda9, "unpinAll");
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void unpinAllExceptPickedChild(boolean z, NotificationEntry notificationEntry) {
        HeadsUpEntry headsUpEntry;
        for (String str : this.mHeadsUpEntryMap.keySet()) {
            if (!str.equals(notificationEntry.getKey()) && (headsUpEntry = getHeadsUpEntry(str)) != null && headsUpEntry.mEntry != null) {
                setEntryPinned(headsUpEntry, PinnedStatus.NotPinned, "unpinAllExceptPickedChild");
                headsUpEntry.updateEntry("unpinAllExceptPickedChild", false);
                if (z) {
                    headsUpEntry.mEntry.getClass();
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void updateNotification(String str, PinnedStatus pinnedStatus) {
        HeadsUpEntry headsUpEntry = this.mHeadsUpEntryMap.get(str);
        int i = 0;
        this.mLogger.logUpdateNotificationRequest(str, pinnedStatus, headsUpEntry != null);
        HeadsUpManagerImpl$$ExternalSyntheticLambda7 headsUpManagerImpl$$ExternalSyntheticLambda7 = new HeadsUpManagerImpl$$ExternalSyntheticLambda7(i);
        headsUpManagerImpl$$ExternalSyntheticLambda7.f$0 = this;
        headsUpManagerImpl$$ExternalSyntheticLambda7.f$1 = str;
        headsUpManagerImpl$$ExternalSyntheticLambda7.f$2 = pinnedStatus;
        VarHandle.storeStoreFence();
        this.mAvalancheController.update(headsUpEntry, headsUpManagerImpl$$ExternalSyntheticLambda7, "updateNotification");
    }

    public final void updateNotificationInternal(String str, PinnedStatus pinnedStatus) {
        HeadsUpEntry headsUpEntry = this.mHeadsUpEntryMap.get(str);
        this.mLogger.logUpdateNotification(str, pinnedStatus, headsUpEntry != null);
        if (headsUpEntry != null && pinnedStatus.isPinned()) {
            headsUpEntry.updateEntry("updateNotification", true);
            NotificationEntry notificationEntry = headsUpEntry.mEntry;
            if (notificationEntry == null || !shouldHeadsUpBecomePinned(notificationEntry)) {
                pinnedStatus = PinnedStatus.NotPinned;
            }
            setEntryPinned(headsUpEntry, pinnedStatus, "updateNotificationInternal");
        }
    }

    public final void updateResources$4() {
        Resources resources = this.mContext.getResources();
        this.mHeadsUpInset = resources.getDimensionPixelSize(R.dimen.heads_up_status_bar_padding) + SystemBarUtils.getStatusBarHeight(this.mContext);
    }

    public final void updateTopHeadsUpFlow() {
        this.mTopHeadsUpRow.setValue(getTopHeadsUpEntry());
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager, com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    public final StateFlow isTrackingHeadsUp() {
        return this.mTrackingHeadsUp;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean isSnoozed(String str) {
        String strSnoozeKey = snoozeKey(this.mUser, str);
        Long l = (Long) this.mSnoozedPackages.get(strSnoozeKey);
        if (l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        ((SystemClockImpl) this.mSystemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        HeadsUpManagerLogger headsUpManagerLogger = this.mLogger;
        if (jLongValue > jElapsedRealtime) {
            headsUpManagerLogger.logIsSnoozedReturned(strSnoozeKey);
            return true;
        }
        headsUpManagerLogger.logPackageUnsnoozed(strSnoozeKey);
        this.mSnoozedPackages.remove(strSnoozeKey);
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean removeNotification(String str, boolean z, boolean z2, String str2) {
        if (z2) {
            return removeNotification(str, z, "removeNotification(animate: true), reason: " + str2);
        }
        this.mAnimationStateHandler.setHeadsUpGoingAwayAnimationsAllowed(false);
        boolean zRemoveNotification = removeNotification(str, z, "removeNotification(animate: false), reason: " + str2);
        this.mAnimationStateHandler.setHeadsUpGoingAwayAnimationsAllowed(true);
        return zRemoveNotification;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class HeadsUpEntry implements Comparable, HeadsUpRowRepository {
        public boolean extended;
        public ExecutorImpl.ExecutionToken mCancelRemoveRunnable;
        public long mEarliestRemovalTime;
        public NotificationEntry mEntry;
        public boolean mExpanded;
        public boolean mGutsShownPinned;
        public long mPauseTime;
        public boolean mPaused;
        public MutableStateFlow mPinnedStatus;
        public long mPostTime;
        public boolean mRemoteInputActive;
        public HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5 mRemoveRunnable;
        public PinnedStatus mRequestedPinnedStatus;
        public boolean mUserActionMayIndirectlyRemove;

        @VisibleForTesting
        boolean mWasUnpinned;
        public boolean pulled;
        public /* synthetic */ HeadsUpManagerImpl this$0;

        public final void cancelAutoRemovalCallbacks(String str) {
            HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5 = new HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5(1);
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5.f$0 = this;
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5.f$1 = str;
            VarHandle.storeStoreFence();
            if (this.this$0.isHeadsUpEntry(this.mEntry.getKey())) {
                this.this$0.mAvalancheController.update(this, headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5, str.concat(" cancelAutoRemovalCallbacks"));
            } else {
                headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5.run();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x005a A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
        @Override // java.lang.Comparable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int compareTo(com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl.HeadsUpEntry r7) {
            /*
                r6 = this;
                com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = r6.mEntry
                boolean r0 = r0.isRowPinned()
                com.android.systemui.statusbar.notification.collection.NotificationEntry r1 = r7.mEntry
                boolean r1 = r1.isRowPinned()
                r2 = -1
                if (r0 == 0) goto L12
                if (r1 != 0) goto L12
                goto L63
            L12:
                r3 = 1
                if (r0 != 0) goto L19
                if (r1 == 0) goto L19
                goto L77
            L19:
                com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = r6.mEntry
                boolean r0 = com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl.hasFullScreenIntent(r0)
                com.android.systemui.statusbar.notification.collection.NotificationEntry r1 = r7.mEntry
                boolean r1 = com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl.hasFullScreenIntent(r1)
                if (r0 == 0) goto L2b
                if (r1 != 0) goto L2b
            L29:
                r0 = r2
                goto L58
            L2b:
                if (r0 != 0) goto L31
                if (r1 == 0) goto L31
            L2f:
                r0 = r3
                goto L58
            L31:
                com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = r6.mEntry
                boolean r0 = com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl.m6750$$Nest$smisCriticalCallNotif(r0)
                com.android.systemui.statusbar.notification.collection.NotificationEntry r1 = r7.mEntry
                boolean r1 = com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl.m6750$$Nest$smisCriticalCallNotif(r1)
                if (r0 == 0) goto L42
                if (r1 != 0) goto L42
                goto L29
            L42:
                if (r0 != 0) goto L47
                if (r1 == 0) goto L47
                goto L2f
            L47:
                boolean r0 = r6.mRemoteInputActive
                if (r0 == 0) goto L50
                boolean r1 = r7.mRemoteInputActive
                if (r1 != 0) goto L50
                goto L29
            L50:
                if (r0 != 0) goto L57
                boolean r0 = r7.mRemoteInputActive
                if (r0 == 0) goto L57
                goto L2f
            L57:
                r0 = 0
            L58:
                if (r0 == 0) goto L5b
                return r0
            L5b:
                long r0 = r6.mPostTime
                long r4 = r7.mPostTime
                int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r0 <= 0) goto L64
            L63:
                return r2
            L64:
                if (r0 != 0) goto L77
                com.android.systemui.statusbar.notification.collection.NotificationEntry r6 = r6.mEntry
                java.lang.String r6 = r6.getKey()
                com.android.systemui.statusbar.notification.collection.NotificationEntry r7 = r7.mEntry
                java.lang.String r7 = r7.getKey()
                int r6 = r6.compareTo(r7)
                return r6
            L77:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl.HeadsUpEntry.compareTo(com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl$HeadsUpEntry):int");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof HeadsUpEntry) {
                return this.mEntry.getKey().equals(((HeadsUpEntry) obj).mEntry.getKey());
            }
            return false;
        }

        @Override // com.android.systemui.statusbar.notification.data.repository.HeadsUpRowRepository
        @NonNull
        public Object getElementKey() {
            return this.mEntry.getRow();
        }

        @Override // com.android.systemui.statusbar.notification.data.repository.HeadsUpRowRepository
        @NonNull
        public String getKey() {
            return this.mEntry.getKey();
        }

        @Override // com.android.systemui.statusbar.notification.data.repository.HeadsUpRowRepository
        @NonNull
        public StateFlow getPinnedStatus() {
            return this.mPinnedStatus;
        }

        public PinnedStatus getRequestedPinnedStatus() {
            return this.mRequestedPinnedStatus;
        }

        public final int hashCode() {
            return this.mEntry.getKey().hashCode() * 31;
        }

        public final boolean isSticky() {
            if (this.mGutsShownPinned) {
                return true;
            }
            return (this.mEntry.isRowPinned() && this.mExpanded && !this.mEntry.mSbn.getNotification().isPromotedOngoing()) || this.mRemoteInputActive || HeadsUpManagerImpl.hasFullScreenIntent(this.mEntry);
        }

        public final void scheduleAutoRemovalCallback(HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1, String str) {
            HeadsUpManagerImpl$$ExternalSyntheticLambda7 headsUpManagerImpl$$ExternalSyntheticLambda7 = new HeadsUpManagerImpl$$ExternalSyntheticLambda7(1);
            headsUpManagerImpl$$ExternalSyntheticLambda7.f$0 = this;
            headsUpManagerImpl$$ExternalSyntheticLambda7.f$2 = headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1;
            headsUpManagerImpl$$ExternalSyntheticLambda7.f$1 = str;
            VarHandle.storeStoreFence();
            this.this$0.mAvalancheController.update(this, headsUpManagerImpl$$ExternalSyntheticLambda7, str.concat(" scheduleAutoRemovalCallback"));
        }

        public void setExpanded(boolean z) {
            if (this.mExpanded == z) {
                return;
            }
            this.mExpanded = z;
            if (z) {
                cancelAutoRemovalCallbacks("setExpanded(true)");
            } else {
                updateEntry("setExpanded(false)", false);
            }
        }

        public void setGutsShownPinned(boolean z) {
            if (this.mGutsShownPinned == z) {
                return;
            }
            this.mGutsShownPinned = z;
            if (z) {
                cancelAutoRemovalCallbacks("setGutsShownPinned(true)");
            } else {
                updateEntry("setGutsShownPinned(false)", false);
            }
        }

        public void setPaused(boolean z) {
            if (this.mPaused == z) {
                return;
            }
            this.mPaused = z;
            if (z) {
                cancelAutoRemovalCallbacks("paused");
                ((SystemClockImpl) this.this$0.mSystemClock).getClass();
                this.mPauseTime = android.os.SystemClock.elapsedRealtime();
            } else {
                ((SystemClockImpl) this.this$0.mSystemClock).getClass();
                this.mPostTime += android.os.SystemClock.elapsedRealtime() - this.mPauseTime;
                updateEntry("resumed", false);
            }
        }

        public void setPulled(boolean z) {
            if (this.pulled == z) {
                return;
            }
            this.pulled = z;
            if (z) {
                cancelAutoRemovalCallbacks("setPulled(true)");
            } else {
                updateEntry("setPulled(false)", false);
            }
        }

        public void setRequestedPinnedStatus(PinnedStatus pinnedStatus) {
            this.mRequestedPinnedStatus = pinnedStatus;
        }

        @VisibleForTesting
        public void setRowPinnedStatus(PinnedStatus pinnedStatus) {
            this.mEntry.setRowPinnedStatus(pinnedStatus);
            this.mPinnedStatus.setValue(pinnedStatus);
        }

        public final void updateEntry(boolean z, boolean z2, boolean z3, String str) {
            HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0 = new HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0();
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0.f$0 = this;
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0.f$1 = z;
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0.f$2 = str;
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0.f$3 = z2;
            VarHandle.storeStoreFence();
            this.this$0.mAvalancheController.update(this, headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0, KeyguardLogger$$ExternalSyntheticOutline0.m("updateEntry reason:", str, " updatePostTime:", z));
            if (this.mPaused) {
                return;
            }
            if (!z3 && isSticky()) {
                cancelAutoRemovalCallbacks("updateEntry (sticky)");
                return;
            }
            HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 = new HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1(0);
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            scheduleAutoRemovalCallback(headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1, "updateEntry (not sticky)");
            this.this$0.updateTopHeadsUpFlow();
            this.this$0.mEntriesToRemoveAfterExpand.remove(this.mEntry);
        }

        public final void updateEntry(String str, boolean z) {
            updateEntry(z, true, false, str);
        }
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void snooze(StatusBarNotification statusBarNotification) {
        ((OplusHeadsUpManagerEx) this.mExt.get()).onHeadsUpSnoozed(statusBarNotification);
        String strSnoozeKey = snoozeKey(statusBarNotification.getUid(), statusBarNotification.getPackageName());
        this.mLogger.logPackageSnoozed(strSnoozeKey);
        ArrayMap arrayMap = this.mSnoozedPackages;
        ((SystemClockImpl) this.mSystemClock).getClass();
        arrayMap.put(strSnoozeKey, Long.valueOf(android.os.SystemClock.elapsedRealtime() + ((OplusHeadsUpManagerEx) r0.get()).getSnoozeLengthMs()));
    }
}
