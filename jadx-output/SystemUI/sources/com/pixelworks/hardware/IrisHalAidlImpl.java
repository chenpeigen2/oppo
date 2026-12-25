package com.pixelworks.hardware;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.ServiceSpecificException;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import vendor.pixelworks.hardware.display.ContentSamples;
import vendor.pixelworks.hardware.display.IIris;
import vendor.pixelworks.hardware.display.IIrisCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IrisHalAidlImpl {
    public static final String INSTANCE_NAME = DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), IIris.DESCRIPTOR, "/default");
    public final long mCookie;
    public AnonymousClass1 mDeathRecipient;
    public IIris mIris;
    public IrisCallback mIrisCallback;
    public final ArrayList mServiceReportHandlers = new ArrayList();
    public final Object mLock = new Object();
    public boolean mIsDeclared = ServiceManager.isDeclared(INSTANCE_NAME);
    public final boolean mUseDeathRecipient = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.pixelworks.hardware.IrisHalAidlImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements IBinder.DeathRecipient {
        public /* synthetic */ IrisHalAidlImpl this$0;

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Log.w("IrisHal", "Noticed IIris AIDL death");
            synchronized (this.this$0.mLock) {
                try {
                    IIris iIris = this.this$0.mIris;
                    if (iIris != null) {
                        iIris.asBinder().unlinkToDeath(this, 0);
                    }
                    this.this$0.mIris = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class IrisCallback extends IIrisCallback.Stub {
        public IrisCallback() {
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public String getInterfaceHash() {
            return "2ed43099f6182037b92810fc501bddd223a0f0b5";
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public int onCalibratePatternChanged(long j, int i) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public ContentSamples onContentSamplingRequested(long j, int i, long j2) {
            ContentSamples contentSamples = new ContentSamples();
            contentSamples.result = -1;
            return contentSamples;
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public void onDisplayPowerChanged(long j, int i) {
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public void onFeatureChanged(int i, int[] iArr) {
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i2 : iArr) {
                arrayList.add(Integer.valueOf(i2));
            }
            for (int i3 = 0; i3 < IrisHalAidlImpl.this.mServiceReportHandlers.size(); i3++) {
                Handler handler = (Handler) IrisHalAidlImpl.this.mServiceReportHandlers.get(i3);
                if (handler != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    if (iArr.length > 0) {
                        Fragment$5$$ExternalSyntheticOutline0.m(iArr[0], "IrisHal", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onFeatureChanged: ", "="));
                        messageObtain.arg1 = iArr[0];
                        Bundle bundle = new Bundle();
                        bundle.putIntegerArrayList("values", arrayList);
                        messageObtain.setData(bundle);
                    } else {
                        ExifInterface$$ExternalSyntheticOutline1.m(i, "onFeatureChanged: ", "IrisHal");
                        messageObtain.arg1 = 0;
                    }
                    handler.sendMessage(messageObtain);
                }
            }
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public void onRefreshRequested(long j) {
        }
    }

    public IrisHalAidlImpl() throws RemoteException {
        long jMyPid = Process.myPid();
        this.mCookie = jMyPid;
        this.mCookie = (jMyPid << 32) + Process.myTid();
        if (this.mIsDeclared) {
            initialize();
        } else {
            Log.d("IrisHal", "IIris AIDL is not declared");
        }
    }

    public final void initialize() throws RemoteException {
        try {
            IIris iIrisAsInterface = IIris.Stub.asInterface(ServiceManager.waitForDeclaredService(INSTANCE_NAME));
            this.mIris = iIrisAsInterface;
            if (iIrisAsInterface != null) {
                Log.d("IrisHal", "Use IIris AIDL");
                if (!this.mServiceReportHandlers.isEmpty()) {
                    IrisCallback irisCallback = new IrisCallback();
                    this.mIrisCallback = irisCallback;
                    this.mIris.registerCallback(this.mCookie, irisCallback);
                }
                if (this.mUseDeathRecipient) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = this;
                    VarHandle.storeStoreFence();
                    this.mDeathRecipient = anonymousClass1;
                    this.mIris.asBinder().linkToDeath(this.mDeathRecipient, 0);
                }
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
                IIris iIris = this.mIris;
                if (iIris == null) {
                    Log.e("IrisHal", "Can't get IIris");
                    return -2;
                }
                try {
                    return iIris.irisConfigureSet(515, iArr);
                } catch (ServiceSpecificException e) {
                    return e.errorCode;
                } catch (RuntimeException unused) {
                    return -1;
                }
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
                        this.mIris.registerCallback(this.mCookie, irisCallback);
                    } catch (RemoteException e) {
                        Log.e("IrisHal", "Failed to register IrisCallback", e);
                    }
                }
            } finally {
            }
        }
    }
}
