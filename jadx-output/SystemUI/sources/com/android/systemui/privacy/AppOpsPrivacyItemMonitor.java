package com.android.systemui.privacy;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.PermissionChecker;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.util.IndentingPrintWriter;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.appops.AppOpItem;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.privacy.LocationAccumulatedLogger;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.privacy.PrivacyItemMonitor;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.Assert;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.heytap.accessory.constant.AFConstants;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AppOpsPrivacyItemMonitor implements PrivacyItemMonitor {
    public static final Companion Companion = new Companion(0);
    private static final int[] OPS;
    private static final int[] OPS_LOCATION;
    private static final int[] OPS_MIC_CAMERA;
    private static final int[] USER_INDEPENDENT_OPS;
    private final ActivityManager activityManager;
    private final AppOpsPrivacyItemMonitor$appOpsCallback$1 appOpsCallback;
    private final AppOpsController appOpsController;
    private final DelayableExecutor bgExecutor;

    @GuardedBy({"lock"})
    private PrivacyItemMonitor.Callback callback;
    private final AppOpsPrivacyItemMonitor$configCallback$1 configCallback;
    private final Context context;
    public boolean hasBackgroundLocationAccess;
    public boolean hasHighPowerLocationAccess;
    public boolean hasNonSystemForegroundLocationAccess;
    public boolean hasSystemLocationAccess;
    public boolean lastHighPowerLocationOp;
    public boolean lastLocationIndicator;
    public boolean lastLocationIndicatorWithBackround;
    public boolean lastLocationIndicatorWithSystem;
    public boolean lastLocationIndicatorWithSystemAndBackround;
    public boolean listening;
    private final LocationAccumulatedLogger locationAccumulatedLogger;
    public boolean locationAvailable;
    private final Object lock = new Object();
    private final PrivacyLogger logger;
    public boolean micCameraAvailable;
    private final PackageManager packageManager;
    private final PrivacyConfig privacyConfig;
    private final UiEventLogger uiEventLogger;
    private final UserTracker userTracker;
    private final UserTracker.Callback userTrackerCallback;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LocationIndicatorEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LocationIndicatorEvent[] $VALUES;
        public static final LocationIndicatorEvent LOCATION_INDICATOR_ALL_APP;
        public static final LocationIndicatorEvent LOCATION_INDICATOR_ALL_APP_OFF;
        public static final LocationIndicatorEvent LOCATION_INDICATOR_BACKGROUND_APP;
        public static final LocationIndicatorEvent LOCATION_INDICATOR_BACKGROUND_APP_OFF;
        public static final LocationIndicatorEvent LOCATION_INDICATOR_MONITOR_HIGH_POWER;
        public static final LocationIndicatorEvent LOCATION_INDICATOR_MONITOR_HIGH_POWER_OFF;
        public static final LocationIndicatorEvent LOCATION_INDICATOR_NON_SYSTEM_APP;
        public static final LocationIndicatorEvent LOCATION_INDICATOR_NON_SYSTEM_APP_OFF;
        public static final LocationIndicatorEvent LOCATION_INDICATOR_SYSTEM_APP;
        public static final LocationIndicatorEvent LOCATION_INDICATOR_SYSTEM_APP_OFF;
        private final int id;

        static {
            LocationIndicatorEvent locationIndicatorEvent = new LocationIndicatorEvent("LOCATION_INDICATOR_MONITOR_HIGH_POWER", 0, 935);
            LOCATION_INDICATOR_MONITOR_HIGH_POWER = locationIndicatorEvent;
            LocationIndicatorEvent locationIndicatorEvent2 = new LocationIndicatorEvent("LOCATION_INDICATOR_MONITOR_HIGH_POWER_OFF", 1, 2417);
            LOCATION_INDICATOR_MONITOR_HIGH_POWER_OFF = locationIndicatorEvent2;
            LocationIndicatorEvent locationIndicatorEvent3 = new LocationIndicatorEvent("LOCATION_INDICATOR_SYSTEM_APP", 2, 936);
            LOCATION_INDICATOR_SYSTEM_APP = locationIndicatorEvent3;
            LocationIndicatorEvent locationIndicatorEvent4 = new LocationIndicatorEvent("LOCATION_INDICATOR_SYSTEM_APP_OFF", 3, 2418);
            LOCATION_INDICATOR_SYSTEM_APP_OFF = locationIndicatorEvent4;
            LocationIndicatorEvent locationIndicatorEvent5 = new LocationIndicatorEvent("LOCATION_INDICATOR_NON_SYSTEM_APP", 4, 937);
            LOCATION_INDICATOR_NON_SYSTEM_APP = locationIndicatorEvent5;
            LocationIndicatorEvent locationIndicatorEvent6 = new LocationIndicatorEvent("LOCATION_INDICATOR_NON_SYSTEM_APP_OFF", 5, 2419);
            LOCATION_INDICATOR_NON_SYSTEM_APP_OFF = locationIndicatorEvent6;
            LocationIndicatorEvent locationIndicatorEvent7 = new LocationIndicatorEvent("LOCATION_INDICATOR_BACKGROUND_APP", 6, 2325);
            LOCATION_INDICATOR_BACKGROUND_APP = locationIndicatorEvent7;
            LocationIndicatorEvent locationIndicatorEvent8 = new LocationIndicatorEvent("LOCATION_INDICATOR_BACKGROUND_APP_OFF", 7, 2420);
            LOCATION_INDICATOR_BACKGROUND_APP_OFF = locationIndicatorEvent8;
            LocationIndicatorEvent locationIndicatorEvent9 = new LocationIndicatorEvent("LOCATION_INDICATOR_ALL_APP", 8, 2354);
            LOCATION_INDICATOR_ALL_APP = locationIndicatorEvent9;
            LocationIndicatorEvent locationIndicatorEvent10 = new LocationIndicatorEvent("LOCATION_INDICATOR_ALL_APP_OFF", 9, 2421);
            LOCATION_INDICATOR_ALL_APP_OFF = locationIndicatorEvent10;
            LocationIndicatorEvent[] locationIndicatorEventArr = {locationIndicatorEvent, locationIndicatorEvent2, locationIndicatorEvent3, locationIndicatorEvent4, locationIndicatorEvent5, locationIndicatorEvent6, locationIndicatorEvent7, locationIndicatorEvent8, locationIndicatorEvent9, locationIndicatorEvent10};
            $VALUES = locationIndicatorEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(locationIndicatorEventArr);
        }

        public LocationIndicatorEvent(String str, int i, int i2) {
            this.id = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LocationIndicatorEvent valueOf(String str) {
            return (LocationIndicatorEvent) Enum.valueOf(LocationIndicatorEvent.class, str);
        }

        public static LocationIndicatorEvent[] values() {
            return (LocationIndicatorEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.id;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.privacy.AppOpsPrivacyItemMonitor$dispatchOnPrivacyItemsChanged$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ PrivacyItemMonitor.Callback $cb;

        @Override // java.lang.Runnable
        public final void run() {
            PrivacyItemController privacyItemController = ((PrivacyItemController$privacyItemMonitorCallback$1) this.$cb).this$0;
            PrivacyItemController.Companion companion = PrivacyItemController.Companion;
            privacyItemController.update$3();
        }
    }

    static {
        int[] iArr = {26, 101, 27, 100, 120, AFConstants.ACTION_DEVICE_RECONNECT, 136};
        OPS_MIC_CAMERA = iArr;
        int[] iArr2 = {1};
        OPS_LOCATION = iArr2;
        OPS = ArraysKt___ArraysJvmKt.plus(iArr, iArr2);
        USER_INDEPENDENT_OPS = new int[]{101, 100};
    }

    public AppOpsPrivacyItemMonitor(AppOpsController appOpsController, UserTracker userTracker, PrivacyConfig privacyConfig, DelayableExecutor delayableExecutor, PrivacyLogger privacyLogger, PackageManager packageManager, ActivityManager activityManager, Context context, UiEventLogger uiEventLogger, LocationAccumulatedLogger locationAccumulatedLogger) {
        this.appOpsController = appOpsController;
        this.userTracker = userTracker;
        this.privacyConfig = privacyConfig;
        this.bgExecutor = delayableExecutor;
        this.logger = privacyLogger;
        this.packageManager = packageManager;
        this.activityManager = activityManager;
        this.context = context;
        this.uiEventLogger = uiEventLogger;
        this.locationAccumulatedLogger = locationAccumulatedLogger;
        this.micCameraAvailable = privacyConfig.getMicCameraAvailable();
        this.locationAvailable = privacyConfig.getLocationAvailable();
        AppOpsPrivacyItemMonitor$appOpsCallback$1 appOpsPrivacyItemMonitor$appOpsCallback$1 = new AppOpsPrivacyItemMonitor$appOpsCallback$1();
        appOpsPrivacyItemMonitor$appOpsCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.appOpsCallback = appOpsPrivacyItemMonitor$appOpsCallback$1;
        AppOpsPrivacyItemMonitor$userTrackerCallback$1 appOpsPrivacyItemMonitor$userTrackerCallback$1 = new AppOpsPrivacyItemMonitor$userTrackerCallback$1();
        appOpsPrivacyItemMonitor$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = appOpsPrivacyItemMonitor$userTrackerCallback$1;
        AppOpsPrivacyItemMonitor$configCallback$1 appOpsPrivacyItemMonitor$configCallback$1 = new AppOpsPrivacyItemMonitor$configCallback$1();
        appOpsPrivacyItemMonitor$configCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configCallback = appOpsPrivacyItemMonitor$configCallback$1;
        privacyConfig.addCallback(appOpsPrivacyItemMonitor$configCallback$1);
    }

    @VisibleForTesting
    public static /* synthetic */ void getUserTrackerCallback$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public final void dispatchOnPrivacyItemsChanged() {
        PrivacyItemMonitor.Callback callback;
        synchronized (this.lock) {
            callback = this.callback;
        }
        if (callback != null) {
            DelayableExecutor delayableExecutor = this.bgExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$cb = callback;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("AppOpsPrivacyItemMonitor:");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            synchronized (this.lock) {
                indentingPrintWriterAsIndenting.println("Listening: " + this.listening);
                indentingPrintWriterAsIndenting.println("micCameraAvailable: " + this.micCameraAvailable);
                indentingPrintWriterAsIndenting.println("locationAvailable: " + this.locationAvailable);
                indentingPrintWriterAsIndenting.println("Callback: " + this.callback);
                this.locationAccumulatedLogger.writeToPrintWriter(indentingPrintWriterAsIndenting);
            }
            List<UserInfo> userProfiles = this.userTracker.getUserProfiles();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userProfiles, 10));
            Iterator<T> it = userProfiles.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
            }
            indentingPrintWriterAsIndenting.println("Current user ids: " + arrayList);
            indentingPrintWriterAsIndenting.decreaseIndent();
            indentingPrintWriterAsIndenting.flush();
        } catch (Throwable th) {
            indentingPrintWriterAsIndenting.decreaseIndent();
            throw th;
        }
    }

    @Override // com.android.systemui.privacy.PrivacyItemMonitor
    public List<PrivacyItem> getActivePrivacyItems() {
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        List activeAppOps = ((AppOpsControllerImpl) this.appOpsController).getActiveAppOps(true);
        List<UserInfo> userProfiles = this.userTracker.getUserProfiles();
        Assert.isNotMainThread();
        synchronized (this.lock) {
            try {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : activeAppOps) {
                    AppOpItem appOpItem = (AppOpItem) obj;
                    List<UserInfo> list = userProfiles;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (((UserInfo) it.next()).id == UserHandle.getUserId(appOpItem.getUid())) {
                                break;
                            }
                        }
                    }
                    if (ArraysKt___ArraysKt.contains(USER_INDEPENDENT_OPS, appOpItem.getCode())) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    AppOpItem appOpItem2 = (AppOpItem) obj2;
                    appOpItem2.getClass();
                    if (shouldDisplayLocationOp(appOpItem2)) {
                        arrayList3.add(obj2);
                    }
                }
                arrayList = new ArrayList();
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj3 = arrayList3.get(i2);
                    i2++;
                    AppOpItem appOpItem3 = (AppOpItem) obj3;
                    appOpItem3.getClass();
                    PrivacyItem privacyItemLocked = toPrivacyItemLocked(appOpItem3);
                    if (privacyItemLocked != null) {
                        arrayList.add(privacyItemLocked);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        List<PrivacyItem> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
        if (!this.locationAvailable) {
            return listDistinct;
        }
        synchronized (this.lock) {
            try {
                logLocationIndicatorEvent(this.lastHighPowerLocationOp, this.hasHighPowerLocationAccess, LocationIndicatorEvent.LOCATION_INDICATOR_MONITOR_HIGH_POWER, LocationIndicatorEvent.LOCATION_INDICATOR_MONITOR_HIGH_POWER_OFF, null);
                logLocationIndicatorEvent(this.lastLocationIndicator, this.hasNonSystemForegroundLocationAccess, LocationIndicatorEvent.LOCATION_INDICATOR_NON_SYSTEM_APP, LocationIndicatorEvent.LOCATION_INDICATOR_NON_SYSTEM_APP_OFF, LocationAccumulatedLogger.LocationLogType.NON_SYSTEM_FG);
                logLocationIndicatorEvent(this.lastLocationIndicatorWithSystem, this.hasNonSystemForegroundLocationAccess || this.hasSystemLocationAccess, LocationIndicatorEvent.LOCATION_INDICATOR_SYSTEM_APP, LocationIndicatorEvent.LOCATION_INDICATOR_SYSTEM_APP_OFF, LocationAccumulatedLogger.LocationLogType.SYSTEM);
                logLocationIndicatorEvent(this.lastLocationIndicatorWithBackround, this.hasNonSystemForegroundLocationAccess || this.hasBackgroundLocationAccess, LocationIndicatorEvent.LOCATION_INDICATOR_BACKGROUND_APP, LocationIndicatorEvent.LOCATION_INDICATOR_BACKGROUND_APP_OFF, LocationAccumulatedLogger.LocationLogType.BACKGROUND);
                logLocationIndicatorEvent(this.lastLocationIndicatorWithSystemAndBackround, this.hasNonSystemForegroundLocationAccess || this.hasSystemLocationAccess || this.hasBackgroundLocationAccess, LocationIndicatorEvent.LOCATION_INDICATOR_ALL_APP, LocationIndicatorEvent.LOCATION_INDICATOR_ALL_APP_OFF, LocationAccumulatedLogger.LocationLogType.ALL);
                this.hasHighPowerLocationAccess = false;
                this.hasSystemLocationAccess = false;
                this.hasBackgroundLocationAccess = false;
                this.hasNonSystemForegroundLocationAccess = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : activeAppOps) {
            AppOpItem appOpItem4 = (AppOpItem) obj4;
            List<UserInfo> list2 = userProfiles;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((UserInfo) it2.next()).id == UserHandle.getUserId(appOpItem4.getUid())) {
                        arrayList4.add(obj4);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj5 = arrayList4.get(i3);
            i3++;
            if (((AppOpItem) obj5).getCode() == 1) {
                arrayList5.add(obj5);
            }
        }
        List<AppOpItem> listDistinct2 = CollectionsKt___CollectionsKt.distinct(arrayList5);
        boolean z5 = listDistinct2 instanceof Collection;
        if (z5 && listDistinct2.isEmpty()) {
            z = false;
        } else {
            for (AppOpItem appOpItem5 : listDistinct2) {
                appOpItem5.getClass();
                if (isSystemApp(appOpItem5.getCode(), appOpItem5.getUid(), appOpItem5.getPackageName())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (z5 && listDistinct2.isEmpty()) {
            z2 = false;
        } else {
            Iterator it3 = listDistinct2.iterator();
            while (it3.hasNext()) {
                if (getUidImportance(((AppOpItem) it3.next()).getUid()) > 125) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        synchronized (this.lock) {
            try {
                List<PrivacyItem> list3 = listDistinct;
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    z3 = false;
                } else {
                    Iterator<T> it4 = list3.iterator();
                    while (it4.hasNext()) {
                        if (((PrivacyItem) it4.next()).getPrivacyType() == PrivacyType.TYPE_LOCATION) {
                            z3 = true;
                            break;
                        }
                    }
                    z3 = false;
                }
                this.lastLocationIndicator = z3;
                this.lastLocationIndicatorWithSystem = z3 || z;
                this.lastLocationIndicatorWithBackround = z3 || z2;
                this.lastLocationIndicatorWithSystemAndBackround = z3 || z || z2;
                if (activeAppOps.isEmpty()) {
                    z4 = false;
                } else {
                    Iterator it5 = activeAppOps.iterator();
                    while (it5.hasNext()) {
                        if (((AppOpItem) it5.next()).getCode() == 42) {
                            break;
                        }
                    }
                    z4 = false;
                }
                this.lastHighPowerLocationOp = z4;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return listDistinct;
    }

    public final int getUidImportance(int i) {
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : this.activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.uid == i) {
                return runningAppProcessInfo.importance;
            }
        }
        return this.activityManager.getUidImportance(i);
    }

    public final UserTracker.Callback getUserTrackerCallback$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.userTrackerCallback;
    }

    public final boolean isSystemApp(int i, int i2, String str) {
        UserHandle userHandleForUid = UserHandle.getUserHandleForUid(i2);
        Iterator<UserInfo> it = this.userTracker.getUserProfiles().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getUserHandle(), userHandleForUid)) {
                z = true;
            }
        }
        if (!z) {
            return true;
        }
        String strOpToPermission = AppOpsManager.opToPermission(i);
        int permissionFlags = this.packageManager.getPermissionFlags(strOpToPermission, str, userHandleForUid);
        return PermissionChecker.checkPermissionForPreflight(this.context, strOpToPermission, -1, i2, str) == 0 ? (permissionFlags & 256) == 0 : (permissionFlags & 512) == 0;
    }

    public final void logLocationIndicatorEvent(boolean z, boolean z2, LocationIndicatorEvent locationIndicatorEvent, LocationIndicatorEvent locationIndicatorEvent2, LocationAccumulatedLogger.LocationLogType locationLogType) {
        if (z != z2) {
            UiEventLogger uiEventLogger = this.uiEventLogger;
            if (!z2) {
                locationIndicatorEvent = locationIndicatorEvent2;
            }
            uiEventLogger.log(locationIndicatorEvent);
            if (locationLogType == null) {
                return;
            }
            this.locationAccumulatedLogger.logForType(locationLogType, z2);
        }
    }

    public final void onCurrentProfilesChanged() {
        List<UserInfo> userProfiles = this.userTracker.getUserProfiles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userProfiles, 10));
        Iterator<T> it = userProfiles.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
        }
        this.logger.logCurrentProfilesChanged(arrayList);
        dispatchOnPrivacyItemsChanged();
    }

    public final void setListeningStateLocked() {
        boolean z = this.callback != null && (this.micCameraAvailable || this.locationAvailable);
        if (this.listening == z) {
            return;
        }
        this.listening = z;
        if (z) {
            this.locationAccumulatedLogger.startLogging();
            ((AppOpsControllerImpl) this.appOpsController).addCallback(OPS, this.appOpsCallback);
            this.userTracker.addCallback(this.userTrackerCallback, this.bgExecutor);
            onCurrentProfilesChanged();
            return;
        }
        AppOpsController appOpsController = this.appOpsController;
        int[] iArr = OPS;
        AppOpsPrivacyItemMonitor$appOpsCallback$1 appOpsPrivacyItemMonitor$appOpsCallback$1 = this.appOpsCallback;
        AppOpsControllerImpl appOpsControllerImpl = (AppOpsControllerImpl) appOpsController;
        appOpsControllerImpl.getClass();
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (appOpsControllerImpl.mCallbacksByCode.contains(iArr[i])) {
                ((Set) appOpsControllerImpl.mCallbacksByCode.get(iArr[i])).remove(appOpsPrivacyItemMonitor$appOpsCallback$1);
            }
        }
        appOpsControllerImpl.mCallbacks.remove(appOpsPrivacyItemMonitor$appOpsCallback$1);
        if (appOpsControllerImpl.mCallbacks.isEmpty()) {
            appOpsControllerImpl.setListening(false);
        }
        this.userTracker.removeCallback(this.userTrackerCallback);
    }

    public final boolean shouldDisplayLocationOp(AppOpItem appOpItem) {
        if (this.locationAvailable) {
            if (appOpItem.getCode() == 1) {
                boolean zIsSystemApp = isSystemApp(appOpItem.getCode(), appOpItem.getUid(), appOpItem.getPackageName());
                boolean z = false;
                boolean z2 = getUidImportance(appOpItem.getUid()) > 125;
                if (zIsSystemApp) {
                    synchronized (this.lock) {
                        this.hasSystemLocationAccess = true;
                    }
                }
                if (z2) {
                    synchronized (this.lock) {
                        this.hasBackgroundLocationAccess = true;
                    }
                }
                if (!zIsSystemApp && !z2) {
                    z = true;
                }
                if (!z) {
                    return z;
                }
                synchronized (this.lock) {
                    this.hasNonSystemForegroundLocationAccess = true;
                }
                return z;
            }
            if (appOpItem.getCode() == 42) {
                synchronized (this.lock) {
                    this.hasHighPowerLocationAccess = true;
                }
                return true;
            }
        }
        return true;
    }

    @Override // com.android.systemui.privacy.PrivacyItemMonitor
    public void startListening(PrivacyItemMonitor.Callback callback) {
        synchronized (this.lock) {
            this.callback = callback;
            setListeningStateLocked();
        }
    }

    public final void stopListening() {
        synchronized (this.lock) {
            this.callback = null;
            setListeningStateLocked();
        }
    }

    public final PrivacyItem toPrivacyItemLocked(AppOpItem appOpItem) {
        PrivacyType privacyType;
        int code = appOpItem.getCode();
        if (!(ArraysKt___ArraysKt.contains(OPS_LOCATION, code) ? this.locationAvailable : ArraysKt___ArraysKt.contains(OPS_MIC_CAMERA, code) ? this.micCameraAvailable : false)) {
            return null;
        }
        int code2 = appOpItem.getCode();
        if (code2 == 1) {
            privacyType = PrivacyType.TYPE_LOCATION;
        } else if (code2 == 136) {
            privacyType = PrivacyType.TYPE_MICROPHONE;
        } else {
            if (code2 != 26) {
                if (code2 != 27 && code2 != 100) {
                    if (code2 != 101) {
                        if (code2 != 120 && code2 != 121) {
                            return null;
                        }
                    }
                }
                privacyType = PrivacyType.TYPE_MICROPHONE;
            }
            privacyType = PrivacyType.TYPE_CAMERA;
        }
        return new PrivacyItem(privacyType, new PrivacyApplication(appOpItem.getPackageName(), appOpItem.getUid()), appOpItem.getTimeStartedElapsed(), appOpItem.mIsDisabled);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes3.dex */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final int[] getOPS() {
            return AppOpsPrivacyItemMonitor.OPS;
        }

        public final int[] getOPS_LOCATION() {
            return AppOpsPrivacyItemMonitor.OPS_LOCATION;
        }

        public final int[] getOPS_MIC_CAMERA() {
            return AppOpsPrivacyItemMonitor.OPS_MIC_CAMERA;
        }

        public final int[] getUSER_INDEPENDENT_OPS() {
            return AppOpsPrivacyItemMonitor.USER_INDEPENDENT_OPS;
        }

        private Companion() {
        }
    }
}
