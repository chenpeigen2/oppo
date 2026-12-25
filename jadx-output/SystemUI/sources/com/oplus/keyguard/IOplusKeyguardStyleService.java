package com.oplus.keyguard;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.keyguard.IOplusKeyguardStyleServiceCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IOplusKeyguardStyleService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.keyguard.IOplusKeyguardStyleService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IOplusKeyguardStyleService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.keyguard.IOplusKeyguardStyleService
        public void onCall(String str, Bundle bundle) {
        }

        @Override // com.oplus.keyguard.IOplusKeyguardStyleService
        public int registerOplusKeyguardServiceCallback(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback) {
            return 0;
        }

        @Override // com.oplus.keyguard.IOplusKeyguardStyleService
        public void unregisterOplusKeyguardServiceCallback(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOplusKeyguardStyleService {
        static final int TRANSACTION_onCall = 3;
        static final int TRANSACTION_registerOplusKeyguardServiceCallback = 1;
        static final int TRANSACTION_unregisterOplusKeyguardServiceCallback = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IOplusKeyguardStyleService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IOplusKeyguardStyleService.DESCRIPTOR;
            }

            @Override // com.oplus.keyguard.IOplusKeyguardStyleService
            public void onCall(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusKeyguardStyleService.DESCRIPTOR);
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

            @Override // com.oplus.keyguard.IOplusKeyguardStyleService
            public int registerOplusKeyguardServiceCallback(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusKeyguardStyleService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOplusKeyguardStyleServiceCallback);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.keyguard.IOplusKeyguardStyleService
            public void unregisterOplusKeyguardServiceCallback(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusKeyguardStyleService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOplusKeyguardStyleServiceCallback);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOplusKeyguardStyleService.DESCRIPTOR);
        }

        public static IOplusKeyguardStyleService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOplusKeyguardStyleService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOplusKeyguardStyleService)) ? new Proxy(iBinder) : (IOplusKeyguardStyleService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOplusKeyguardStyleService.DESCRIPTOR);
            }
            if (i == 1) {
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallbackAsInterface = IOplusKeyguardStyleServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                int iRegisterOplusKeyguardServiceCallback = registerOplusKeyguardServiceCallback(iOplusKeyguardStyleServiceCallbackAsInterface);
                parcel2.writeNoException();
                parcel2.writeInt(iRegisterOplusKeyguardServiceCallback);
            } else if (i == 2) {
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallbackAsInterface2 = IOplusKeyguardStyleServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                unregisterOplusKeyguardServiceCallback(iOplusKeyguardStyleServiceCallbackAsInterface2);
                parcel2.writeNoException();
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                String string = parcel.readString();
                Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                parcel.enforceNoDataAvail();
                onCall(string, bundle);
                parcel2.writeNoException();
                parcel2.writeTypedObject(bundle, 1);
            }
            return true;
        }
    }

    void onCall(String str, Bundle bundle);

    int registerOplusKeyguardServiceCallback(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback);

    void unregisterOplusKeyguardServiceCallback(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback);
}
