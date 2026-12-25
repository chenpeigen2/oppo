package com.oplus.systemui.qs.widget;

import android.app.IActivityManager;
import android.app.IForegroundServiceObserver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.format.DateUtils;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusFgsManagerController extends IForegroundServiceObserver.Stub implements OplusThemeSystemUiDialog.ILifeCycleCallback {
    private static final long MIN_TIME_DURATION = 60000;
    private final OplusQSDetailInteractor detailInteractor;
    private boolean hasDialog;
    private int lastNumberOfVisiblePackages;
    private final IActivityManager mActivityManager;
    private final Context mContext;
    private final FgsListAdapter mFgsListAdapter;
    private boolean mInitialized;
    private final Executor mMainExecutor;
    private int mOriFgsNum;
    private final PackageManager mPackageManager;
    private ArrayMap<UserPackage, RunningApp> mRunningApps;
    private final SystemClock mSystemClock;
    private int mUserId;
    private final Set<OnNumberOfPackagesChangedListener> onNumberOfPackagesChangedListeners;
    private final UserTracker userTracker;
    private final OplusFgsManagerController$userTrackerCallback$1 userTrackerCallback;
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusFgsManagerController";
    private final Executor mBackgroundExecutor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
    private final Object mLock = new Object();
    private final Map<UserPackage, StartTimeAndTokens> mRunningServiceTokens = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class FgsListAdapter implements DetailAdapter, OplusQSDetailItems.Callback {
        private OplusQSDetailItems mDetailItems;
        public /* synthetic */ OplusFgsManagerController this$0;

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            OplusQSDetailItems oplusQSDetailItemsConvertOrInflate = OplusQSDetailItems.convertOrInflate(context, viewGroup, z);
            this.mDetailItems = oplusQSDetailItemsConvertOrInflate;
            if (oplusQSDetailItemsConvertOrInflate != null) {
                oplusQSDetailItemsConvertOrInflate.setTagSuffix("FgsManager");
            }
            OplusQSDetailItems oplusQSDetailItems = this.mDetailItems;
            if (oplusQSDetailItems != null) {
                oplusQSDetailItems.setCallback(this);
            }
            OplusQSDetailItems oplusQSDetailItems2 = this.mDetailItems;
            if (oplusQSDetailItems2 != null) {
                Integer numValueOf = Integer.valueOf(R.string.qs_label_apps_in_background);
                oplusQSDetailItems2.mActiveTitle = null;
                oplusQSDetailItems2.mAvailableTitle = numValueOf;
                oplusQSDetailItems2.mAvailableRefreshTitle = null;
            }
            int i = OplusDarkModeUtil.isNightMode(context) ? R.drawable.oplus_qs_fs_detail_dark : R.drawable.oplus_qs_fs_detail_light;
            OplusQSDetailItems oplusQSDetailItems3 = this.mDetailItems;
            if (oplusQSDetailItems3 != null) {
                oplusQSDetailItems3.setEmptyState(i, R.string.qs_label_no_forground_service);
            }
            return this.mDetailItems;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public DetailAdapter.DetailHeightType getDetailHeightType() {
            return DetailAdapter.DetailHeightType.IMMUTABLE_ONE;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public int getMetricsCategory() {
            return 404;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return OplusFgsManagerController.TAG;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            return this.this$0.mContext.getString(R.string.qs_title_foreground_service);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
        public void onDetailItemClick(OplusQSDetailItems.Item item) {
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
        public void onDetailItemDisconnect(OplusQSDetailItems.Item item) {
            OplusFgsManagerController oplusFgsManagerController = this.this$0;
            RunningApp runningApp = (RunningApp) (item != null ? item.tag : null);
            oplusFgsManagerController.stopPackage(runningApp.getUserId(), runningApp.getPackageName());
            QsStatisticUtil.collectShortcutsCenterEvent$default(oplusFgsManagerController.mContext, "stop_fgs_click", null, 12);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final void onDismiss() {
            OplusFgsManagerController oplusFgsManagerController = this.this$0;
            oplusFgsManagerController.setHasDialog(false);
            oplusFgsManagerController.onStop();
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final void onShow() {
            OplusFgsManagerController oplusFgsManagerController = this.this$0;
            oplusFgsManagerController.setHasDialog(true);
            oplusFgsManagerController.onStart();
        }

        public final void updateItems() {
            if (this.mDetailItems == null) {
                return;
            }
            Object obj = this.this$0.mLock;
            OplusFgsManagerController oplusFgsManagerController = this.this$0;
            synchronized (obj) {
                try {
                    List<RunningApp> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(oplusFgsManagerController.mRunningApps.values()), new OplusFgsManagerController$getRunningApps$lambda$12$$inlined$sortedByDescending$1(1));
                    ArrayList arrayList = new ArrayList();
                    for (RunningApp runningApp : listSortedWith) {
                        OplusQSDetailItems.Item item = new OplusQSDetailItems.Item();
                        item.tag = runningApp;
                        item.tint = true;
                        item.icon = new TileIcon(runningApp.getIcon());
                        item.line1 = runningApp.getAppLabel();
                        ((SystemClockImpl) oplusFgsManagerController.mSystemClock).getClass();
                        item.line2 = DateUtils.formatDuration(Math.max(android.os.SystemClock.elapsedRealtime() - runningApp.getTimeStarted(), OplusFgsManagerController.MIN_TIME_DURATION), 20);
                        String string = null;
                        Integer numValueOf = runningApp.getUiControl() == UIControl.HIDE_BUTTON ? null : Integer.valueOf(R.string.fgs_manager_app_item_stop_button_label);
                        if (numValueOf != null) {
                            string = oplusFgsManagerController.mContext.getString(numValueOf.intValue());
                        }
                        item.action = string;
                        item.viewType = 0;
                        arrayList.add(item);
                    }
                    OplusQSDetailItems oplusQSDetailItems = this.mDetailItems;
                    if (oplusQSDetailItems != null) {
                        oplusQSDetailItems.setListItems(0, arrayList, true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnNumberOfPackagesChangedListener {
        void onNumberOfPackagesChanged(int i);

        default void onRunningAppsChanged(List<RunningApp> list) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StartTimeAndTokens {
        public final long startTime;
        private final SystemClock systemClock;
        private final Set<IBinder> tokens;

        public StartTimeAndTokens(SystemClock systemClock) {
            this.systemClock = systemClock;
            ((SystemClockImpl) systemClock).getClass();
            this.startTime = android.os.SystemClock.elapsedRealtime();
            this.tokens = new LinkedHashSet();
        }

        public final void addToken(IBinder iBinder) {
            this.tokens.add(iBinder);
        }

        public final SystemClock component1() {
            return this.systemClock;
        }

        public final StartTimeAndTokens copy(SystemClock systemClock) {
            return new StartTimeAndTokens(systemClock);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StartTimeAndTokens) && Intrinsics.areEqual(this.systemClock, ((StartTimeAndTokens) obj).systemClock);
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final SystemClock getSystemClock() {
            return this.systemClock;
        }

        public final Set<IBinder> getTokens() {
            return this.tokens;
        }

        public final int hashCode() {
            return this.systemClock.hashCode();
        }

        public final boolean isEmpty() {
            return this.tokens.isEmpty();
        }

        public final void removeToken(IBinder iBinder) {
            this.tokens.remove(iBinder);
        }

        public String toString() {
            return "StartTimeAndTokens(systemClock=" + this.systemClock + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class TileIcon extends QSTile.Icon {
        private final Drawable mDrawable;

        public TileIcon(Drawable drawable) {
            this.mDrawable = drawable;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public Drawable getDrawable(Context context) {
            return this.mDrawable;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UIControl {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UIControl[] $VALUES;
        public static final UIControl HIDE_BUTTON;
        public static final UIControl HIDE_ENTRY;
        public static final UIControl NORMAL;

        static {
            UIControl uIControl = new UIControl(DumpHandler.PRIORITY_ARG_NORMAL, 0);
            NORMAL = uIControl;
            UIControl uIControl2 = new UIControl("HIDE_BUTTON", 1);
            HIDE_BUTTON = uIControl2;
            UIControl uIControl3 = new UIControl("HIDE_ENTRY", 2);
            HIDE_ENTRY = uIControl3;
            UIControl[] uIControlArr = {uIControl, uIControl2, uIControl3};
            $VALUES = uIControlArr;
            $ENTRIES = EnumEntriesKt.enumEntries(uIControlArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static UIControl valueOf(String str) {
            return (UIControl) Enum.valueOf(UIControl.class, str);
        }

        public static UIControl[] values() {
            return (UIControl[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UserPackage {
        private final String packageName;
        private UIControl uiControl;
        public boolean uiControlInitialized;
        private final Lazy uid$delegate;
        public final int userId;

        /* renamed from: $r8$lambda$-uOABHAF3udHFGYxM9cpHW17e3I, reason: not valid java name */
        public static int m10450$r8$lambda$uOABHAF3udHFGYxM9cpHW17e3I(OplusFgsManagerController oplusFgsManagerController, UserPackage userPackage) {
            try {
                return oplusFgsManagerController.mPackageManager.getPackageUidAsUser(userPackage.packageName, userPackage.userId);
            } catch (PackageManager.NameNotFoundException unused) {
                return 0;
            }
        }

        public UserPackage(int i, String str) {
            this.userId = i;
            this.packageName = str;
            OplusFgsManagerController$UserPackage$$ExternalSyntheticLambda0 oplusFgsManagerController$UserPackage$$ExternalSyntheticLambda0 = new OplusFgsManagerController$UserPackage$$ExternalSyntheticLambda0();
            oplusFgsManagerController$UserPackage$$ExternalSyntheticLambda0.f$0 = OplusFgsManagerController.this;
            oplusFgsManagerController$UserPackage$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            this.uid$delegate = LazyKt__LazyJVMKt.lazy(oplusFgsManagerController$UserPackage$$ExternalSyntheticLambda0);
            this.uiControl = UIControl.NORMAL;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof UserPackage)) {
                return false;
            }
            UserPackage userPackage = (UserPackage) obj;
            return Intrinsics.areEqual(userPackage.packageName, this.packageName) && userPackage.userId == this.userId;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final UIControl getUiControl() {
            if (!this.uiControlInitialized) {
                updateUiControl();
            }
            return this.uiControl;
        }

        public final int getUid() {
            return ((Number) this.uid$delegate.getValue()).intValue();
        }

        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.userId), this.packageName);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void updateUiControl() {
            /*
                r3 = this;
                boolean r0 = r3.uiControlInitialized
                if (r0 != 0) goto L56
                com.oplus.systemui.qs.widget.OplusFgsManagerController r0 = com.oplus.systemui.qs.widget.OplusFgsManagerController.this
                android.app.IActivityManager r1 = com.oplus.systemui.qs.widget.OplusFgsManagerController.access$getMActivityManager$p(r0)
                int r2 = r3.getUid()
                int r1 = r1.getBackgroundRestrictionExemptionReason(r2)
                r2 = 10
                if (r1 == r2) goto L3f
                r2 = 11
                if (r1 == r2) goto L3f
                r2 = 51
                if (r1 == r2) goto L3c
                r2 = 63
                if (r1 == r2) goto L3c
                r2 = 300(0x12c, float:4.2E-43)
                if (r1 == r2) goto L3f
                r2 = 318(0x13e, float:4.46E-43)
                if (r1 == r2) goto L3f
                r2 = 320(0x140, float:4.48E-43)
                if (r1 == r2) goto L3f
                r2 = 55
                if (r1 == r2) goto L3f
                r2 = 56
                if (r1 == r2) goto L3f
                switch(r1) {
                    case 322: goto L3f;
                    case 323: goto L3f;
                    case 324: goto L3f;
                    default: goto L39;
                }
            L39:
                com.oplus.systemui.qs.widget.OplusFgsManagerController$UIControl r1 = com.oplus.systemui.qs.widget.OplusFgsManagerController.UIControl.NORMAL
                goto L41
            L3c:
                com.oplus.systemui.qs.widget.OplusFgsManagerController$UIControl r1 = com.oplus.systemui.qs.widget.OplusFgsManagerController.UIControl.HIDE_ENTRY
                goto L41
            L3f:
                com.oplus.systemui.qs.widget.OplusFgsManagerController$UIControl r1 = com.oplus.systemui.qs.widget.OplusFgsManagerController.UIControl.HIDE_BUTTON
            L41:
                r3.uiControl = r1
                java.lang.String r1 = r3.packageName
                android.content.Context r0 = com.oplus.systemui.qs.widget.OplusFgsManagerController.access$getMContext$p(r0)
                boolean r0 = com.oplusos.systemui.common.utils.AppInfoUtil.isSystemApk(r0, r1)
                if (r0 == 0) goto L53
                com.oplus.systemui.qs.widget.OplusFgsManagerController$UIControl r0 = com.oplus.systemui.qs.widget.OplusFgsManagerController.UIControl.HIDE_ENTRY
                r3.uiControl = r0
            L53:
                r0 = 1
                r3.uiControlInitialized = r0
            L56:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.widget.OplusFgsManagerController.UserPackage.updateUiControl():void");
        }
    }

    public OplusFgsManagerController(Context context, Executor executor, SystemClock systemClock, OplusQSDetailInteractor.Factory factory, IActivityManager iActivityManager, PackageManager packageManager, UserTracker userTracker) {
        this.mContext = context;
        this.mMainExecutor = executor;
        this.mSystemClock = systemClock;
        this.mActivityManager = iActivityManager;
        this.mPackageManager = packageManager;
        this.userTracker = userTracker;
        this.mUserId = context.getUserId();
        FgsListAdapter fgsListAdapter = new FgsListAdapter();
        fgsListAdapter.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFgsListAdapter = fgsListAdapter;
        this.detailInteractor = factory.create(fgsListAdapter);
        this.mRunningApps = new ArrayMap<>();
        OplusFgsManagerController$userTrackerCallback$1 oplusFgsManagerController$userTrackerCallback$1 = new OplusFgsManagerController$userTrackerCallback$1();
        oplusFgsManagerController$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = oplusFgsManagerController$userTrackerCallback$1;
        this.onNumberOfPackagesChangedListeners = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getNumRunningPackagesLocked() {
        Set<UserPackage> setKeySet = this.mRunningServiceTokens.keySet();
        int i = 0;
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return 0;
        }
        for (UserPackage userPackage : setKeySet) {
            if (userPackage.getUiControl() != UIControl.HIDE_ENTRY && this.mUserId == userPackage.getUserId() && (i = i + 1) < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        return i;
    }

    private final void onRunningAppsChanged() {
        Iterator<T> it = this.onNumberOfPackagesChangedListeners.iterator();
        while (it.hasNext()) {
            ((OnNumberOfPackagesChangedListener) it.next()).onRunningAppsChanged(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(this.mRunningApps.values()), new OplusFgsManagerController$getRunningApps$lambda$12$$inlined$sortedByDescending$1(3)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopPackage(int i, String str) {
        try {
            this.mActivityManager.stopAppForUser(str, i);
        } catch (RemoteException e) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("stopPackage exception: ", e.getMessage()), null, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAppItemsLocked() {
        if (this.hasDialog) {
            updateRunningApps();
            Executor executor = this.mMainExecutor;
            OplusFgsManagerController$init$1$1 oplusFgsManagerController$init$1$1 = new OplusFgsManagerController$init$1$1(2);
            oplusFgsManagerController$init$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(oplusFgsManagerController$init$1$1);
            if (this.hasDialog) {
                onRunningAppsChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateNumberOfVisibleRunningPackagesLocked(int i) {
        this.lastNumberOfVisiblePackages = i;
        for (OnNumberOfPackagesChangedListener onNumberOfPackagesChangedListener : this.onNumberOfPackagesChangedListeners) {
            Executor executor = this.mBackgroundExecutor;
            OplusFgsManagerController$updateNumberOfVisibleRunningPackagesLocked$1$1 oplusFgsManagerController$updateNumberOfVisibleRunningPackagesLocked$1$1 = new OplusFgsManagerController$updateNumberOfVisibleRunningPackagesLocked$1$1();
            oplusFgsManagerController$updateNumberOfVisibleRunningPackagesLocked$1$1.$it = onNumberOfPackagesChangedListener;
            oplusFgsManagerController$updateNumberOfVisibleRunningPackagesLocked$1$1.$numberPackages = i;
            VarHandle.storeStoreFence();
            executor.execute(oplusFgsManagerController$updateNumberOfVisibleRunningPackagesLocked$1$1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateRunningApps() {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.widget.OplusFgsManagerController.updateRunningApps():void");
    }

    public final void addOnNumberOfPackagesChangedListener(OnNumberOfPackagesChangedListener onNumberOfPackagesChangedListener) {
        synchronized (this.mLock) {
            this.onNumberOfPackagesChangedListeners.add(onNumberOfPackagesChangedListener);
            onNumberOfPackagesChangedListener.onNumberOfPackagesChanged(getNumRunningPackagesLocked());
            onNumberOfPackagesChangedListener.onRunningAppsChanged(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(this.mRunningApps.values()), new OplusFgsManagerController$getRunningApps$lambda$12$$inlined$sortedByDescending$1(2)));
        }
    }

    public final DetailAdapter getDetailAdapter() {
        return this.mFgsListAdapter;
    }

    public final boolean getMInitialized() {
        return this.mInitialized;
    }

    public final int getNumRunningPackages() {
        int numRunningPackagesLocked;
        synchronized (this.mLock) {
            numRunningPackagesLocked = getNumRunningPackagesLocked();
        }
        return numRunningPackagesLocked;
    }

    public final Set<OnNumberOfPackagesChangedListener> getOnNumberOfPackagesChangedListeners() {
        return this.onNumberOfPackagesChangedListeners;
    }

    public final List<RunningApp> getRunningApps() {
        List<RunningApp> listSortedWith;
        synchronized (this.mLock) {
            updateRunningApps();
            listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(this.mRunningApps.values()), new OplusFgsManagerController$getRunningApps$lambda$12$$inlined$sortedByDescending$1(0));
        }
        return listSortedWith;
    }

    public final void init() {
        synchronized (this.mLock) {
            if (this.mInitialized) {
                return;
            }
            Executor executor = this.mBackgroundExecutor;
            OplusFgsManagerController$init$1$1 oplusFgsManagerController$init$1$1 = new OplusFgsManagerController$init$1$1(0);
            oplusFgsManagerController$init$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(oplusFgsManagerController$init$1$1);
            this.userTracker.addCallback(this.userTrackerCallback, this.mBackgroundExecutor);
            this.mInitialized = true;
        }
    }

    public final boolean isFgsShow() {
        return this.mOriFgsNum > 0;
    }

    public void onForegroundStateChanged(IBinder iBinder, String str, int i, boolean z) {
        synchronized (this.mLock) {
            int numRunningPackagesLocked = getNumRunningPackagesLocked();
            String str2 = TAG;
            LogUtil.i$default(LogUtil.TAG_QS, str2, "onForegroundStateChanged: " + str + " " + i + " " + z + " " + numRunningPackagesLocked, null, 8);
            UserPackage userPackage = new UserPackage(i, str);
            if (this.mUserId != i) {
                this.mUserId = i;
                this.mRunningServiceTokens.clear();
                this.mOriFgsNum = 0;
            }
            Map<UserPackage, StartTimeAndTokens> map = this.mRunningServiceTokens;
            if (z) {
                StartTimeAndTokens startTimeAndTokens = map.get(userPackage);
                if (startTimeAndTokens == null) {
                    startTimeAndTokens = new StartTimeAndTokens(this.mSystemClock);
                    map.put(userPackage, startTimeAndTokens);
                }
                startTimeAndTokens.addToken(iBinder);
            } else {
                StartTimeAndTokens startTimeAndTokens2 = map.get(userPackage);
                if (startTimeAndTokens2 != null) {
                    startTimeAndTokens2.removeToken(iBinder);
                    if (startTimeAndTokens2.isEmpty()) {
                        this.mRunningServiceTokens.remove(userPackage);
                    }
                }
            }
            int numRunningPackagesLocked2 = getNumRunningPackagesLocked();
            LogUtil.i$default(LogUtil.TAG_QS, str2, "onForegroundStateChanged numPackagesAfter: " + numRunningPackagesLocked2, null, 8);
            if (numRunningPackagesLocked2 != numRunningPackagesLocked) {
                this.mOriFgsNum = numRunningPackagesLocked2;
                updateNumberOfVisibleRunningPackagesLocked(numRunningPackagesLocked2);
            }
            updateAppItemsLocked();
        }
    }

    @Override // com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog.ILifeCycleCallback
    public void onStart() {
        Executor executor = this.mBackgroundExecutor;
        OplusFgsManagerController$init$1$1 oplusFgsManagerController$init$1$1 = new OplusFgsManagerController$init$1$1(1);
        oplusFgsManagerController$init$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(oplusFgsManagerController$init$1$1);
    }

    @Override // com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog.ILifeCycleCallback
    public void onStop() {
    }

    public final void removeOnNumberOfPackagesChangedListener(OnNumberOfPackagesChangedListener onNumberOfPackagesChangedListener) {
        synchronized (this.mLock) {
            this.onNumberOfPackagesChangedListeners.remove(onNumberOfPackagesChangedListener);
        }
    }

    public final void setHasDialog(boolean z) {
        this.hasDialog = z;
    }

    public final void setMInitialized(boolean z) {
        this.mInitialized = z;
    }

    public final void showDetail() {
        this.detailInteractor.show(null);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class RunningApp {
        private CharSequence appLabel;
        private Drawable icon;
        private final String packageName;
        public boolean stopped;
        public final long timeStarted;
        private final UIControl uiControl;
        public final int userId;

        public RunningApp(int i, String str, long j, UIControl uIControl) {
            this.userId = i;
            this.packageName = str;
            this.timeStarted = j;
            this.uiControl = uIControl;
            this.appLabel = "";
        }

        public final String component2() {
            return this.packageName;
        }

        public final UIControl component4() {
            return this.uiControl;
        }

        public final RunningApp copy(int i, String str, long j, UIControl uIControl) {
            return new RunningApp(i, str, j, uIControl);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RunningApp)) {
                return false;
            }
            RunningApp runningApp = (RunningApp) obj;
            return this.userId == runningApp.userId && Intrinsics.areEqual(this.packageName, runningApp.packageName) && this.timeStarted == runningApp.timeStarted && this.uiControl == runningApp.uiControl;
        }

        public final CharSequence getAppLabel() {
            return this.appLabel;
        }

        public final Drawable getIcon() {
            return this.icon;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final boolean getStopped() {
            return this.stopped;
        }

        public final long getTimeStarted() {
            return this.timeStarted;
        }

        public final UIControl getUiControl() {
            return this.uiControl;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return this.uiControl.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, 31, this.packageName), 31, this.timeStarted);
        }

        public final void setAppLabel(CharSequence charSequence) {
            this.appLabel = charSequence;
        }

        public final void setIcon(Drawable drawable) {
            this.icon = drawable;
        }

        public final void setStopped(boolean z) {
            this.stopped = z;
        }

        public String toString() {
            String str = this.packageName;
            UIControl uIControl = this.uiControl;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(this.userId, "RunningApp(userId=", ", packageName=", str, ", timeStarted=");
            sbM.append(this.timeStarted);
            sbM.append(", uiControl=");
            sbM.append(uIControl);
            sbM.append(")");
            return sbM.toString();
        }

        public RunningApp(int i, String str, long j, UIControl uIControl, CharSequence charSequence, Drawable drawable) {
            this(i, str, j, uIControl);
            this.appLabel = charSequence;
            this.icon = drawable;
        }
    }
}
