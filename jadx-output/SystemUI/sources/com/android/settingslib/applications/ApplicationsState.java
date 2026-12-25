package com.android.settingslib.applications;

import android.app.ActivityManager;
import android.app.Application;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageManager;
import android.content.pm.IPackageStatsObserver;
import android.content.pm.PackageManager;
import android.content.pm.PackageStats;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.UserHandle;
import android.os.UserManager;
import android.text.format.Formatter;
import android.util.SparseArray;
import com.android.settingslib.Utils;
import com.android.settingslib.internal.resource.InternalResourceLoadImpl;
import com.android.settingslib.utils.ThreadUtils;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.text.Collator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ApplicationsState {
    public static final AnonymousClass1 ALPHA_COMPARATOR = null;
    static ApplicationsState sInstance;
    public final ArrayList mActiveSessions;
    public final ArrayList mAppEntries;
    public final List mApplications;
    public final BackgroundHandler mBackgroundHandler;
    public final Context mContext;
    public String mCurComputingSizePkg;
    public int mCurComputingSizeUserId;
    public UUID mCurComputingSizeUuid;
    public long mCurId;
    public final SparseArray mEntriesMap;
    public final MainHandler mMainHandler;
    public final PackageManager mPm;
    public final StorageStatsManager mStats;
    public final HandlerThread mThread;
    public static final Object sLock = new Object();
    public static final Pattern REMOVE_DIACRITICALS_PATTERN = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
    public static boolean sAppIconCacheEnabled = false;
    public final ArrayList mSessions = new ArrayList();
    public final ArrayList mRebuildingSessions = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.applications.ApplicationsState$1, reason: invalid class name */
    public final class AnonymousClass1 implements Comparator {
        public Collator sCollator;

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            ApplicationInfo applicationInfo;
            int iCompare;
            AppEntry appEntry = (AppEntry) obj;
            AppEntry appEntry2 = (AppEntry) obj2;
            int iCompare2 = this.sCollator.compare(appEntry.label, appEntry2.label);
            if (iCompare2 != 0) {
                return iCompare2;
            }
            ApplicationInfo applicationInfo2 = appEntry.info;
            return (applicationInfo2 == null || (applicationInfo = appEntry2.info) == null || (iCompare = this.sCollator.compare(applicationInfo2.packageName, applicationInfo.packageName)) == 0) ? appEntry.info.uid - appEntry2.info.uid : iCompare;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class AppEntry {
        public final File apkFile;
        public long cacheSize;
        public long codeSize;
        public long dataSize;
        public long externalCacheSize;
        public long externalCodeSize;
        public long externalDataSize;
        public Drawable icon;
        public ApplicationInfo info;
        public final String label;
        public String labelDescription;
        String mProfileType;
        public boolean mounted;
        public String normalizedLabel;
        public long size;
        public long sizeLoadStart;
        public boolean sizeStale;

        public AppEntry(Context context, ApplicationInfo applicationInfo, long j) {
            File file = applicationInfo.sourceDir != null ? new File(applicationInfo.sourceDir) : null;
            this.apkFile = file;
            this.info = applicationInfo;
            this.size = -1L;
            this.sizeStale = true;
            if (this.label == null || !this.mounted) {
                if (file == null || !file.exists()) {
                    this.mounted = false;
                    this.label = this.info.packageName;
                } else {
                    this.mounted = true;
                    CharSequence charSequenceLoadLabel = this.info.loadLabel(context.getPackageManager());
                    this.label = charSequenceLoadLabel != null ? charSequenceLoadLabel.toString() : this.info.packageName;
                }
            }
            if (this.labelDescription == null) {
                ListeningExecutorService backgroundExecutor = ThreadUtils.getBackgroundExecutor();
                ApplicationsState$AppEntry$$ExternalSyntheticLambda0 applicationsState$AppEntry$$ExternalSyntheticLambda0 = new ApplicationsState$AppEntry$$ExternalSyntheticLambda0();
                applicationsState$AppEntry$$ExternalSyntheticLambda0.f$0 = this;
                applicationsState$AppEntry$$ExternalSyntheticLambda0.f$1 = context;
                VarHandle.storeStoreFence();
                ((MoreExecutors.ListeningDecorator) backgroundExecutor).submit((Runnable) applicationsState$AppEntry$$ExternalSyntheticLambda0);
            }
            UserManager userManager = UserManager.get(context);
            this.mProfileType = userManager.getUserInfo(UserHandle.getUserId(applicationInfo.uid)).userType;
            shouldShowInPersonalTab(userManager, applicationInfo.uid);
            UserHandle userHandleOf = UserHandle.of(UserHandle.getUserId(applicationInfo.uid));
            Object obj = ApplicationsState.sLock;
            if (userManager.isQuietModeEnabled(userHandleOf)) {
                userManager.getUserProperties(userHandleOf).getShowInQuietMode();
            }
        }

        public final boolean ensureIconLocked(Context context) {
            File file;
            Object obj = ApplicationsState.sLock;
            if (!FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS.equals(context.getPackageName()) && !ApplicationsState.sAppIconCacheEnabled) {
                if (this.icon == null) {
                    File file2 = this.apkFile;
                    if (file2 != null && file2.exists()) {
                        this.icon = Utils.getBadgedIcon(context, this.info);
                        return true;
                    }
                    this.mounted = false;
                    ConcurrentHashMap concurrentHashMap = InternalResourceLoadImpl.sResourceCacheMap;
                    this.icon = context.getDrawable(InternalResourceLoadImpl.getInternalId(context.getResources(), PresentationLockIconView.DRAWABLE_DEF_TYPE, "sym_app_on_sd_unavailable_icon"));
                    return false;
                }
                if (!this.mounted && (file = this.apkFile) != null && file.exists()) {
                    this.mounted = true;
                    this.icon = Utils.getBadgedIcon(context, this.info);
                    return true;
                }
            }
            return false;
        }

        public String getNormalizedLabel() {
            String str = this.normalizedLabel;
            if (str != null) {
                return str;
            }
            Object obj = ApplicationsState.sLock;
            String lowerCase = ApplicationsState.REMOVE_DIACRITICALS_PATTERN.matcher(Normalizer.normalize(this.label, Normalizer.Form.NFD)).replaceAll("").toLowerCase();
            this.normalizedLabel = lowerCase;
            return lowerCase;
        }

        public boolean shouldShowInPersonalTab(UserManager userManager, int i) {
            int userId = UserHandle.getUserId(i);
            return userId == ActivityManager.getCurrentUser() || userManager.getUserProperties(UserHandle.of(userId)).getShowInSettings() == 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BackgroundHandler extends Handler {
        public boolean mRunning;
        public final IPackageStatsObserver.Stub mStatsObserver;

        public BackgroundHandler(Looper looper) {
            super(looper);
            this.mStatsObserver = new IPackageStatsObserver.Stub() { // from class: com.android.settingslib.applications.ApplicationsState.BackgroundHandler.1
                public void onGetStatsCompleted(PackageStats packageStats, boolean z) {
                    boolean z2;
                    if (z) {
                        synchronized (ApplicationsState.this.mEntriesMap) {
                            try {
                                HashMap map = (HashMap) ApplicationsState.this.mEntriesMap.get(packageStats.userHandle);
                                if (map == null) {
                                    return;
                                }
                                AppEntry appEntry = (AppEntry) map.get(packageStats.packageName);
                                if (appEntry != null) {
                                    synchronized (appEntry) {
                                        try {
                                            appEntry.sizeStale = false;
                                            appEntry.sizeLoadStart = 0L;
                                            long j = packageStats.externalCodeSize + packageStats.externalObbSize;
                                            long j2 = packageStats.externalDataSize + packageStats.externalMediaSize;
                                            ApplicationsState applicationsState = ApplicationsState.this;
                                            long j3 = packageStats.codeSize;
                                            long j4 = packageStats.dataSize;
                                            long j5 = packageStats.cacheSize;
                                            long j6 = ((j3 + j4) - j5) + j + j2;
                                            if (appEntry.size == j6 && appEntry.cacheSize == j5 && appEntry.codeSize == j3 && appEntry.dataSize == j4 && appEntry.externalCodeSize == j && appEntry.externalDataSize == j2 && appEntry.externalCacheSize == packageStats.externalCacheSize) {
                                                z2 = false;
                                            } else {
                                                appEntry.size = j6;
                                                appEntry.cacheSize = j5;
                                                appEntry.codeSize = j3;
                                                appEntry.dataSize = j4;
                                                appEntry.externalCodeSize = j;
                                                appEntry.externalDataSize = j2;
                                                appEntry.externalCacheSize = packageStats.externalCacheSize;
                                                ApplicationsState.m5348$$Nest$mgetSizeStr(applicationsState, j6);
                                                ApplicationsState.m5348$$Nest$mgetSizeStr(ApplicationsState.this, (packageStats.codeSize + packageStats.dataSize) - packageStats.cacheSize);
                                                ApplicationsState.m5348$$Nest$mgetSizeStr(ApplicationsState.this, packageStats.externalCodeSize + packageStats.externalDataSize + packageStats.externalCacheSize + packageStats.externalMediaSize + packageStats.externalObbSize);
                                                z2 = true;
                                            }
                                        } finally {
                                        }
                                    }
                                    if (z2) {
                                        ApplicationsState.this.mMainHandler.sendMessage(ApplicationsState.this.mMainHandler.obtainMessage(4, packageStats.packageName));
                                    }
                                }
                                String str = ApplicationsState.this.mCurComputingSizePkg;
                                if (str != null && str.equals(packageStats.packageName)) {
                                    BackgroundHandler backgroundHandler = BackgroundHandler.this;
                                    ApplicationsState applicationsState2 = ApplicationsState.this;
                                    if (applicationsState2.mCurComputingSizeUserId == packageStats.userHandle) {
                                        applicationsState2.mCurComputingSizePkg = null;
                                        backgroundHandler.sendEmptyMessage(7);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            };
        }

        public final void getCombinedSessionFlags(List list) {
            synchronized (ApplicationsState.this.mEntriesMap) {
                try {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:178:0x0340  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void handleMessage(android.os.Message r19) {
            /*
                Method dump skipped, instructions count: 888
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.applications.ApplicationsState.BackgroundHandler.handleMessage(android.os.Message):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MainHandler extends Handler {
        public MainHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            synchronized (ApplicationsState.this.mEntriesMap) {
            }
            int i = 0;
            switch (message.what) {
                case 1:
                    if (message.obj != null) {
                        Status$$ExternalSyntheticBUOutline0.m();
                        return;
                    }
                    ArrayList arrayList = ApplicationsState.this.mActiveSessions;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((WeakReference) obj).get() != null) {
                            Status$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                    }
                    return;
                case 2:
                    ArrayList arrayList2 = ApplicationsState.this.mActiveSessions;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        if (((WeakReference) obj2).get() != null) {
                            Status$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                    }
                    return;
                case 3:
                    ArrayList arrayList3 = ApplicationsState.this.mActiveSessions;
                    int size3 = arrayList3.size();
                    while (i < size3) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        if (((WeakReference) obj3).get() != null) {
                            Status$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                    }
                    return;
                case 4:
                    ArrayList arrayList4 = ApplicationsState.this.mActiveSessions;
                    int size4 = arrayList4.size();
                    while (i < size4) {
                        Object obj4 = arrayList4.get(i);
                        i++;
                        if (((WeakReference) obj4).get() != null) {
                            Status$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                    }
                    return;
                case 5:
                    ArrayList arrayList5 = ApplicationsState.this.mActiveSessions;
                    int size5 = arrayList5.size();
                    while (i < size5) {
                        Object obj5 = arrayList5.get(i);
                        i++;
                        if (((WeakReference) obj5).get() != null) {
                            Status$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                    }
                    return;
                case 6:
                    ArrayList arrayList6 = ApplicationsState.this.mActiveSessions;
                    int size6 = arrayList6.size();
                    while (i < size6) {
                        Object obj6 = arrayList6.get(i);
                        i++;
                        if (((WeakReference) obj6).get() != null) {
                            Status$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                    }
                    return;
                case 7:
                    ArrayList arrayList7 = ApplicationsState.this.mActiveSessions;
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        if (((WeakReference) obj7).get() != null) {
                            Status$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                    }
                    return;
                case 8:
                    ArrayList arrayList8 = ApplicationsState.this.mActiveSessions;
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        if (((WeakReference) obj8).get() != null) {
                            Status$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: -$$Nest$mgetEntryLocked, reason: not valid java name */
    public static void m5347$$Nest$mgetEntryLocked(ApplicationsState applicationsState, ApplicationInfo applicationInfo) {
        int userId = UserHandle.getUserId(applicationInfo.uid);
        HashMap map = (HashMap) applicationsState.mEntriesMap.get(userId);
        AppEntry appEntry = map != null ? (AppEntry) map.get(applicationInfo.packageName) : null;
        if (appEntry != null) {
            if (appEntry.info != applicationInfo) {
                appEntry.info = applicationInfo;
                return;
            }
            return;
        }
        Context context = applicationsState.mContext;
        long j = applicationsState.mCurId;
        applicationsState.mCurId = 1 + j;
        AppEntry appEntry2 = new AppEntry(context, applicationInfo, j);
        HashMap map2 = (HashMap) applicationsState.mEntriesMap.get(userId);
        if (map2 != null) {
            map2.put(applicationInfo.packageName, appEntry2);
            applicationsState.mAppEntries.add(appEntry2);
        }
    }

    /* renamed from: -$$Nest$mgetSizeStr, reason: not valid java name */
    public static void m5348$$Nest$mgetSizeStr(ApplicationsState applicationsState, long j) {
        if (j >= 0) {
            Formatter.formatFileSize(applicationsState.mContext, j);
        }
    }

    /* renamed from: -$$Nest$smhasFlag, reason: not valid java name */
    public static boolean m5349$$Nest$smhasFlag(int i, int i2) {
        return (i & i2) != 0;
    }

    static {
        Collator.getInstance();
        VarHandle.storeStoreFence();
    }

    public ApplicationsState(Application application) {
        new Configuration();
        this.mEntriesMap = new SparseArray();
        this.mAppEntries = new ArrayList();
        this.mApplications = new ArrayList();
        this.mCurId = 1L;
        new HashMap();
        this.mActiveSessions = new ArrayList();
        this.mMainHandler = new MainHandler(Looper.getMainLooper());
        this.mContext = application;
        this.mPm = application.getPackageManager();
        UserManager userManager = (UserManager) application.getSystemService(UserManager.class);
        this.mStats = (StorageStatsManager) application.getSystemService(StorageStatsManager.class);
        for (int i : userManager.getProfileIdsWithDisabled(UserHandle.myUserId())) {
            this.mEntriesMap.put(i, new HashMap());
        }
        HandlerThread handlerThread = new HandlerThread("ApplicationsState.Loader");
        this.mThread = handlerThread;
        handlerThread.start();
        this.mBackgroundHandler = new BackgroundHandler(handlerThread.getLooper());
        synchronized (this.mEntriesMap) {
            try {
                this.mEntriesMap.wait(1L);
            } catch (InterruptedException unused) {
            }
        }
    }

    public static ApplicationsState getInstance(Application application, IPackageManager iPackageManager) {
        ApplicationsState applicationsState;
        synchronized (sLock) {
            try {
                if (sInstance == null) {
                    sInstance = new ApplicationsState(application);
                }
                applicationsState = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return applicationsState;
    }

    public static void setAppIconCacheEnabled(boolean z) {
        sAppIconCacheEnabled = z;
    }

    public void clearEntries() {
        for (int i = 0; i < this.mEntriesMap.size(); i++) {
            ((HashMap) this.mEntriesMap.valueAt(i)).clear();
        }
        this.mAppEntries.clear();
    }

    public Looper getBackgroundLooper() {
        return this.mThread.getLooper();
    }

    public void setInterestingConfigChanges(InterestingConfigChanges interestingConfigChanges) {
    }
}
