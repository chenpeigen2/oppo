package com.heytap.accessory.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.heytap.accessory.Config;
import com.heytap.accessory.Initializer;
import com.heytap.accessory.api.ICMDeathCallback;
import com.heytap.accessory.api.IGenFrameworkManager;
import com.heytap.accessory.bean.FlowControlConfig;
import com.heytap.accessory.bean.TrafficControlConfig;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GenericAdapter {
    public static ICMDeathCallback sCMDeathCallback;
    public static CountDownLatch sCountDownLatch;
    public static final AnonymousClass1 sGenericConnection = new AnonymousClass1();
    public static volatile GenericAdapter sOnlyInstance;
    public ResultReceiver mAccessoryEventReceiver;
    public long mAppConnectionId;
    public Context mContext;
    public IGenFrameworkManager mProxy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.api.GenericAdapter$1, reason: invalid class name */
    public final class AnonymousClass1 implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (GenericAdapter.sOnlyInstance) {
                try {
                    GenericAdapter.sOnlyInstance.mProxy = IGenFrameworkManager.Stub.asInterface(iBinder);
                    Bundle bundle = new Bundle();
                    String packageName = GenericAdapter.sOnlyInstance.mContext.getPackageName();
                    GenericAdapter genericAdapter = GenericAdapter.sOnlyInstance;
                    SdkLog.d("GenericAdapter", "onServiceConnected: packageName: " + packageName);
                    bundle.putString("packageName", packageName);
                    bundle.putInt("sdkVersionCode", Config.getSdkVersionCode());
                    SdkLog.i("GenericAdapter", "Getting CMxmlreader instance");
                    if (GenericAdapter.sOnlyInstance.mProxy != null) {
                        try {
                            Bundle bundleSendCommand = GenericAdapter.sOnlyInstance.mProxy.sendCommand(-1L, 1, bundle);
                            if (bundleSendCommand == null) {
                                SdkLog.i("GenericAdapter", "response is null");
                            } else if (bundleSendCommand.containsKey(AFConstants.EXTRA_CLIENT_ID)) {
                                GenericAdapter.sOnlyInstance.mAppConnectionId = bundleSendCommand.getLong(AFConstants.EXTRA_CLIENT_ID);
                                GenericAdapter.sOnlyInstance.mProxy.registerDeathCallback(GenericAdapter.sOnlyInstance.mAppConnectionId, GenericAdapter.sCMDeathCallback);
                            }
                        } catch (RemoteException e) {
                            GenericAdapter genericAdapter2 = GenericAdapter.sOnlyInstance;
                            SdkLog.e("GenericAdapter", "exception: " + e.getMessage());
                        }
                        if (GenericAdapter.sOnlyInstance.mAccessoryEventReceiver != null) {
                            GenericAdapter.sOnlyInstance.registerAccessoryCallback(GenericAdapter.sOnlyInstance.mAccessoryEventReceiver);
                        }
                    }
                    SdkLog.d("GenericAdapter", "Client ID:" + GenericAdapter.sOnlyInstance.mAppConnectionId);
                    CountDownLatch countDownLatch = GenericAdapter.sCountDownLatch;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                    SdkLog.i("GenericAdapter", "onServiceConnected: Just notified");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            synchronized (GenericAdapter.sOnlyInstance) {
                try {
                    GenericAdapter genericAdapter = GenericAdapter.sOnlyInstance;
                    SdkLog.i("GenericAdapter", "Disconnected from Generic service");
                    GenericAdapter.sOnlyInstance.mProxy = null;
                    GenericAdapter.sOnlyInstance.mAppConnectionId = -1L;
                    if (GenericAdapter.sOnlyInstance.mAccessoryEventReceiver != null) {
                        GenericAdapter.sOnlyInstance.mAccessoryEventReceiver.send(20001, new Bundle());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ICMDeathCallbackStub extends ICMDeathCallback.Stub {
        private String mPackageName;

        public ICMDeathCallbackStub(String str) {
            if (str != null) {
                this.mPackageName = str;
            } else {
                Path$$ExternalSyntheticBUOutline0.m("Invalid packageName:null");
                throw null;
            }
        }

        @Override // com.heytap.accessory.api.ICMDeathCallback
        public String getAppName() {
            return this.mPackageName;
        }
    }

    public static GenericAdapter getInstance(Context context) throws InterruptedException {
        if (sOnlyInstance == null) {
            synchronized (GenericAdapter.class) {
                try {
                    if (sOnlyInstance == null) {
                        GenericAdapter genericAdapter = new GenericAdapter();
                        genericAdapter.mAppConnectionId = -1L;
                        genericAdapter.mContext = context;
                        sCMDeathCallback = new ICMDeathCallbackStub(context.getPackageName());
                        sOnlyInstance = genericAdapter;
                    }
                } finally {
                }
            }
        }
        if (sOnlyInstance.mProxy == null) {
            sCountDownLatch = new CountDownLatch(1);
            Intent intent = new Intent(ManagerConfig.INTENT_BASE_FRAMEWORK_SERVICE);
            if (Initializer.useOAFApp()) {
                intent.setPackage("com.heytap.accessory");
            } else {
                intent.setPackage(context.getPackageName());
            }
            if (!context.bindService(intent, sGenericConnection, 1)) {
                SdkLog.w("GenericAdapter", "bind INTENT_BASE_FRAMEWORK_SERVICE failed!");
                if (sOnlyInstance.mAccessoryEventReceiver != null) {
                    sOnlyInstance.mAccessoryEventReceiver.send(20001, new Bundle());
                }
                return sOnlyInstance;
            }
            try {
                SdkLog.d("GenericAdapter", "start count down latch");
                sCountDownLatch.await(3000L, TimeUnit.MILLISECONDS);
            } catch (Exception unused) {
                SdkLog.e("GenericAdapter", "bind GAdapter error.");
            }
        }
        return sOnlyInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x0027, B:11:0x003e, B:23:0x0068, B:26:0x006f, B:21:0x0051), top: B:28:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.List<com.heytap.accessory.bean.AccountInfo> getAccountInfoList() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r1 = "exception: "
            java.lang.String r0 = "adapter getAccountInfoArray = "
            monitor-enter(r9)
            android.os.Bundle r7 = new android.os.Bundle     // Catch: java.lang.Throwable -> L4b
            r7.<init>()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r2 = "GenericAdapter"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4b
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L4b
            r3.append(r7)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L4b
            com.heytap.accessory.logging.SdkLog.d(r2, r0)     // Catch: java.lang.Throwable -> L4b
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4b
            r8.<init>()     // Catch: java.lang.Throwable -> L4b
            com.heytap.accessory.api.IGenFrameworkManager r3 = r9.mProxy     // Catch: java.lang.Throwable -> L4b android.os.RemoteException -> L4e
            long r4 = r9.mAppConnectionId     // Catch: java.lang.Throwable -> L4b android.os.RemoteException -> L4e
            r6 = 10
            r2 = r9
            android.os.Bundle r9 = r2.sendCommand(r3, r4, r6, r7)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L48
            java.lang.Class<com.heytap.accessory.bean.AccountInfo> r0 = com.heytap.accessory.bean.AccountInfo.class
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L48
            r9.setClassLoader(r0)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L48
            java.lang.String r0 = "connect_param_account_size"
            int r0 = r9.getInt(r0)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L48
            if (r0 != 0) goto L3e
            monitor-exit(r2)
            return r8
        L3e:
            java.lang.String r0 = "connect_param_account_list"
            java.util.ArrayList r8 = r9.getParcelableArrayList(r0)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L48
            goto L66
        L45:
            r0 = move-exception
        L46:
            r9 = r0
            goto L6f
        L48:
            r0 = move-exception
        L49:
            r9 = r0
            goto L51
        L4b:
            r0 = move-exception
            r2 = r9
            goto L46
        L4e:
            r0 = move-exception
            r2 = r9
            goto L49
        L51:
            java.lang.String r0 = "GenericAdapter"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L45
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> L45
            r3.append(r9)     // Catch: java.lang.Throwable -> L45
            java.lang.String r9 = r3.toString()     // Catch: java.lang.Throwable -> L45
            com.heytap.accessory.logging.SdkLog.e(r0, r9)     // Catch: java.lang.Throwable -> L45
        L66:
            if (r8 != 0) goto L6d
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L45
            r8.<init>()     // Catch: java.lang.Throwable -> L45
        L6d:
            monitor-exit(r2)
            return r8
        L6f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.api.GenericAdapter.getAccountInfoList():java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x0013, B:9:0x002a, B:21:0x0054, B:24:0x005b, B:19:0x003d), top: B:26:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.List<com.heytap.accessory.bean.PeerAccessory> getConnectedAccessories() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r1 = "exception: "
            monitor-enter(r9)
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L37
            r2.<init>()     // Catch: java.lang.Throwable -> L37
            android.os.Bundle r8 = new android.os.Bundle     // Catch: java.lang.Throwable -> L37
            r8.<init>()     // Catch: java.lang.Throwable -> L37
            com.heytap.accessory.api.IGenFrameworkManager r4 = r9.mProxy     // Catch: java.lang.Throwable -> L37 android.os.RemoteException -> L3a
            long r5 = r9.mAppConnectionId     // Catch: java.lang.Throwable -> L37 android.os.RemoteException -> L3a
            r7 = 4
            r3 = r9
            android.os.Bundle r9 = r3.sendCommand(r4, r5, r7, r8)     // Catch: java.lang.Throwable -> L31 android.os.RemoteException -> L34
            java.lang.Class<com.heytap.accessory.bean.PeerAccessory> r0 = com.heytap.accessory.bean.PeerAccessory.class
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L31 android.os.RemoteException -> L34
            r9.setClassLoader(r0)     // Catch: java.lang.Throwable -> L31 android.os.RemoteException -> L34
            java.lang.String r0 = "statusCode"
            r4 = -1
            int r0 = r9.getInt(r0, r4)     // Catch: java.lang.Throwable -> L31 android.os.RemoteException -> L34
            if (r0 != 0) goto L52
            java.lang.String r0 = "connectedAccessories"
            java.util.ArrayList r2 = r9.getParcelableArrayList(r0)     // Catch: java.lang.Throwable -> L31 android.os.RemoteException -> L34
            goto L52
        L31:
            r0 = move-exception
        L32:
            r9 = r0
            goto L5b
        L34:
            r0 = move-exception
        L35:
            r9 = r0
            goto L3d
        L37:
            r0 = move-exception
            r3 = r9
            goto L32
        L3a:
            r0 = move-exception
            r3 = r9
            goto L35
        L3d:
            java.lang.String r0 = "GenericAdapter"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L31
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> L31
            r4.append(r9)     // Catch: java.lang.Throwable -> L31
            java.lang.String r9 = r4.toString()     // Catch: java.lang.Throwable -> L31
            com.heytap.accessory.logging.SdkLog.e(r0, r9)     // Catch: java.lang.Throwable -> L31
        L52:
            if (r2 != 0) goto L59
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L31
            r2.<init>()     // Catch: java.lang.Throwable -> L31
        L59:
            monitor-exit(r3)
            return r2
        L5b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.api.GenericAdapter.getConnectedAccessories():java.util.List");
    }

    public synchronized byte[] getLocalDeviceId() throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                genericAdapter = this;
                try {
                    byte[] byteArray = genericAdapter.sendCommand(this.mProxy, this.mAppConnectionId, 22, new Bundle()).getByteArray("extra_local_device_id");
                    if (byteArray == null) {
                        SdkLog.w("GenericAdapter", "getPresentDeviceId null");
                    } else {
                        SdkLog.d("GenericAdapter", "getPresentDeviceId success");
                    }
                    return byteArray;
                } catch (RemoteException e) {
                    e = e;
                    SdkLog.e("GenericAdapter", "getPresentDeviceId exception: " + e.getMessage());
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (RemoteException e2) {
            e = e2;
            genericAdapter = this;
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public synchronized int getLocalDeviceType() throws Throwable {
        try {
            try {
                return sendCommand(this.mProxy, this.mAppConnectionId, 23, new Bundle()).getInt(AFConstants.EXTRA_LOCAL_DEVICE_TYPE);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void registerAccessoryCallback(ResultReceiver resultReceiver) throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                SdkLog.d("GenericAdapter", "Register callback");
                Bundle bundle = new Bundle();
                sOnlyInstance.mAccessoryEventReceiver = resultReceiver;
                Parcel parcelObtain = Parcel.obtain();
                resultReceiver.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
                bundle.putParcelable("resultReceiver", resultReceiver2);
                try {
                    genericAdapter = this;
                } catch (RemoteException e) {
                    e = e;
                    genericAdapter = this;
                }
                try {
                    if (genericAdapter.sendCommand(this.mProxy, this.mAppConnectionId, 6, bundle).getInt("statusCode", -1) == 0) {
                        return;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    SdkLog.e("GenericAdapter", "exception: " + e.getMessage());
                    return;
                }
                return;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public final synchronized Bundle sendCommand(IGenFrameworkManager iGenFrameworkManager, long j, int i, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (iGenFrameworkManager == null) {
            SdkLog.w("GenericAdapter", "proxy is null, rebind service please");
            bundle2.putInt("statusCode", -1);
            SdkLog.w("GenericAdapter", "proxy is null, maybe you need to bind oaf service.");
            return bundle2;
        }
        Bundle bundleSendCommand = this.mProxy.sendCommand(j, i, bundle);
        if (bundleSendCommand != null) {
            return bundleSendCommand;
        }
        throw new RemoteException("command not support:" + i + ", please update oaf.");
    }

    public synchronized int setAccessoryDormant(boolean z) throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putBoolean(AFConstants.EXTRA_DORMANT_STATE, z);
                try {
                    genericAdapter = this;
                } catch (RemoteException e) {
                    e = e;
                    genericAdapter = this;
                }
                try {
                    int i = genericAdapter.sendCommand(this.mProxy, this.mAppConnectionId, 11, bundle).getInt("statusCode");
                    return i;
                } catch (RemoteException e2) {
                    e = e2;
                    RemoteException remoteException = e;
                    SdkLog.e("GenericAdapter", "exception: connect " + remoteException.getMessage());
                    remoteException.printStackTrace();
                    return -1;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public synchronized int setFlowControlConfig(FlowControlConfig flowControlConfig) throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = flowControlConfig.getBundle();
                SdkLog.i("GenericAdapter[TCTrack]", " setFlowControlConfig(new) = " + flowControlConfig);
                try {
                    genericAdapter = this;
                    try {
                        int i = genericAdapter.sendCommand(this.mProxy, this.mAppConnectionId, 30, bundle).getInt("statusCode");
                        return i;
                    } catch (RemoteException e) {
                        e = e;
                        SdkLog.e("GenericAdapter", "exception: " + e.getMessage());
                        return -1;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    genericAdapter = this;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    @Deprecated
    public synchronized int setTrafficControlConfig(TrafficControlConfig trafficControlConfig) throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = trafficControlConfig.getBundle();
                SdkLog.i("GenericAdapter[TCTrack]", "setTrafficControlConfig(old) = " + trafficControlConfig);
                try {
                    genericAdapter = this;
                    try {
                        int i = genericAdapter.sendCommand(this.mProxy, this.mAppConnectionId, 30, bundle).getInt("statusCode");
                        return i;
                    } catch (RemoteException e) {
                        e = e;
                        SdkLog.e("GenericAdapter", "exception: " + e.getMessage());
                        return -1;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    genericAdapter = this;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }
}
