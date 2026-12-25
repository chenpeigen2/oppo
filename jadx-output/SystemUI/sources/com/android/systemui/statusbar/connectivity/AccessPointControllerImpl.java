package com.android.systemui.statusbar.connectivity;

import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.settingslib.wifi.AccessPoint;
import com.android.settingslib.wifi.WifiTracker;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.qs.OplusAccessPointControllerEx;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.connectivity.AccessPointController;
import com.android.wifitrackerlib.MergedCarrierEntry;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AccessPointControllerImpl implements AccessPointController, WifiPickerTracker.WifiPickerTrackerCallback, LifecycleOwner {
    public static final boolean DEBUG = Log.isLoggable("AccessPointController", 3);
    public static final int[] ICONS = WifiIcons.WIFI_FULL_ICONS;
    public List mAPs;
    public ArrayList mCallbacks;
    public AnonymousClass3 mConnectCallback;
    public AnonymousClass1 mConnectListener;
    public Context mContext;
    public int mCurrentUser;
    public Handler mHandler;
    public LifecycleRegistry mLifecycle;
    public Executor mMainExecutor;
    public UserManager mUserManager;
    public UserTracker mUserTracker;
    public AnonymousClass2 mWifiListener;
    public WifiPickerTracker mWifiPickerTracker;
    public WifiPickerTrackerFactory mWifiPickerTrackerFactory;
    public WifiTracker mWifiTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.connectivity.AccessPointControllerImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements WifiManager.ActionListener {
        public final void onFailure(int i) {
            if (AccessPointControllerImpl.DEBUG) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "connect failure reason=", "AccessPointController");
            }
        }

        public final void onSuccess() {
            if (AccessPointControllerImpl.DEBUG) {
                Log.d("AccessPointController", "connect success");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.connectivity.AccessPointControllerImpl$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements WifiTracker.WifiListener {
        public /* synthetic */ AccessPointControllerImpl this$0;

        @Override // com.android.settingslib.wifi.WifiTracker.WifiListener
        public final void onAccessPointsChanged() {
            if (AccessPointControllerImpl.DEBUG) {
                Log.d("AccessPointController", "onAccessPointsChanged");
            }
            this.this$0.scanForAccessPoints();
        }

        @Override // com.android.settingslib.wifi.WifiTracker.WifiListener
        public final void onConnectedChanged() {
            if (AccessPointControllerImpl.DEBUG) {
                Log.d("AccessPointController", "onConnectedChanged");
            }
        }

        @Override // com.android.settingslib.wifi.WifiTracker.WifiListener
        public final void onWifiStateChanged(int i) {
            if (AccessPointControllerImpl.DEBUG) {
                Log.d("AccessPointController", "onWifiStateChanged");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.connectivity.AccessPointControllerImpl$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements WifiEntry.ConnectCallback {
        @Override // com.android.wifitrackerlib.WifiEntry.ConnectCallback
        public final void onConnectResult(int i) {
            if (i == 0) {
                if (AccessPointControllerImpl.DEBUG) {
                    Log.d("AccessPointController", "connect success");
                }
            } else if (AccessPointControllerImpl.DEBUG) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "connect failure reason=", "AccessPointController");
            }
        }
    }

    @Override // com.android.systemui.statusbar.connectivity.AccessPointController
    public final void addAccessPointCallback(AccessPointController.AccessPointCallback accessPointCallback) {
        if (accessPointCallback == null || this.mCallbacks.contains(accessPointCallback)) {
            return;
        }
        if (DEBUG) {
            Log.d("AccessPointController", "addCallback " + accessPointCallback);
        }
        this.mCallbacks.add(accessPointCallback);
        if (this.mCallbacks.size() == 1) {
            Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
            WifiTracker wifiTracker = this.mWifiTracker;
            Objects.requireNonNull(wifiTracker);
            AccessPointControllerImpl$$ExternalSyntheticLambda1 accessPointControllerImpl$$ExternalSyntheticLambda1 = new AccessPointControllerImpl$$ExternalSyntheticLambda1(0);
            accessPointControllerImpl$$ExternalSyntheticLambda1.f$0 = wifiTracker;
            VarHandle.storeStoreFence();
            executor.execute(accessPointControllerImpl$$ExternalSyntheticLambda1);
        }
    }

    public final boolean canConfigMobileData() {
        return !this.mUserManager.hasUserRestriction("no_config_mobile_networks", UserHandle.of(this.mCurrentUser)) && this.mUserTracker.getUserInfo().isAdmin();
    }

    public final boolean canConfigWifi() {
        if (this.mWifiPickerTrackerFactory.isSupported()) {
            return !this.mUserManager.hasUserRestriction("no_config_wifi", new UserHandle(this.mCurrentUser));
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.connectivity.AccessPointController
    public final boolean connect(WifiEntry wifiEntry) {
        AnonymousClass3 anonymousClass3 = this.mConnectCallback;
        int i = 0;
        if (wifiEntry == null) {
            return false;
        }
        if (DEBUG) {
            if (wifiEntry.getWifiConfiguration() != null) {
                Fragment$5$$ExternalSyntheticOutline0.m(wifiEntry.getWifiConfiguration().networkId, "AccessPointController", new StringBuilder("connect networkId="));
            } else {
                Log.d("AccessPointController", "connect to unsaved network " + wifiEntry.getTitle());
            }
        }
        if (wifiEntry.isSaved()) {
            wifiEntry.connect(anonymousClass3);
            return false;
        }
        if (wifiEntry.getSecurity() == 0) {
            wifiEntry.connect(anonymousClass3);
            return false;
        }
        Intent intent = new Intent("android.settings.WIFI_SETTINGS");
        intent.putExtra("wifi_start_connect_ssid", wifiEntry.getSsid());
        intent.addFlags(268435456);
        ArrayList arrayList = this.mCallbacks;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((AccessPointController.AccessPointCallback) obj).onSettingsActivityTriggered(intent);
        }
        return true;
    }

    public final void finalize() throws Throwable {
        Executor executor = this.mMainExecutor;
        AccessPointControllerImpl$$ExternalSyntheticLambda0 accessPointControllerImpl$$ExternalSyntheticLambda0 = new AccessPointControllerImpl$$ExternalSyntheticLambda0(1);
        accessPointControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(accessPointControllerImpl$$ExternalSyntheticLambda0);
        super.finalize();
    }

    public final void fireAccessPointsCallback(List list) {
        ArrayList arrayList = this.mCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((AccessPointController.AccessPointCallback) obj).onAccessPointsChanged(list);
        }
    }

    public final List<AccessPoint> getAccessPoints() {
        return this.mAPs;
    }

    @Override // com.android.systemui.statusbar.connectivity.AccessPointController
    public final int getIcon(WifiEntry wifiEntry) {
        return ICONS[Math.max(0, wifiEntry.getLevel())];
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.mLifecycle;
    }

    @Override // com.android.systemui.statusbar.connectivity.AccessPointController
    public MergedCarrierEntry getMergedCarrierEntry() {
        WifiPickerTracker wifiPickerTracker = this.mWifiPickerTracker;
        if (wifiPickerTracker == null) {
            Log.w("AccessPointController", "WifiPickerTracker is null!");
            fireAccessPointsCallback(Collections.EMPTY_LIST);
            return null;
        }
        MergedCarrierEntry mergedCarrierEntry = wifiPickerTracker.getMergedCarrierEntry();
        if (this.mWifiPickerTracker.isVerboseLoggingEnabled()) {
            Log.d("AccessPointController", "WifiPickerTracker: getMergedCarrierEntry()=" + mergedCarrierEntry);
        }
        return mergedCarrierEntry;
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onScanRequested() {
        ArrayList arrayList = this.mCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((AccessPointController.AccessPointCallback) obj).onWifiScan(true);
        }
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onWifiEntriesChanged(int i) {
        if (i == 1) {
            ArrayList arrayList = this.mCallbacks;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((AccessPointController.AccessPointCallback) obj).onWifiScan(false);
            }
        }
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onWifiStateChanged() {
        scanForAccessPoints();
    }

    @Override // com.android.systemui.statusbar.connectivity.AccessPointController
    public final void removeAccessPointCallback(AccessPointController.AccessPointCallback accessPointCallback) {
        if (accessPointCallback == null) {
            return;
        }
        if (DEBUG) {
            Log.d("AccessPointController", "removeCallback " + accessPointCallback);
        }
        this.mCallbacks.remove(accessPointCallback);
        if (this.mCallbacks.isEmpty()) {
            Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
            WifiTracker wifiTracker = this.mWifiTracker;
            Objects.requireNonNull(wifiTracker);
            AccessPointControllerImpl$$ExternalSyntheticLambda1 accessPointControllerImpl$$ExternalSyntheticLambda1 = new AccessPointControllerImpl$$ExternalSyntheticLambda1(1);
            accessPointControllerImpl$$ExternalSyntheticLambda1.f$0 = wifiTracker;
            VarHandle.storeStoreFence();
            executor.execute(accessPointControllerImpl$$ExternalSyntheticLambda1);
        }
    }

    public final void scanForAccessPoints() {
        OplusAccessPointControllerEx accessPointControllerEx = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getAccessPointControllerEx();
        Handler handler = this.mHandler;
        WifiPickerTracker wifiPickerTracker = this.mWifiPickerTracker;
        WifiTracker wifiTracker = this.mWifiTracker;
        AccessPointControllerImpl$$ExternalSyntheticLambda4 accessPointControllerImpl$$ExternalSyntheticLambda4 = new AccessPointControllerImpl$$ExternalSyntheticLambda4();
        accessPointControllerImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        AccessPointControllerImpl$$ExternalSyntheticLambda5 accessPointControllerImpl$$ExternalSyntheticLambda5 = new AccessPointControllerImpl$$ExternalSyntheticLambda5();
        accessPointControllerImpl$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        if (accessPointControllerEx.scanForAccessPoints(handler, wifiPickerTracker, wifiTracker, accessPointControllerImpl$$ExternalSyntheticLambda4, accessPointControllerImpl$$ExternalSyntheticLambda5)) {
            return;
        }
        WifiPickerTracker wifiPickerTracker2 = this.mWifiPickerTracker;
        if (wifiPickerTracker2 == null) {
            fireAccessPointsCallback(Collections.EMPTY_LIST);
            return;
        }
        List<WifiEntry> wifiEntries = wifiPickerTracker2.getWifiEntries();
        WifiEntry connectedWifiEntry = this.mWifiPickerTracker.getConnectedWifiEntry();
        if (connectedWifiEntry != null) {
            wifiEntries.add(0, connectedWifiEntry);
        }
        fireAccessPointsCallback(wifiEntries);
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onWifiEntriesChanged() {
    }
}
