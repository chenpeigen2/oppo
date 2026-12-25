package com.android.systemui.screenshot.proxy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.systemui.screenshot.proxy.IOnDoneCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IScreenshotProxy extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.screenshot.proxy.IScreenshotProxy";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IScreenshotProxy {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
        public void dismissKeyguard(IOnDoneCallback iOnDoneCallback) {
        }

        @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
        public int getFocusedDisplay() {
            return 0;
        }

        @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
        public boolean isNotificationShadeExpanded() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IScreenshotProxy {
        static final int TRANSACTION_dismissKeyguard = 2;
        static final int TRANSACTION_getFocusedDisplay = 3;
        static final int TRANSACTION_isNotificationShadeExpanded = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IScreenshotProxy {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
            public void dismissKeyguard(IOnDoneCallback iOnDoneCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IScreenshotProxy.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOnDoneCallback);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
            public int getFocusedDisplay() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IScreenshotProxy.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return IScreenshotProxy.DESCRIPTOR;
            }

            @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
            public boolean isNotificationShadeExpanded() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IScreenshotProxy.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readBoolean();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IScreenshotProxy.DESCRIPTOR);
        }

        public static IScreenshotProxy asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IScreenshotProxy.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IScreenshotProxy)) ? new Proxy(iBinder) : (IScreenshotProxy) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IScreenshotProxy.DESCRIPTOR);
            }
            if (i == 1) {
                boolean zIsNotificationShadeExpanded = isNotificationShadeExpanded();
                parcel2.writeNoException();
                parcel2.writeBoolean(zIsNotificationShadeExpanded);
            } else if (i == 2) {
                IOnDoneCallback iOnDoneCallbackAsInterface = IOnDoneCallback.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                dismissKeyguard(iOnDoneCallbackAsInterface);
                parcel2.writeNoException();
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                int focusedDisplay = getFocusedDisplay();
                parcel2.writeNoException();
                parcel2.writeInt(focusedDisplay);
            }
            return true;
        }
    }

    void dismissKeyguard(IOnDoneCallback iOnDoneCallback);

    int getFocusedDisplay();

    boolean isNotificationShadeExpanded();
}
