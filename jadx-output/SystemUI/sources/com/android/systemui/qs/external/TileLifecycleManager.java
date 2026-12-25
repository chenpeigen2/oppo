package com.android.systemui.qs.external;

import android.app.ActivityManager;
import android.app.compat.CompatChanges;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IDeviceIdleController;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.DeviceConfig;
import android.service.quicksettings.IQSService;
import android.service.quicksettings.IQSTileService;
import android.util.ArraySet;
import android.util.Log;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.base.BaseBinderCacheManager;
import java.lang.invoke.VarHandle;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class TileLifecycleManager extends BroadcastReceiver implements IQSTileService, ServiceConnection, IBinder.DeathRecipient {
    private static final long ACTIVE_TILE_BIND_RETRY_DELAY = 1000;
    private static final long DEFAULT_BIND_RETRY_DELAY = 1000;
    private static final long LOW_MEMORY_BIND_RETRY_DELAY = 20000;
    private static final int MAX_BIND_RETRIES = 5;
    private static final String META_DATA_OPLUS_TILE = "oplus.quicksettings.qs_tile";
    private static final int META_DATA_QUERY_FLAGS = 794752;
    private static final int MSG_ON_ADDED = 0;
    private static final int MSG_ON_CLICK = 2;
    private static final int MSG_ON_REMOVED = 1;
    private static final int MSG_ON_STOP_LISTENING = 4;
    private static final int MSG_ON_UNLOCK_COMPLETE = 3;
    private static final String PROPERTY_TILE_SERVICE_ONCLICK_ALLOW_LIST_DURATION = "property_tile_service_onclick_allow_list_duration";
    private static final String TAG = "TileLifecycleManager";
    private static final String TILES = "tiles_prefs";
    private static final long TILE_SERVICE_ONCLICK_ALLOW_LIST_DEFAULT_DURATION_MS = 15000;
    private AtomicBoolean isDeathRebindScheduled;
    private final ActivityManager mActivityManager;
    private int mBindTryCount;
    private AtomicBoolean mBound;
    private final BroadcastDispatcher mBroadcastDispatcher;
    private TileChangeListener mChangeListener;
    private IBinder mClickBinder;
    private final Context mContext;
    private final boolean mDebug = true;
    private final DeviceConfig.OnPropertiesChangedListener mDeviceConfigChangedListener;
    private AtomicBoolean mDeviceConfigChangedListenerRegistered;
    private final IDeviceIdleController mDeviceIdleController;
    private final DelayableExecutor mExecutor;
    private final Handler mHandler;
    private final Intent mIntent;
    private AtomicBoolean mIsBound;
    private long mLastRebind;
    private boolean mListening;
    private volatile Optional<QSTileServiceWrapper> mOptionalWrapper;
    private final PackageManagerAdapter mPackageManagerAdapter;
    private AtomicBoolean mPackageReceiverRegistered;
    private final AtomicBoolean mPackageReplaceReceiverRegistered;
    private Set<Integer> mQueuedMessages;
    private Consumer<Void> mServiceConnectedListener;
    private final SystemClock mSystemClock;
    private long mTempAllowFgsLaunchDuration;
    private final IBinder mToken;
    private AtomicBoolean mUnbindImmediate;
    private final UserHandle mUser;
    private AtomicBoolean mUserReceiverRegistered;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        TileLifecycleManager create(Intent intent, UserHandle userHandle);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface TileChangeListener {
    }

    public TileLifecycleManager(Handler handler, Context context, IQSService iQSService, PackageManagerAdapter packageManagerAdapter, BroadcastDispatcher broadcastDispatcher, Intent intent, UserHandle userHandle, ActivityManager activityManager, IDeviceIdleController iDeviceIdleController, DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, SystemClock systemClock) {
        Binder binder = new Binder();
        this.mToken = binder;
        this.mQueuedMessages = new ArraySet();
        this.mOptionalWrapper = Optional.empty();
        this.isDeathRebindScheduled = new AtomicBoolean(false);
        this.mBound = new AtomicBoolean(false);
        this.mPackageReceiverRegistered = new AtomicBoolean(false);
        this.mUserReceiverRegistered = new AtomicBoolean(false);
        this.mUnbindImmediate = new AtomicBoolean(false);
        this.mIsBound = new AtomicBoolean(false);
        this.mTempAllowFgsLaunchDuration = TILE_SERVICE_ONCLICK_ALLOW_LIST_DEFAULT_DURATION_MS;
        this.mDeviceConfigChangedListenerRegistered = new AtomicBoolean(false);
        this.mPackageReplaceReceiverRegistered = new AtomicBoolean(false);
        this.mLastRebind = 0L;
        this.mContext = context;
        this.mHandler = handler;
        this.mIntent = intent;
        intent.putExtra("service", iQSService.asBinder());
        intent.putExtra("token", binder);
        int currentUserId = OsBinderCacheUtils.getCurrentUserId();
        if (userHandle.getIdentifier() != currentUserId) {
            this.mUser = new UserHandle(currentUserId);
            LogUtil.Proxy.w(TAG, "The userId error user=" + userHandle + ",currentUserId=" + currentUserId);
        } else {
            this.mUser = userHandle;
        }
        this.mExecutor = delayableExecutor2;
        this.mSystemClock = systemClock;
        this.mPackageManagerAdapter = packageManagerAdapter;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mActivityManager = activityManager;
        this.mDeviceIdleController = iDeviceIdleController;
        TileLifecycleManager$$ExternalSyntheticLambda10 tileLifecycleManager$$ExternalSyntheticLambda10 = new TileLifecycleManager$$ExternalSyntheticLambda10();
        tileLifecycleManager$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceConfigChangedListener = tileLifecycleManager$$ExternalSyntheticLambda10;
        LogUtil.Proxy.d(TAG, "Creating " + intent + " " + this.mUser);
    }

    private boolean bindServices() {
        boolean zIsChangeEnabled = CompatChanges.isChangeEnabled(241766793L, this.mIntent.getComponent().getPackageName(), this.mUser);
        UserHandle userHandle = this.mUser;
        if (zIsChangeEnabled) {
            LogUtil.Proxy.d(TAG, "bindServices return because isChangeEnabled true " + userHandle.getIdentifier());
            return this.mContext.bindServiceAsUser(this.mIntent, this, 33554465, this.mUser);
        }
        LogUtil.Proxy.d(TAG, "bindServices return because isChangeEnabled false " + userHandle.getIdentifier());
        return this.mContext.bindServiceAsUser(this.mIntent, this, 34603041, this.mUser);
    }

    private boolean checkComponentState() {
        if (isPackageAvailable() && isComponentAvailable()) {
            return true;
        }
        startPackageListening();
        return false;
    }

    private void freeWrapper() {
        if (this.mOptionalWrapper.isPresent()) {
            try {
                Optional<QSTileServiceWrapper> optional = this.mOptionalWrapper;
                TileLifecycleManager$$ExternalSyntheticLambda15 tileLifecycleManager$$ExternalSyntheticLambda15 = new TileLifecycleManager$$ExternalSyntheticLambda15();
                tileLifecycleManager$$ExternalSyntheticLambda15.f$0 = this;
                VarHandle.storeStoreFence();
                optional.ifPresent(tileLifecycleManager$$ExternalSyntheticLambda15);
            } catch (NoSuchElementException unused) {
                LogUtil.Proxy.w(TAG, "Trying to unlink not linked recipient for component" + this.mIntent.getComponent().flattenToShortString());
            }
            this.mOptionalWrapper = Optional.empty();
        }
    }

    private long getRebindDelay() {
        long j;
        ((SystemClockImpl) this.mSystemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.mActivityManager.getMemoryInfo(memoryInfo);
        if (memoryInfo.lowMemory) {
            LogUtil.Proxy.i(TAG, "getRebindDelay: Rebinding when lowMemory");
            j = LOW_MEMORY_BIND_RETRY_DELAY;
        } else {
            if (jCurrentTimeMillis - this.mLastRebind < 1000) {
            }
            isActiveTile();
            this.mLastRebind = jCurrentTimeMillis;
            j = 1000;
        }
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "Rebinding with a delay=", " - ");
        sbM.append(getComponent());
        LogUtil.Proxy.i(TAG, sbM.toString());
        return j;
    }

    private void handleDeath() {
        if (this.mIsBound.get()) {
            DelayableExecutor delayableExecutor = this.mExecutor;
            TileLifecycleManager$$ExternalSyntheticLambda1 tileLifecycleManager$$ExternalSyntheticLambda1 = new TileLifecycleManager$$ExternalSyntheticLambda1(1);
            tileLifecycleManager$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(tileLifecycleManager$$ExternalSyntheticLambda1);
        }
    }

    private void handlePendingMessages() {
        ArraySet arraySet;
        synchronized (this.mQueuedMessages) {
            arraySet = new ArraySet(this.mQueuedMessages);
            this.mQueuedMessages.clear();
        }
        if (arraySet.contains(0)) {
            LogUtil.Proxy.d(TAG, "Handling pending onAdded " + getComponent());
            onTileAdded();
        }
        if (this.mListening) {
            LogUtil.Proxy.d(TAG, "Handling pending onStartListening " + getComponent());
            onStartListening();
        }
        if (arraySet.contains(2)) {
            LogUtil.Proxy.d(TAG, "Handling pending onClick " + getComponent());
            if (this.mListening) {
                onClick(this.mClickBinder);
            } else {
                LogUtil.Proxy.w(TAG, "Managed to get click on non-listening state... " + getComponent());
            }
        }
        if (arraySet.contains(3)) {
            LogUtil.Proxy.d(TAG, "Handling pending onUnlockComplete " + getComponent());
            if (this.mListening) {
                onUnlockComplete();
            } else {
                LogUtil.Proxy.w(TAG, "Managed to get unlock on non-listening state... " + getComponent());
            }
        }
        int i = 4;
        if (arraySet.contains(4)) {
            LogUtil.Proxy.d(TAG, "Handling pending onStopListening " + getComponent());
            if (this.mListening) {
                onStopListening();
            } else {
                LogUtil.Proxy.w(TAG, "Trying to stop listening when not listening " + getComponent());
            }
        }
        if (arraySet.contains(1)) {
            LogUtil.Proxy.d(TAG, "Handling pending onRemoved " + getComponent());
            if (this.mListening) {
                LogUtil.Proxy.w(TAG, "Managed to get remove in listening state... " + getComponent());
                onStopListening();
            }
            onTileRemoved();
        }
        DelayableExecutor delayableExecutor = this.mExecutor;
        TileLifecycleManager$$ExternalSyntheticLambda1 tileLifecycleManager$$ExternalSyntheticLambda1 = new TileLifecycleManager$$ExternalSyntheticLambda1(i);
        tileLifecycleManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(tileLifecycleManager$$ExternalSyntheticLambda1);
    }

    private boolean isComponentAvailable() {
        ServiceInfo serviceInfo;
        this.mIntent.getComponent().getPackageName();
        try {
            serviceInfo = this.mPackageManagerAdapter.getServiceInfo(this.mIntent.getComponent(), 0, this.mUser.getIdentifier());
            if (serviceInfo == null) {
                LogUtil.Proxy.d(TAG, "Can't find component " + this.mIntent.getComponent());
            }
        } catch (RemoteException unused) {
        }
        return serviceInfo != null;
    }

    private static boolean isNotNullAndFailedAction(Optional<QSTileServiceWrapper> optional, Predicate<QSTileServiceWrapper> predicate) {
        Objects.requireNonNull(predicate);
        new TileLifecycleManager$$ExternalSyntheticLambda5().f$0 = predicate;
        VarHandle.storeStoreFence();
        return !((Boolean) optional.map(r0).orElse(Boolean.TRUE)).booleanValue();
    }

    private static boolean isNullOrFailedAction(Optional<QSTileServiceWrapper> optional, Predicate<QSTileServiceWrapper> predicate) {
        Objects.requireNonNull(predicate);
        new TileLifecycleManager$$ExternalSyntheticLambda5().f$0 = predicate;
        VarHandle.storeStoreFence();
        return !((Boolean) optional.map(r0).orElse(Boolean.FALSE)).booleanValue();
    }

    private boolean isPackageAvailable() {
        String packageName = this.mIntent.getComponent().getPackageName();
        try {
            this.mPackageManagerAdapter.mPackageManager.getPackageInfoAsUser(packageName, 0, this.mUser.getIdentifier());
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            LogUtil.Proxy.d(TAG, "Package not available: " + packageName, e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flushMessagesAndUnbind$1() {
        this.mUnbindImmediate.set(true);
        lambda$executeSetBindService$2(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$freeWrapper$8(QSTileServiceWrapper qSTileServiceWrapper) {
        qSTileServiceWrapper.mService.asBinder().unlinkToDeath(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleDeath$4() {
        if (this.mBound.get()) {
            lambda$executeSetBindService$2(true);
        }
        this.isDeathRebindScheduled.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleDeath$5() {
        if (this.mIsBound.get()) {
            LogUtil.Proxy.d(TAG, "handleDeath " + getComponent());
            unbindService();
            if (this.mBound.get() && checkComponentState() && this.isDeathRebindScheduled.compareAndSet(false, true)) {
                DelayableExecutor delayableExecutor = this.mExecutor;
                TileLifecycleManager$$ExternalSyntheticLambda1 tileLifecycleManager$$ExternalSyntheticLambda1 = new TileLifecycleManager$$ExternalSyntheticLambda1(3);
                tileLifecycleManager$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                delayableExecutor.executeDelayed(tileLifecycleManager$$ExternalSyntheticLambda1, getRebindDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handlePendingMessages$3() {
        if (this.mUnbindImmediate.get()) {
            this.mUnbindImmediate.set(false);
            lambda$executeSetBindService$2(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(DeviceConfig.Properties properties) {
        if ("systemui".equals(properties.getNamespace())) {
            this.mTempAllowFgsLaunchDuration = properties.getLong(PROPERTY_TILE_SERVICE_ONCLICK_ALLOW_LIST_DURATION, TILE_SERVICE_ONCLICK_ALLOW_LIST_DEFAULT_DURATION_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$onClick$7(IBinder iBinder, QSTileServiceWrapper qSTileServiceWrapper) {
        boolean z;
        try {
            this.mDeviceIdleController.addPowerSaveTempWhitelistApp(this.mIntent.getComponent().getPackageName(), this.mTempAllowFgsLaunchDuration, this.mUser.getIdentifier(), 329, "tile onclick");
        } catch (RemoteException e) {
            LogUtil.Proxy.d(TAG, "Caught exception trying to add client package to temp allow list", e);
        }
        qSTileServiceWrapper.getClass();
        try {
            qSTileServiceWrapper.mService.onClick(iBinder);
            z = true;
        } catch (Exception e2) {
            Log.d("IQSTileServiceWrapper", "Caught exception from TileService", e2);
            z = false;
        }
        LogUtil.Proxy.d(TAG, "wapper = " + this.mOptionalWrapper + ",onClick result :" + z);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReceive$6() {
        if (this.mBound.get()) {
            LogUtil.Proxy.d(TAG, "Trying to rebind " + getComponent());
            lambda$executeSetBindService$2(true);
        }
    }

    private void queueMessage(int i) {
        synchronized (this.mQueuedMessages) {
            this.mQueuedMessages.add(Integer.valueOf(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setBindService, reason: merged with bridge method [inline-methods] */
    public void lambda$executeSetBindService$2(boolean z) {
        if (this.mBound.get() && this.mUnbindImmediate.get()) {
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setBindService: bind= ", " mBound.get()=", z);
            sbM.append(this.mBound.get());
            sbM.append(" mUnbindImmediate.get()=");
            sbM.append(this.mUnbindImmediate.get());
            LogUtil.Proxy.d(TAG, sbM.toString());
            this.mUnbindImmediate.set(false);
            return;
        }
        this.mBound.set(z);
        if (!z) {
            unbindService();
            return;
        }
        if (this.mDeviceConfigChangedListenerRegistered.compareAndSet(false, true)) {
            DeviceConfig.addOnPropertiesChangedListener("systemui", this.mExecutor, this.mDeviceConfigChangedListener);
            this.mTempAllowFgsLaunchDuration = DeviceConfig.getLong("systemui", PROPERTY_TILE_SERVICE_ONCLICK_ALLOW_LIST_DURATION, TILE_SERVICE_ONCLICK_ALLOW_LIST_DEFAULT_DURATION_MS);
        }
        if (this.mBindTryCount == 5) {
            startPackageListening();
            return;
        }
        if (checkComponentState()) {
            LogUtil.Proxy.d(TAG, "Binding service " + this.mIntent + " " + this.mUser);
            this.mBindTryCount = this.mBindTryCount + 1;
            try {
                this.mIsBound.compareAndSet(false, bindServices());
                if (!this.mIsBound.get()) {
                    LogUtil.Proxy.d(TAG, "Failed to bind to service");
                    this.mContext.unbindService(this);
                }
            } catch (SecurityException e) {
                LogUtil.Proxy.e(TAG, "Failed to bind to service", e);
                this.mIsBound.set(false);
            }
            if (this.mIsBound.get()) {
                ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getTileLifecycleManagerEx().startPackageReplaceListening(this, this.mPackageReplaceReceiverRegistered, this.mBroadcastDispatcher, this.mUser);
            }
        }
    }

    private void startPackageListening() {
        LogUtil.Proxy.d(TAG, "startPackageListening " + getComponent());
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        try {
            this.mPackageReceiverRegistered.set(true);
            this.mBroadcastDispatcher.registerReceiver(this, intentFilter, null, this.mUser);
        } catch (Exception e) {
            this.mPackageReceiverRegistered.set(false);
            LogUtil.Proxy.e(TAG, "Could not register package receiver " + getComponent(), e);
        }
        IntentFilter intentFilter2 = new IntentFilter("android.intent.action.USER_UNLOCKED");
        try {
            this.mUserReceiverRegistered.set(true);
            this.mBroadcastDispatcher.registerReceiverWithHandler(this, intentFilter2, this.mHandler, this.mUser);
        } catch (Exception e2) {
            this.mUserReceiverRegistered.set(false);
            LogUtil.Proxy.e(TAG, "Could not register unlock receiver " + getComponent(), e2);
        }
    }

    private void stopPackageListening() {
        LogUtil.Proxy.d(TAG, "stopPackageListening " + getComponent());
        if (this.mUserReceiverRegistered.compareAndSet(true, false)) {
            this.mBroadcastDispatcher.unregisterReceiver(this);
        }
        if (this.mPackageReceiverRegistered.compareAndSet(true, false)) {
            this.mBroadcastDispatcher.unregisterReceiver(this);
        }
    }

    private void unbindService() {
        LogUtil.Proxy.d(TAG, "Unbinding service " + this.mIntent + " " + this.mUser);
        this.mBindTryCount = 0;
        freeWrapper();
        if (this.mIsBound.get()) {
            try {
                this.mContext.unbindService(this);
            } catch (Exception e) {
                LogUtil.Proxy.e(TAG, "Failed to unbind service " + this.mIntent.getComponent().flattenToShortString(), e);
            }
            this.mIsBound.set(false);
        }
    }

    public IBinder asBinder() {
        return (IBinder) this.mOptionalWrapper.map(new TileLifecycleManager$$ExternalSyntheticLambda13()).orElse(null);
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        LogUtil.Proxy.d(TAG, "binderDeath " + getComponent());
        handleDeath();
    }

    public void executeSetBindService(boolean z) {
        DelayableExecutor delayableExecutor = this.mExecutor;
        TileLifecycleManager$$ExternalSyntheticLambda14 tileLifecycleManager$$ExternalSyntheticLambda14 = new TileLifecycleManager$$ExternalSyntheticLambda14();
        tileLifecycleManager$$ExternalSyntheticLambda14.f$0 = this;
        tileLifecycleManager$$ExternalSyntheticLambda14.f$1 = z;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(tileLifecycleManager$$ExternalSyntheticLambda14);
    }

    public void flushMessagesAndUnbind() {
        DelayableExecutor delayableExecutor = this.mExecutor;
        TileLifecycleManager$$ExternalSyntheticLambda1 tileLifecycleManager$$ExternalSyntheticLambda1 = new TileLifecycleManager$$ExternalSyntheticLambda1(2);
        tileLifecycleManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(tileLifecycleManager$$ExternalSyntheticLambda1);
    }

    public ComponentName getComponent() {
        return this.mIntent.getComponent();
    }

    public IBinder getToken() {
        return this.mToken;
    }

    public int getUserId() {
        return this.mUser.getIdentifier();
    }

    public void handleDestroy() {
        LogUtil.Proxy.d(TAG, "handleDestroy");
        if (this.mPackageReceiverRegistered.get() || this.mUserReceiverRegistered.get()) {
            stopPackageListening();
        }
        this.mChangeListener = null;
        DeviceConfig.OnPropertiesChangedListener onPropertiesChangedListener = this.mDeviceConfigChangedListener;
        if (onPropertiesChangedListener != null) {
            DeviceConfig.removeOnPropertiesChangedListener(onPropertiesChangedListener);
        }
        ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getTileLifecycleManagerEx().stopPackageReplaceListening(this, this.mPackageReplaceReceiverRegistered, this.mBroadcastDispatcher);
    }

    public boolean hasPendingClick() {
        boolean zContains;
        synchronized (this.mQueuedMessages) {
            zContains = this.mQueuedMessages.contains(2);
        }
        return zContains;
    }

    public boolean isActiveTile() {
        Bundle bundle;
        try {
            ServiceInfo serviceInfo = this.mPackageManagerAdapter.getServiceInfo(this.mIntent.getComponent(), META_DATA_QUERY_FLAGS, this.mUser.getIdentifier());
            if (serviceInfo != null && (bundle = serviceInfo.metaData) != null) {
                if (bundle.getBoolean("android.service.quicksettings.ACTIVE_TILE", false)) {
                    return true;
                }
            }
        } catch (RemoteException unused) {
        }
        return false;
    }

    public boolean isBound() {
        return this.mBound.get();
    }

    public boolean isOplusQsTile() throws PackageManager.NameNotFoundException {
        ServiceInfo serviceInfo;
        try {
            PackageManagerAdapter packageManagerAdapter = this.mPackageManagerAdapter;
            ComponentName component = this.mIntent.getComponent();
            packageManagerAdapter.getClass();
            BaseBinderCacheManager baseBinderCacheManager = (BaseBinderCacheManager) DependencyEx.sDependency.getDependency(BaseBinderCacheManager.class);
            if (baseBinderCacheManager == null || (serviceInfo = baseBinderCacheManager.getServiceInfoWithCache(component, META_DATA_QUERY_FLAGS)) == null) {
                serviceInfo = packageManagerAdapter.mPackageManager.getServiceInfo(component, META_DATA_QUERY_FLAGS);
            }
            Bundle bundle = serviceInfo.metaData;
            if (bundle != null) {
                if (bundle.getInt(META_DATA_OPLUS_TILE, 0) != 0) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public boolean isToggleableTile() {
        Bundle bundle;
        try {
            ServiceInfo serviceInfo = this.mPackageManagerAdapter.getServiceInfo(this.mIntent.getComponent(), META_DATA_QUERY_FLAGS, this.mUser.getIdentifier());
            if (serviceInfo != null && (bundle = serviceInfo.metaData) != null) {
                if (bundle.getBoolean("android.service.quicksettings.TOGGLEABLE_TILE", false)) {
                    return true;
                }
            }
        } catch (RemoteException unused) {
        }
        return false;
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        LogUtil.Proxy.d(TAG, "onBindingDied " + componentName);
        handleDeath();
    }

    public void onClick(IBinder iBinder) {
        StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder, "onClick ", " ");
        sbM.append(getComponent());
        sbM.append(" ");
        sbM.append(this.mUser);
        LogUtil.Proxy.d(TAG, sbM.toString());
        boolean zIsPresent = this.mOptionalWrapper.isPresent();
        Optional<QSTileServiceWrapper> optional = this.mOptionalWrapper;
        TileLifecycleManager$$ExternalSyntheticLambda16 tileLifecycleManager$$ExternalSyntheticLambda16 = new TileLifecycleManager$$ExternalSyntheticLambda16();
        tileLifecycleManager$$ExternalSyntheticLambda16.f$0 = this;
        tileLifecycleManager$$ExternalSyntheticLambda16.f$1 = iBinder;
        VarHandle.storeStoreFence();
        if (isNullOrFailedAction(optional, tileLifecycleManager$$ExternalSyntheticLambda16)) {
            boolean zHasPendingClick = hasPendingClick();
            this.mClickBinder = iBinder;
            queueMessage(2);
            if (!this.mBound.get() || zIsPresent || zHasPendingClick) {
                LogUtil.Proxy.d(TAG, "wapper = " + this.mOptionalWrapper + ",onClick result : failed, hasPendingClick:" + zHasPendingClick);
                handleDeath();
                return;
            }
            if (this.mOptionalWrapper.isPresent()) {
                handlePendingMessages();
                return;
            }
            LogUtil.Proxy.d(TAG, "onClick deferred until bound, skip handleDeath " + getComponent());
        }
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        executeSetBindService(false);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        TileChangeListener tileChangeListener;
        LogUtil.Proxy.d(TAG, "onReceive: " + intent);
        if ("android.intent.action.USER_UNLOCKED".equals(intent.getAction()) || Objects.equals(intent.getData().getEncodedSchemeSpecificPart(), this.mIntent.getComponent().getPackageName())) {
            int i = 0;
            if ("android.intent.action.PACKAGE_CHANGED".equals(intent.getAction()) && (tileChangeListener = this.mChangeListener) != null) {
                this.mIntent.getComponent();
                CustomTile customTile = (CustomTile) tileChangeListener;
                QSTileImpl.H h = customTile.mHandler;
                CustomTile$$ExternalSyntheticLambda0 customTile$$ExternalSyntheticLambda0 = new CustomTile$$ExternalSyntheticLambda0(i);
                customTile$$ExternalSyntheticLambda0.f$0 = customTile;
                VarHandle.storeStoreFence();
                h.post(customTile$$ExternalSyntheticLambda0);
            }
            if ("android.intent.action.PACKAGE_REPLACED".equals(intent.getAction())) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_STATUSBAR, TAG, "Package [" + this.mIntent.getComponent() + "] replaced, try rebind service: " + this.mIsBound);
                }
                if (this.mIsBound.get()) {
                    this.mBound.set(true);
                    this.mUnbindImmediate.set(false);
                }
                ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getTileLifecycleManagerEx().stopPackageReplaceListening(this, this.mPackageReplaceReceiverRegistered, this.mBroadcastDispatcher);
            }
            stopPackageListening();
            DelayableExecutor delayableExecutor = this.mExecutor;
            TileLifecycleManager$$ExternalSyntheticLambda1 tileLifecycleManager$$ExternalSyntheticLambda1 = new TileLifecycleManager$$ExternalSyntheticLambda1(i);
            tileLifecycleManager$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(tileLifecycleManager$$ExternalSyntheticLambda1);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
        LogUtil.Proxy.d(TAG, "onServiceConnected " + componentName);
        this.mBindTryCount = 0;
        QSTileServiceWrapper qSTileServiceWrapper = new QSTileServiceWrapper(IQSTileService.Stub.asInterface(iBinder));
        try {
            iBinder.linkToDeath(this, 0);
        } catch (RemoteException unused) {
        }
        this.mOptionalWrapper = Optional.of(qSTileServiceWrapper);
        handlePendingMessages();
        Consumer<Void> consumer = this.mServiceConnectedListener;
        if (consumer != null) {
            consumer.accept(null);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        LogUtil.Proxy.d(TAG, "onServiceDisconnected " + componentName);
        freeWrapper();
    }

    public void onStartListening() {
        LogUtil.Proxy.d(TAG, "onStartListening " + getComponent());
        this.mListening = true;
        if (isNotNullAndFailedAction(this.mOptionalWrapper, new TileLifecycleManager$$ExternalSyntheticLambda3(3))) {
            handleDeath();
        }
    }

    public void onStopListening() {
        int i = 4;
        if (hasPendingClick()) {
            LogUtil.Proxy.d(TAG, "Enqueue stop listening");
            queueMessage(4);
            return;
        }
        LogUtil.Proxy.d(TAG, "onStopListening " + getComponent());
        this.mListening = false;
        if (isNotNullAndFailedAction(this.mOptionalWrapper, new TileLifecycleManager$$ExternalSyntheticLambda3(i))) {
            handleDeath();
        }
    }

    public void onTileAdded() {
        LogUtil.Proxy.d(TAG, "onTileAdded " + getComponent());
        if (isNullOrFailedAction(this.mOptionalWrapper, new TileLifecycleManager$$ExternalSyntheticLambda3(0))) {
            queueMessage(0);
            handleDeath();
        }
    }

    public void onTileRemoved() {
        LogUtil.Proxy.d(TAG, "onTileRemoved " + getComponent());
        if (isNullOrFailedAction(this.mOptionalWrapper, new TileLifecycleManager$$ExternalSyntheticLambda3(1))) {
            queueMessage(1);
            handleDeath();
        }
    }

    public void onUnlockComplete() {
        LogUtil.Proxy.d(TAG, "onUnlockComplete " + getComponent());
        if (isNullOrFailedAction(this.mOptionalWrapper, new TileLifecycleManager$$ExternalSyntheticLambda3(2))) {
            queueMessage(3);
            handleDeath();
        }
    }

    public void setServiceConnectedListener(Consumer<Void> consumer) {
        this.mServiceConnectedListener = consumer;
    }

    public void setTileChangeListener(TileChangeListener tileChangeListener) {
        this.mChangeListener = tileChangeListener;
    }
}
