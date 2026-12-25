package com.android.systemui.qs.external;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Icon;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import android.service.quicksettings.IQSService;
import android.service.quicksettings.Tile;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArrayMap;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.external.TileLifecycleManager;
import com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tile.TileServicesEx;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.wm.shell.common.split.SplitLayout;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class TileServices extends IQSService.Stub {
    static final int DEFAULT_MAX_BOUND = 20;
    private static final int META_DATA_QUERY_FLAGS = 794752;
    static final int REDUCED_MAX_BOUND = 1;
    private static final Comparator<TileServiceManager> SERVICE_SORT = new TileServices$$ExternalSyntheticLambda3();
    private static final String TAG = "TileServices";
    private final DelayableExecutor mBackgroundExecutor;
    private final BroadcastDispatcher mBroadcastDispatcher;
    private final CommandQueue mCommandQueue;
    private final Context mContext;
    private final CustomTileAddedRepository mCustomTileAddedRepository;
    private final Provider mHandlerProvider;
    private final QSHost mHost;
    private final KeyguardStateController mKeyguardStateController;
    private final Handler mMainHandler;
    private final PackageManagerAdapter mPackageManagerAdapter;
    private final PanelInteractor mPanelInteractor;
    private final CommandQueue.Callbacks mRequestListeningCallback;
    private final StatusBarIconController mStatusBarIconController;
    private final TileLifecycleManager.Factory mTileLifecycleManagerFactory;
    private TileServicesEx mTileServicesEx;
    private final UserTracker mUserTracker;
    private final ArrayMap<CustomTileInterface, TileServiceManager> mServices = new ArrayMap<>();
    private final SparseArrayMap<ComponentName, CustomTileInterface> mTiles = new SparseArrayMap<>();
    private final ArrayMap<IBinder, CustomTileInterface> mTokenMap = new ArrayMap<>();
    private int mMaxBound = 20;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.external.TileServices$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ TileServices this$0;
        public /* synthetic */ String val$slot;
        public /* synthetic */ StatusBarIcon val$statusIcon;

        @Override // java.lang.Runnable
        public final void run() {
            StatusBarIconController statusBarIconController = this.this$0.mStatusBarIconController;
            String strConcat = this.val$slot;
            StatusBarIcon statusBarIcon = this.val$statusIcon;
            StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
            statusBarIconControllerImpl.getClass();
            if (statusBarIcon == null) {
                if (!strConcat.endsWith("__external")) {
                    strConcat = strConcat.concat("__external");
                }
                statusBarIconControllerImpl.removeAllIconsForSlot(strConcat, false);
            } else {
                if (!strConcat.endsWith("__external")) {
                    strConcat = strConcat.concat("__external");
                }
                statusBarIconControllerImpl.setIcon(strConcat, StatusBarIconHolder.fromIcon(statusBarIcon));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.external.TileServices$2, reason: invalid class name */
    public final class AnonymousClass2 implements CommandQueue.Callbacks {
        public /* synthetic */ TileServices this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void requestTileServiceListeningState(ComponentName componentName) {
            Handler handler = this.this$0.mMainHandler;
            TileServices$$ExternalSyntheticLambda0 tileServices$$ExternalSyntheticLambda0 = new TileServices$$ExternalSyntheticLambda0(1);
            tileServices$$ExternalSyntheticLambda0.f$0 = this;
            tileServices$$ExternalSyntheticLambda0.f$1 = componentName;
            VarHandle.storeStoreFence();
            handler.post(tileServices$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
            super.setBiometricContextListener(iBiometricContextListener);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
            super.setQsTiles(strArr);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
            super.setSplitscreenFocus(z);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
            super.setTopAppHidesStatusBar(z);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
            super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
        }
    }

    public TileServices(QSHost qSHost, Provider provider, BroadcastDispatcher broadcastDispatcher, PackageManagerAdapter packageManagerAdapter, UserTracker userTracker, KeyguardStateController keyguardStateController, CommandQueue commandQueue, StatusBarIconController statusBarIconController, PanelInteractor panelInteractor, TileLifecycleManager.Factory factory, CustomTileAddedRepository customTileAddedRepository, TileServicesEx tileServicesEx, DelayableExecutor delayableExecutor) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRequestListeningCallback = anonymousClass2;
        this.mHost = qSHost;
        this.mKeyguardStateController = keyguardStateController;
        this.mContext = qSHost.getContext();
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mPackageManagerAdapter = packageManagerAdapter;
        this.mHandlerProvider = provider;
        this.mMainHandler = (Handler) provider.get();
        this.mUserTracker = userTracker;
        this.mCommandQueue = commandQueue;
        this.mStatusBarIconController = statusBarIconController;
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass2);
        this.mPanelInteractor = panelInteractor;
        this.mTileLifecycleManagerFactory = factory;
        this.mCustomTileAddedRepository = customTileAddedRepository;
        this.mBackgroundExecutor = delayableExecutor;
        if (tileServicesEx != null) {
            this.mTileServicesEx = tileServicesEx;
            tileServicesEx.create(this);
        }
    }

    private String availableTileComponents() {
        StringBuilder sb = new StringBuilder("[");
        synchronized (this.mServices) {
            ArrayMap<IBinder, CustomTileInterface> arrayMap = this.mTokenMap;
            TileServices$$ExternalSyntheticLambda2 tileServices$$ExternalSyntheticLambda2 = new TileServices$$ExternalSyntheticLambda2();
            tileServices$$ExternalSyntheticLambda2.f$0 = sb;
            VarHandle.storeStoreFence();
            arrayMap.forEach(tileServices$$ExternalSyntheticLambda2);
        }
        sb.append("]");
        return sb.toString();
    }

    private String getStatusBarIconSlotName(ComponentName componentName) {
        return componentName.getClassName();
    }

    private CustomTileInterface getTileForUserAndComponent(int i, ComponentName componentName) {
        CustomTileInterface customTileInterface;
        synchronized (this.mServices) {
            customTileInterface = (CustomTileInterface) this.mTiles.get(i, componentName);
        }
        return customTileInterface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$availableTileComponents$1(StringBuilder sb, IBinder iBinder, CustomTileInterface customTileInterface) {
        sb.append(iBinder.toString());
        sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        sb.append(customTileInterface.getComponent().flattenToShortString());
        sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        sb.append(customTileInterface.getUser());
        sb.append(",");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$destroy$2(TileServiceManager tileServiceManager) {
        tileServiceManager.setBindAllowed(false);
        ((BroadcastDispatcher) DependencyEx.sDependency.getDependency(BroadcastDispatcher.class)).unregisterReceiver(tileServiceManager.mUninstallReceiver);
        tileServiceManager.mStateManager.handleDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$freeService$0(String str) {
        StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) this.mStatusBarIconController;
        statusBarIconControllerImpl.getClass();
        if (!str.endsWith("__external")) {
            str = str.concat("__external");
        }
        statusBarIconControllerImpl.removeAllIconsForSlot(str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$3(TileServiceManager tileServiceManager, TileServiceManager tileServiceManager2) {
        return -Integer.compare(tileServiceManager.getBindPriority(), tileServiceManager2.getBindPriority());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestListening(ComponentName componentName) {
        synchronized (this.mServices) {
            try {
                int userId = this.mUserTracker.getUserId();
                CustomTileInterface tileForUserAndComponent = getTileForUserAndComponent(userId, componentName);
                if (tileForUserAndComponent == null) {
                    Log.d(TAG, "Couldn't find tile for " + componentName + "(" + userId + ")");
                    return;
                }
                TileServiceManager tileServiceManager = this.mServices.get(tileForUserAndComponent);
                if (tileServiceManager == null) {
                    Log.e(TAG, "No TileServiceManager found in requestListening for tile " + tileForUserAndComponent.getTileSpec());
                } else if (tileServiceManager.mStateManager.isActiveTile()) {
                    tileServiceManager.setBindRequested(true);
                    tileServiceManager.mListeningFromRequest.set(true);
                    tileServiceManager.mStateManager.onStartListening();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int verifyCaller(CustomTileInterface customTileInterface) {
        try {
            int uid = this.mPackageManagerAdapter.getServiceInfo(customTileInterface.getComponent(), META_DATA_QUERY_FLAGS, customTileInterface.getUser()).getUid();
            if (Binder.getCallingUid() == uid) {
                return uid;
            }
            throw new SecurityException("Component outside caller's uid");
        } catch (RemoteException e) {
            throw new SecurityException(e);
        }
    }

    public boolean bindAppWhenListening(ComponentName componentName) {
        TileServicesEx tileServicesEx = this.mTileServicesEx;
        return tileServicesEx == null || tileServicesEx.bindAppWhenListening(componentName);
    }

    public void destroy() {
        synchronized (this.mServices) {
            this.mServices.values().forEach(new TileServices$$ExternalSyntheticLambda1());
        }
        TileServicesEx tileServicesEx = this.mTileServicesEx;
        if (tileServicesEx != null) {
            tileServicesEx.getClass();
        }
        this.mCommandQueue.removeCallback(this.mRequestListeningCallback);
    }

    public void freeService(CustomTileInterface customTileInterface, TileServiceManager tileServiceManager) {
        synchronized (this.mServices) {
            int i = 0;
            try {
                tileServiceManager.setBindAllowed(false);
                tileServiceManager.setBindAllowed(false);
                ((BroadcastDispatcher) DependencyEx.sDependency.getDependency(BroadcastDispatcher.class)).unregisterReceiver(tileServiceManager.mUninstallReceiver);
                tileServiceManager.mStateManager.handleDestroy();
                this.mServices.remove(customTileInterface);
                this.mTokenMap.remove(tileServiceManager.getToken());
                this.mTiles.delete(customTileInterface.getUser(), customTileInterface.getComponent());
                TileServicesEx tileServicesEx = this.mTileServicesEx;
                if (tileServicesEx != null) {
                    tileServicesEx.onTileRemove((CustomTile) customTileInterface);
                }
                String statusBarIconSlotName = getStatusBarIconSlotName(customTileInterface.getComponent());
                Handler handler = this.mMainHandler;
                TileServices$$ExternalSyntheticLambda0 tileServices$$ExternalSyntheticLambda0 = new TileServices$$ExternalSyntheticLambda0(i);
                tileServices$$ExternalSyntheticLambda0.f$0 = this;
                tileServices$$ExternalSyntheticLambda0.f$1 = statusBarIconSlotName;
                VarHandle.storeStoreFence();
                handler.post(tileServices$$ExternalSyntheticLambda0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public QSHost getHost() {
        return this.mHost;
    }

    public Tile getTile(ComponentName componentName) {
        CustomTileInterface tileForUserAndComponent = getTileForUserAndComponent(this.mUserTracker.getUserId(), componentName);
        if (tileForUserAndComponent != null) {
            return tileForUserAndComponent.getQsTile();
        }
        Log.e(TAG, "Tile for componentName " + componentName + "not found");
        return null;
    }

    public CustomTileInterface getTileForToken(IBinder iBinder) {
        CustomTileInterface customTileInterface;
        synchronized (this.mServices) {
            customTileInterface = this.mTokenMap.get(iBinder);
        }
        return customTileInterface;
    }

    public TileServiceManager getTileWrapper(CustomTileInterface customTileInterface) {
        ComponentName component = customTileInterface.getComponent();
        int user = customTileInterface.getUser();
        TileServiceManager tileServiceManagerOnCreateTileService = onCreateTileService(component, this.mBroadcastDispatcher);
        synchronized (this.mServices) {
            try {
                this.mServices.put(customTileInterface, tileServiceManagerOnCreateTileService);
                this.mTiles.add(user, component, customTileInterface);
                this.mTokenMap.put(tileServiceManagerOnCreateTileService.getToken(), customTileInterface);
                TileServicesEx tileServicesEx = this.mTileServicesEx;
                if (tileServicesEx != null) {
                    tileServicesEx.onTileAddOrChange((CustomTile) customTileInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        tileServiceManagerOnCreateTileService.mStarted = true;
        TileLifecycleManager tileLifecycleManager = tileServiceManagerOnCreateTileService.mStateManager;
        ComponentName component2 = tileLifecycleManager.getComponent();
        int userId = tileLifecycleManager.getUserId();
        CustomTileAddedRepository customTileAddedRepository = tileServiceManagerOnCreateTileService.mCustomTileAddedRepository;
        if (!customTileAddedRepository.isTileAdded(component2, userId)) {
            customTileAddedRepository.setTileAdded(component2, userId, true);
            tileLifecycleManager.onTileAdded();
            tileLifecycleManager.flushMessagesAndUnbind();
        }
        return tileServiceManagerOnCreateTileService;
    }

    public boolean isLocked() {
        return ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing;
    }

    public boolean isSecure() {
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        return keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing;
    }

    public TileServiceManager onCreateTileService(ComponentName componentName, BroadcastDispatcher broadcastDispatcher) {
        Handler handler = (Handler) this.mHandlerProvider.get();
        UserTracker userTracker = this.mUserTracker;
        return new TileServiceManager(this, handler, userTracker, this.mCustomTileAddedRepository, this.mTileLifecycleManagerFactory.create(new Intent("android.service.quicksettings.action.QS_TILE").setComponent(componentName), userTracker.getUserHandle()));
    }

    public void onDialogHidden(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            TileServiceManager tileServiceManager = this.mServices.get(tileForToken);
            Objects.requireNonNull(tileServiceManager);
            tileServiceManager.setShowingDialog(false);
            tileForToken.onDialogHidden();
        }
    }

    public void onPackageReplace(ComponentName componentName) {
        synchronized (this.mServices) {
            try {
                TileServicesEx tileServicesEx = this.mTileServicesEx;
                if (tileServicesEx != null) {
                    tileServicesEx.onTileAddOrChange(componentName);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onShowDialog(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            tileForToken.onDialogShown();
            ((PanelInteractorImpl) this.mPanelInteractor).forceCollapsePanels();
            TileServiceManager tileServiceManager = this.mServices.get(tileForToken);
            Objects.requireNonNull(tileServiceManager);
            tileServiceManager.setShowingDialog(true);
        }
    }

    public void onStartActivity(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            ((PanelInteractorImpl) this.mPanelInteractor).forceCollapsePanels();
        }
    }

    public void onStartSuccessful(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            synchronized (this.mServices) {
                TileServiceManager tileServiceManager = this.mServices.get(tileForToken);
                if (tileServiceManager != null && tileServiceManager.mStarted) {
                    tileServiceManager.mPendingBind = false;
                    tileForToken.refreshState();
                    return;
                }
                Log.e(TAG, "TileServiceManager not started for " + tileForToken.getComponent(), new IllegalStateException());
            }
        }
    }

    public void recalculateBindAllowance() {
        ArrayList arrayList;
        synchronized (this.mServices) {
            arrayList = new ArrayList(this.mServices.values());
        }
        int size = arrayList.size();
        if (size > this.mMaxBound) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (int i = 0; i < size; i++) {
                TileServiceManager tileServiceManager = (TileServiceManager) arrayList.get(i);
                if (tileServiceManager.mStateManager.hasPendingClick()) {
                    tileServiceManager.mPriority = Integer.MAX_VALUE;
                } else if (tileServiceManager.mShowingDialog) {
                    tileServiceManager.mPriority = SplitLayout.RESTING_DIM_LAYER;
                } else if (tileServiceManager.mJustBound) {
                    tileServiceManager.mPriority = 2147483645;
                } else if (tileServiceManager.mBindRequested) {
                    long j = jCurrentTimeMillis - tileServiceManager.mLastUpdate;
                    if (j > 2147483644) {
                        tileServiceManager.mPriority = 2147483644;
                    } else {
                        tileServiceManager.mPriority = (int) j;
                    }
                } else {
                    tileServiceManager.mPriority = Integer.MIN_VALUE;
                }
            }
            Collections.sort(arrayList, SERVICE_SORT);
        }
        int i2 = 0;
        while (i2 < this.mMaxBound && i2 < size) {
            ((TileServiceManager) arrayList.get(i2)).setBindAllowed(true);
            i2++;
        }
        while (i2 < size) {
            ((TileServiceManager) arrayList.get(i2)).setBindAllowed(false);
            i2++;
        }
    }

    public void refreshState(ComponentName componentName) {
        CustomTileInterface tileForUserAndComponent = getTileForUserAndComponent(this.mUserTracker.getUserId(), componentName);
        if (tileForUserAndComponent != null) {
            tileForUserAndComponent.refreshState();
        }
    }

    public void setListening(boolean z, ComponentName componentName, Context context) {
        TileServicesEx tileServicesEx = this.mTileServicesEx;
        if (tileServicesEx != null) {
            tileServicesEx.setListening(z, componentName, context);
        }
    }

    public void setMemoryPressure(boolean z) {
        this.mMaxBound = z ? 1 : 20;
        recalculateBindAllowance();
    }

    public boolean shouldDisableTile(ComponentName componentName) {
        TileServicesEx tileServicesEx = this.mTileServicesEx;
        return tileServicesEx != null && tileServicesEx.shouldDisableTile(componentName);
    }

    public void startActivity(CustomTileInterface customTileInterface, PendingIntent pendingIntent) {
        if (customTileInterface != null) {
            verifyCaller(customTileInterface);
            if (isLocked()) {
                ((SysuiStatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class)).setLeaveOpenOnKeyguardHide(false);
            }
            customTileInterface.startActivityAndCollapse(pendingIntent);
        }
    }

    public void startUnlockAndRun(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            tileForToken.startUnlockAndRun();
        }
    }

    public void updateCurrentStateIsNotDirty(ComponentName componentName) {
        TileServicesEx tileServicesEx = this.mTileServicesEx;
        if (tileServicesEx != null) {
            tileServicesEx.updateCurrentStateIsNotDirty(componentName);
        }
    }

    public void updateQsTile(Tile tile, IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            int iVerifyCaller = verifyCaller(tileForToken);
            synchronized (this.mServices) {
                TileServiceManager tileServiceManager = this.mServices.get(tileForToken);
                if (tileServiceManager != null && tileServiceManager.mStarted) {
                    tileServiceManager.mPendingBind = false;
                    tileServiceManager.setLastUpdate(System.currentTimeMillis());
                    tileForToken.updateTileState(tile, iVerifyCaller);
                    tileForToken.refreshState();
                    return;
                }
                Log.e(TAG, "TileServiceManager not started for " + tileForToken.getComponent(), new IllegalStateException());
            }
        }
    }

    public void updateStatusIcon(IBinder iBinder, Icon icon, String str) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            try {
                ComponentName component = tileForToken.getComponent();
                String packageName = component.getPackageName();
                UserHandle callingUserHandle = IQSService.Stub.getCallingUserHandle();
                if (this.mContext.getPackageManager().getPackageInfoAsUser(packageName, 0, callingUserHandle.getIdentifier()).applicationInfo.isSystemApp()) {
                    StatusBarIcon statusBarIcon = icon != null ? new StatusBarIcon(callingUserHandle, packageName, icon, 0, 0, str, StatusBarIcon.Type.SystemIcon) : null;
                    String statusBarIconSlotName = getStatusBarIconSlotName(component);
                    Handler handler = this.mMainHandler;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = this;
                    anonymousClass1.val$slot = statusBarIconSlotName;
                    anonymousClass1.val$statusIcon = statusBarIcon;
                    VarHandle.storeStoreFence();
                    handler.post(anonymousClass1);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }

    public void startActivity(IBinder iBinder, PendingIntent pendingIntent) {
        startActivity(getTileForToken(iBinder), pendingIntent);
    }

    public Tile getTile(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            return tileForToken.getQsTile();
        }
        StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder, "Tile for token ", "not found. Tiles in map: ");
        sbM.append(availableTileComponents());
        Log.e(TAG, sbM.toString());
        return null;
    }

    public void updateQsTile(ComponentName componentName, Tile tile) {
        CustomTileInterface tileForUserAndComponent = getTileForUserAndComponent(this.mUserTracker.getUserId(), componentName);
        if (tileForUserAndComponent != null) {
            tileForUserAndComponent.updateTileState(tile, -1);
            tileForUserAndComponent.refreshState();
        }
    }
}
