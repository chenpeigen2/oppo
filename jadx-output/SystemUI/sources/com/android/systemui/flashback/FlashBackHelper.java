package com.android.systemui.flashback;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.oplus.app.OplusSplitScreenObserver;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.flashback.FlashBackModule;
import com.oplus.flashback.observer.AppSwitchObserver;
import com.oplus.flashbackmsgsdk.MonitorConfig;
import com.oplus.splitscreen.OplusSplitScreenManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.BrandUtils;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlashBackHelper {
    public Application mApplication;
    public ConnectivityManager mConnectivityManager;
    public Context mContext;
    public final AnonymousClass4 mFlashbackHandler;
    public final OplusSplitScreenObserver mSplitScreenObserver;
    public final AnonymousClass2 mTaskListener;
    public final FlashBackHelper$$ExternalSyntheticLambda0 mTaskStackChangedRunnable;
    public boolean mInSplitScreenMode = false;
    public HashMap hashMap = new HashMap();
    public final AnonymousClass1 mServiceConnection = new AnonymousClass1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flashback.FlashBackHelper$1, reason: invalid class name */
    public final class AnonymousClass1 implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d("FlashBackHelper", "FlashViewsService onServiceConnected");
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.d("FlashBackHelper", "FlashViewsService onServiceDisconnected");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flashback.FlashBackHelper$2, reason: invalid class name */
    public final class AnonymousClass2 implements TaskStackChangeListener {
        public /* synthetic */ FlashBackHelper this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskStackChanged() {
            FlashBackModule.INSTANCE.onTaskStackChanged(this.this$0.mTaskStackChangedRunnable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NetworkChangeCallback extends ConnectivityManager.NetworkCallback {
        public NetworkChangeCallback() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            super.onAvailable(network);
            FlashBackHelper flashBackHelper = FlashBackHelper.this;
            Context context = flashBackHelper.mContext;
            if (context == null || flashBackHelper.mApplication == null || !flashBackHelper.hasNetConnection(network, context)) {
                return;
            }
            Log.d("FlashBackHelper", "NetworkChangeCallback onAvailable to call initFlashback !");
            FlashBackHelper flashBackHelper2 = FlashBackHelper.this;
            flashBackHelper2.initFlashback(flashBackHelper2.mApplication);
            FlashBackHelper.this.mConnectivityManager.unregisterNetworkCallback(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.android.systemui.flashback.FlashBackHelper$4] */
    public FlashBackHelper() {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskListener = anonymousClass2;
        this.mSplitScreenObserver = new OplusSplitScreenObserver() { // from class: com.android.systemui.flashback.FlashBackHelper.3
            public void onStateChanged(String str, Bundle bundle) {
                str.hashCode();
                if (str.equals("splitScreenModeChange") && bundle != null) {
                    FlashBackHelper.this.mInSplitScreenMode = bundle.getBoolean("isInSplitScreenMode", false);
                    ChildHelper$$ExternalSyntheticOutline0.m("FlashBackHelper", new StringBuilder("split screen mode changed  mode="), FlashBackHelper.this.mInSplitScreenMode);
                    FlashBackModule.INSTANCE.onTaskStackChanged(FlashBackHelper.this.mTaskStackChangedRunnable);
                }
            }
        };
        FlashBackHelper$$ExternalSyntheticLambda0 flashBackHelper$$ExternalSyntheticLambda0 = new FlashBackHelper$$ExternalSyntheticLambda0();
        flashBackHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskStackChangedRunnable = flashBackHelper$$ExternalSyntheticLambda0;
        this.mFlashbackHandler = new Handler() { // from class: com.android.systemui.flashback.FlashBackHelper.4
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Object obj;
                if (message.what == 100 && (obj = message.obj) != null && (obj instanceof Context)) {
                    FlashBackModule.INSTANCE.getClass();
                    boolean z = FlashBackModule.isInitSuccess;
                    BluetoothUtils$$ExternalSyntheticOutline0.m("handleMessage isFlashbackInitScuccess: ", "FlashBackHelper", z);
                    FlashBackHelper flashBackHelper = FlashBackHelper.this;
                    if (!z) {
                        flashBackHelper.checkFlashbackInit((Context) message.obj);
                        return;
                    }
                    removeMessages(100);
                    Context context = (Context) message.obj;
                    Log.d("FlashBackHelper", "bind service in systemui");
                    Intent intent = new Intent();
                    String str = MonitorConfig.SERVICE_PKG;
                    intent.setComponent(new ComponentName(str, MonitorConfig.SERVICE_COMPONENT_NAME));
                    intent.setAction(MonitorConfig.SERVICE_ACTION);
                    intent.setPackage(str);
                    intent.putExtra("appName", context.getPackageName());
                    intent.setFlags(8);
                    context.bindService(intent, flashBackHelper.mServiceConnection, 1);
                }
            }
        };
    }

    public final void checkFlashbackInit(Context context) {
        Log.d("FlashBackHelper", "checkFlashbackInit !");
        AnonymousClass4 anonymousClass4 = this.mFlashbackHandler;
        if (anonymousClass4.hasMessages(100)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = context;
        anonymousClass4.sendMessageDelayed(messageObtain, 350L);
    }

    public final boolean hasNetConnection(Network network, Context context) {
        NetworkCapabilities networkCapabilities;
        if (this.mConnectivityManager == null) {
            this.mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        }
        if (network == null) {
            network = this.mConnectivityManager.getActiveNetwork();
        }
        if (network == null || (networkCapabilities = this.mConnectivityManager.getNetworkCapabilities(network)) == null) {
            return false;
        }
        return networkCapabilities.hasCapability(16) || networkCapabilities.hasCapability(12);
    }

    public final void initFlashback(Application application) {
        Log.d("FlashBackHelper", "initFlashback start !");
        FlashBackModule flashBackModule = FlashBackModule.INSTANCE;
        int brandProductCode = BrandUtils.getBrandProductCode();
        FeatureOption.INSTANCE.getClass();
        flashBackModule.load(application, true, brandProductCode, FeatureOption.isExpRegion(), FeatureOption.isTablet());
        if (FlashBackModule.featureEnable) {
            AppSwitchObserver.INSTANCE.getClass();
            OplusSplitScreenManager.getInstance().registerSplitScreenObserver(this.mSplitScreenObserver);
            TaskStackChangeListeners.getInstance().registerTaskStackListener(this.mTaskListener);
        }
        boolean zHasFeature = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.support_fluid_entry");
        BluetoothUtils$$ExternalSyntheticOutline0.m("isSupportFluidFeature hasFeature : ", "FlashBackHelper", zHasFeature);
        if (zHasFeature) {
            checkFlashbackInit(application.getApplicationContext());
        }
        Log.d("FlashBackHelper", "initFlashback end !");
    }
}
