package com.pixelworks.hardware;

import android.os.Handler;
import android.os.HwBinder;
import android.os.IHwBinder;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import vendor.pixelworks.hardware.display.V1_0.IIris;
import vendor.pixelworks.hardware.display.V1_0.IIrisCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IrisHalHidlImpl {
    public final long mCookie;
    public AnonymousClass3 mDeathRecipient;
    public IIris mIris;
    public IrisCallback mIrisCallback;
    public boolean mIsDeclared;
    public final ArrayList mServiceReportHandlers = new ArrayList();
    public final Object mLock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.pixelworks.hardware.IrisHalHidlImpl$3, reason: invalid class name */
    public final class AnonymousClass3 implements IHwBinder.DeathRecipient {
        public /* synthetic */ IrisHalHidlImpl this$0;

        public final void serviceDied(long j) {
            Log.w("IrisHal", "Noticed IIris HIDL death");
            synchronized (this.this$0.mLock) {
                try {
                    ((IIris.Proxy) this.this$0.mIris).mRemote.unlinkToDeath(this);
                } catch (RemoteException e) {
                    Log.e("IrisHal", "Access IIris failed", e);
                }
                this.this$0.mIris = null;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IrisCallback extends IIrisCallback.Stub {
        public IrisCallback() {
        }
    }

    public IrisHalHidlImpl() {
        boolean z = false;
        try {
            if (IIris.getService() != null) {
                z = true;
            }
        } catch (RemoteException unused) {
        }
        this.mIsDeclared = z;
        long jMyPid = Process.myPid();
        this.mCookie = jMyPid;
        this.mCookie = (jMyPid << 32) + Process.myTid();
        if (this.mIsDeclared) {
            initialize();
        } else {
            Log.d("IrisHal", "IIris HIDL is not declared");
        }
    }

    public final void initialize() {
        try {
            IIris iIrisAsInterface = IIris.asInterface(HwBinder.getService("vendor.pixelworks.hardware.display@1.0::IIris", "default", true));
            this.mIris = iIrisAsInterface;
            if (iIrisAsInterface != null) {
                Log.d("IrisHal", "Use IIris HIDL");
                boolean zIsEmpty = this.mServiceReportHandlers.isEmpty();
                long j = this.mCookie;
                if (!zIsEmpty) {
                    IrisCallback irisCallback = new IrisCallback();
                    this.mIrisCallback = irisCallback;
                    ((IIris.Proxy) this.mIris).registerCallback2(j, irisCallback);
                }
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = this;
                VarHandle.storeStoreFence();
                this.mDeathRecipient = anonymousClass3;
                ((IIris.Proxy) this.mIris).mRemote.linkToDeath(anonymousClass3, j);
            }
        } catch (RemoteException e) {
            Log.e("IrisHal", "Call IIris API failed", e);
        } catch (NoSuchElementException e2) {
            this.mIsDeclared = false;
            Log.e("IrisHal", "Access IIris failed", e2);
        }
    }

    public final int irisConfigureSet(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            Log.i("IrisHal", String.format("Set %3d = (%d,%d)", 515, Integer.valueOf(i), Integer.valueOf(iArr[i])));
        }
        if (!this.mIsDeclared) {
            Log.e("IrisHal", "IIris service is not declared.");
            return -2;
        }
        synchronized (this.mLock) {
            try {
                if (this.mIris == null) {
                    initialize();
                }
                if (this.mIris == null) {
                    Log.e("IrisHal", "Can't get IIris");
                    return -2;
                }
                ArrayList arrayList = new ArrayList(iArr.length);
                for (int i2 : iArr) {
                    arrayList.add(Integer.valueOf(i2));
                }
                return ((IIris.Proxy) this.mIris).irisConfigureSet(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setServiceReportHandler(Handler handler) {
        synchronized (this.mLock) {
            for (int i = 0; i < this.mServiceReportHandlers.size(); i++) {
                try {
                    this.mServiceReportHandlers.set(i, null);
                } finally {
                }
            }
        }
        synchronized (this.mLock) {
            try {
                if (!this.mServiceReportHandlers.contains(handler)) {
                    this.mServiceReportHandlers.add(handler);
                }
                if (this.mIris != null && this.mIrisCallback == null) {
                    IrisCallback irisCallback = new IrisCallback();
                    this.mIrisCallback = irisCallback;
                    try {
                        ((IIris.Proxy) this.mIris).registerCallback2(this.mCookie, irisCallback);
                    } catch (RemoteException e) {
                        Log.e("IrisHal", "Failed to register IrisCallback", e);
                    }
                }
            } finally {
            }
        }
    }
}
