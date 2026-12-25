package com.heytap.accessory.discovery;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import com.heytap.accessory.Config;
import com.heytap.accessory.Initializer;
import com.heytap.accessory.api.IDeathCallback;
import com.heytap.accessory.api.IDiscoveryNativeService;
import com.heytap.accessory.api.IServiceConnectionIndicationCallback;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.constant.DiscoveryServiceConstants;
import com.heytap.accessory.logging.SdkLog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BaseManager implements ServiceConnection {
    private static final String BACKGROUND_THREAD_NAME = "BGT";
    public static final int FASTPAIR_CORE_VERSION_10200 = 10200;
    private static final String TAG = "BaseManager";
    private long mAppConnectionId;
    private Executor mBgThreadPool = Executors.newSingleThreadExecutor(new BaseManager$$ExternalSyntheticLambda2());
    private IDeathCallback mDeathCallback;
    private int mFpCoreVersion;
    private ServiceConnectionIndicationCallback mScIndicationCallback;
    private int mServiceVersion;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DeathCallbackStub extends IDeathCallback.Stub {
        private String mPackageName;

        public DeathCallbackStub(String str) {
            if (str != null) {
                this.mPackageName = str;
            } else {
                Path$$ExternalSyntheticBUOutline0.m("Invalid packageName:null");
                throw null;
            }
        }

        @Override // com.heytap.accessory.api.IDeathCallback
        public String getAppName() {
            return this.mPackageName;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ManagerCallbackWrapper {
        public final IManagerCallback mCallback;
        public boolean mConnected = false;

        public ManagerCallbackWrapper(IManagerCallback iManagerCallback) {
            this.mCallback = iManagerCallback;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ServiceConnectionIndicationCallback extends IServiceConnectionIndicationCallback.Stub {
        private ServiceConnectionIndicationCallback() {
            SdkLog.i(BaseManager.TAG, "ServiceConnectionIndicationCallback");
        }

        @Override // com.heytap.accessory.api.IServiceConnectionIndicationCallback
        public void onServiceConnectionRequested(Bundle bundle) {
            SdkLog.i(BaseManager.TAG, "onServiceConnectionRequested: " + bundle);
        }
    }

    public static /* synthetic */ void $r8$lambda$RAhZqhpGGH9VZcdtd2nK4jwbzNE(IJob iJob) {
        SdkLog.i(TAG, "runOnBackGround MSG_RUN_RUNNABLE andSdk(" + Build.VERSION.SDK_INT + ")");
        if (iJob != null) {
            iJob.run();
        }
    }

    public static /* synthetic */ void $r8$lambda$Xzcrw5G3OQyHRFefxwbIL1Eg1_s(BaseManager baseManager, Context context) {
        SdkLog.i(TAG, "runOnBackGround MSG_BIND_SERVICE andSdk(" + Build.VERSION.SDK_INT + ")");
        baseManager.onSubBindService(context);
    }

    public static void initAFMAccessory(Context context) throws SdkUnsupportedException, PackageManager.NameNotFoundException {
        if (context == null) {
            Path$$ExternalSyntheticBUOutline0.m("Illegal argument: context");
            return;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.accessory", 0);
            int i = packageInfo == null ? -1 : packageInfo.versionCode;
            Initializer.initContext(context);
            Initializer.setOAFSdkVersion(i);
            SdkLog.i(TAG, "AF version: " + i);
        } catch (PackageManager.NameNotFoundException unused) {
            SdkLog.e(TAG, "AF not installed");
            throw new SdkUnsupportedException("AF not installed", 2);
        }
    }

    public int getFpCoreVersion() {
        return this.mFpCoreVersion;
    }

    public abstract String getPackageName();

    public int getServiceVersion() {
        return this.mServiceVersion;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String str = TAG;
        SdkLog.i(str, "trace-onServiceConnected, ComponentName: " + componentName + ", service: " + iBinder);
        IDiscoveryNativeService iDiscoveryNativeServiceAsInterface = IDiscoveryNativeService.Stub.asInterface(iBinder);
        if (iDiscoveryNativeServiceAsInterface == null) {
            SdkLog.e(str, "onServiceConnected failed, service is null");
            return;
        }
        this.mDeathCallback = new DeathCallbackStub(getPackageName());
        this.mScIndicationCallback = new ServiceConnectionIndicationCallback();
        try {
            Bundle bundleMakeDiscoveryConnection = iDiscoveryNativeServiceAsInterface.makeDiscoveryConnection(Process.myPid(), getPackageName(), this.mDeathCallback, Config.getSdkVersionCode(), this.mScIndicationCallback);
            if (bundleMakeDiscoveryConnection == null) {
                SdkLog.e(str, "onServiceConnected failed,AUTHCODE_EXPECTED invalid response");
            } else {
                long j = bundleMakeDiscoveryConnection.getLong(DiscoveryServiceConstants.EXTRA_CLIENT_ID, -1L);
                this.mAppConnectionId = j;
                if (j == -1) {
                    SdkLog.e(str, "onServiceConnected failed, invalid AppConnectionId, error: " + bundleMakeDiscoveryConnection.getInt("error_code", 0));
                } else {
                    this.mServiceVersion = bundleMakeDiscoveryConnection.getInt(DiscoveryServiceConstants.EXTRA_SERVICE_VERSION, 1);
                    this.mFpCoreVersion = bundleMakeDiscoveryConnection.getInt(DiscoveryServiceConstants.EXTRA_FP_CORE_VERSION, 1);
                    SdkLog.i(str, "Received AppConnectionId: " + this.mAppConnectionId + ", serviceVersion: " + this.mServiceVersion + ", fpcoreVersion: " + this.mFpCoreVersion);
                }
            }
        } catch (Exception e) {
            SdkLog.e(TAG, e);
        }
        onSubServiceConnected(iDiscoveryNativeServiceAsInterface);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        SdkLog.i(TAG, "trace-onServiceDisconnected, ComponentName: " + componentName);
        onSubServiceDisconnected();
    }

    public abstract void onSubBindService(Context context);

    public abstract void onSubServiceConnected(IDiscoveryNativeService iDiscoveryNativeService);

    public abstract void onSubServiceDisconnected();

    public void runOnBackGround(Context context, IJob iJob) {
        SdkLog.i(TAG, "runOnBackGround");
        Executor executor = this.mBgThreadPool;
        BaseManager$$ExternalSyntheticLambda0 baseManager$$ExternalSyntheticLambda0 = new BaseManager$$ExternalSyntheticLambda0();
        baseManager$$ExternalSyntheticLambda0.f$0 = this;
        baseManager$$ExternalSyntheticLambda0.f$1 = context;
        VarHandle.storeStoreFence();
        executor.execute(baseManager$$ExternalSyntheticLambda0);
        Executor executor2 = this.mBgThreadPool;
        BaseManager$$ExternalSyntheticLambda1 baseManager$$ExternalSyntheticLambda1 = new BaseManager$$ExternalSyntheticLambda1();
        baseManager$$ExternalSyntheticLambda1.f$0 = iJob;
        VarHandle.storeStoreFence();
        executor2.execute(baseManager$$ExternalSyntheticLambda1);
    }
}
