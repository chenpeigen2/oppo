package com.pixelworks.hardware;

import android.os.Handler;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.pixelworks.hardware.IrisHalHidlImpl;
import java.util.NoSuchElementException;
import vendor.pixelworks.hardware.display.V1_0.IIris;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IrisHal {
    public final IrisHalAidlImpl mAidlImpl;
    public final boolean mHasIris;
    public final IrisHalHidlImpl mHidlImpl;
    public final boolean mUseAidl;

    public IrisHal() {
        boolean z = false;
        this.mUseAidl = false;
        this.mHasIris = false;
        try {
            if (ServiceManager.isDeclared(IrisHalAidlImpl.INSTANCE_NAME)) {
                IrisHalAidlImpl irisHalAidlImpl = new IrisHalAidlImpl();
                this.mAidlImpl = irisHalAidlImpl;
                if (irisHalAidlImpl.mIris != null) {
                    this.mUseAidl = true;
                    this.mHasIris = true;
                    return;
                }
            }
        } catch (NullPointerException unused) {
        } catch (SecurityException unused2) {
            Log.w("IrisHal", "SELinux denied IIris AIDL");
        }
        try {
            try {
                if (IIris.getService() != null) {
                    z = true;
                }
            } catch (RemoteException unused3) {
            }
            if (z) {
                IrisHalHidlImpl irisHalHidlImpl = new IrisHalHidlImpl();
                this.mHidlImpl = irisHalHidlImpl;
                if (irisHalHidlImpl.mIris != null) {
                    this.mHasIris = true;
                    return;
                }
            }
        } catch (NullPointerException unused4) {
            Log.w("IrisHal", "NullPointerException for IIris HIDL");
        } catch (SecurityException unused5) {
            Log.w("IrisHal", "SELinux denied IIris HIDL");
        } catch (NoSuchElementException unused6) {
            Log.w("IrisHal", "NoSuchElementException for IIris HIDL");
        }
        Log.i("IrisHal", "No found IIris service");
    }

    public final void finalize() throws Throwable {
        IrisHalHidlImpl.AnonymousClass3 anonymousClass3;
        if (this.mHasIris) {
            if (this.mUseAidl) {
                IrisHalAidlImpl irisHalAidlImpl = this.mAidlImpl;
                irisHalAidlImpl.getClass();
                Log.d("IrisHal", "Close IIris AIDL");
                synchronized (irisHalAidlImpl.mLock) {
                    try {
                        vendor.pixelworks.hardware.display.IIris iIris = irisHalAidlImpl.mIris;
                        if (iIris != null && irisHalAidlImpl.mDeathRecipient != null) {
                            iIris.asBinder().unlinkToDeath(irisHalAidlImpl.mDeathRecipient, 0);
                        }
                        irisHalAidlImpl.mIris = null;
                        irisHalAidlImpl.mIrisCallback = null;
                        irisHalAidlImpl.mDeathRecipient = null;
                    } finally {
                    }
                }
            } else {
                IrisHalHidlImpl irisHalHidlImpl = this.mHidlImpl;
                irisHalHidlImpl.getClass();
                Log.d("IrisHal", "Close IIris HIDL");
                synchronized (irisHalHidlImpl.mLock) {
                    try {
                        IIris iIris2 = irisHalHidlImpl.mIris;
                        if (iIris2 != null && (anonymousClass3 = irisHalHidlImpl.mDeathRecipient) != null) {
                            ((IIris.Proxy) iIris2).mRemote.unlinkToDeath(anonymousClass3);
                        }
                    } catch (RemoteException e) {
                        Log.e("IrisHal", "Access IIris failed", e);
                    }
                    irisHalHidlImpl.mIris = null;
                    irisHalHidlImpl.mIrisCallback = null;
                    irisHalHidlImpl.mDeathRecipient = null;
                }
            }
        }
        super.finalize();
    }

    public void setServiceReportHandler(Handler handler) {
        if (this.mHasIris) {
            if (this.mUseAidl) {
                this.mAidlImpl.setServiceReportHandler(handler);
            } else {
                this.mHidlImpl.setServiceReportHandler(handler);
            }
        }
    }
}
