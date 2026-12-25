package com.oplus.systemui.keyguard.clockstyle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockServiceCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IOplusKeyguardStyleClockService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IOplusKeyguardStyleClockService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService
        public void onCall(String str, Bundle bundle) {
        }

        @Override // com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService
        public int registerServiceCallback(IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback, String str) {
            return 0;
        }

        @Override // com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService
        public void unregisterServiceCallback(String str) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOplusKeyguardStyleClockService {
        static final int TRANSACTION_onCall = 3;
        static final int TRANSACTION_registerServiceCallback = 1;
        static final int TRANSACTION_unregisterServiceCallback = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IOplusKeyguardStyleClockService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IOplusKeyguardStyleClockService.DESCRIPTOR;
            }

            @Override // com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService
            public void onCall(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusKeyguardStyleClockService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        bundle.readFromParcel(parcelObtain2);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService
            public int registerServiceCallback(IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback, String str) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusKeyguardStyleClockService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOplusKeyguardStyleClockServiceCallback);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService
            public void unregisterServiceCallback(String str) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusKeyguardStyleClockService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOplusKeyguardStyleClockService.DESCRIPTOR);
        }

        public static IOplusKeyguardStyleClockService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOplusKeyguardStyleClockService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOplusKeyguardStyleClockService)) ? new Proxy(iBinder) : (IOplusKeyguardStyleClockService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOplusKeyguardStyleClockService.DESCRIPTOR);
            }
            if (i == 1) {
                IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallbackAsInterface = IOplusKeyguardStyleClockServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                String string = parcel.readString();
                parcel.enforceNoDataAvail();
                int iRegisterServiceCallback = registerServiceCallback(iOplusKeyguardStyleClockServiceCallbackAsInterface, string);
                parcel2.writeNoException();
                parcel2.writeInt(iRegisterServiceCallback);
            } else if (i == 2) {
                String string2 = parcel.readString();
                parcel.enforceNoDataAvail();
                unregisterServiceCallback(string2);
                parcel2.writeNoException();
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                String string3 = parcel.readString();
                Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                parcel.enforceNoDataAvail();
                onCall(string3, bundle);
                parcel2.writeNoException();
                parcel2.writeTypedObject(bundle, 1);
            }
            return true;
        }
    }

    void onCall(String str, Bundle bundle);

    int registerServiceCallback(IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback, String str);

    void unregisterServiceCallback(String str);
}
