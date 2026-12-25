package com.oplus.keyguard;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.widget.RemoteViews;
import com.oplus.keyguard.IKeyguardLockDeadMsgServiceCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IKeyguardLockDeadMsgService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.keyguard.IKeyguardLockDeadMsgService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IKeyguardLockDeadMsgService {
        @Override // com.oplus.keyguard.IKeyguardLockDeadMsgService
        public RemoteViews applyRemoteView(String str, Bundle bundle) {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.keyguard.IKeyguardLockDeadMsgService
        public void onScreenStateChanged(int i) {
        }

        @Override // com.oplus.keyguard.IKeyguardLockDeadMsgService
        public void registerKeyguardLockDeadMsgServiceCallback(IKeyguardLockDeadMsgServiceCallback iKeyguardLockDeadMsgServiceCallback) {
        }

        @Override // com.oplus.keyguard.IKeyguardLockDeadMsgService
        public void unregisterKeyguardLockDeadMsgServiceCallback(IKeyguardLockDeadMsgServiceCallback iKeyguardLockDeadMsgServiceCallback) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IKeyguardLockDeadMsgService {
        static final int TRANSACTION_applyRemoteView = 3;
        static final int TRANSACTION_onScreenStateChanged = 4;
        static final int TRANSACTION_registerKeyguardLockDeadMsgServiceCallback = 1;
        static final int TRANSACTION_unregisterKeyguardLockDeadMsgServiceCallback = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IKeyguardLockDeadMsgService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplus.keyguard.IKeyguardLockDeadMsgService
            public RemoteViews applyRemoteView(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IKeyguardLockDeadMsgService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (RemoteViews) parcelObtain2.readTypedObject(RemoteViews.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IKeyguardLockDeadMsgService.DESCRIPTOR;
            }

            @Override // com.oplus.keyguard.IKeyguardLockDeadMsgService
            public void onScreenStateChanged(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IKeyguardLockDeadMsgService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.keyguard.IKeyguardLockDeadMsgService
            public void registerKeyguardLockDeadMsgServiceCallback(IKeyguardLockDeadMsgServiceCallback iKeyguardLockDeadMsgServiceCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IKeyguardLockDeadMsgService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iKeyguardLockDeadMsgServiceCallback);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.keyguard.IKeyguardLockDeadMsgService
            public void unregisterKeyguardLockDeadMsgServiceCallback(IKeyguardLockDeadMsgServiceCallback iKeyguardLockDeadMsgServiceCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IKeyguardLockDeadMsgService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iKeyguardLockDeadMsgServiceCallback);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IKeyguardLockDeadMsgService.DESCRIPTOR);
        }

        public static IKeyguardLockDeadMsgService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IKeyguardLockDeadMsgService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IKeyguardLockDeadMsgService)) ? new Proxy(iBinder) : (IKeyguardLockDeadMsgService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IKeyguardLockDeadMsgService.DESCRIPTOR);
            }
            if (i == 1) {
                IKeyguardLockDeadMsgServiceCallback iKeyguardLockDeadMsgServiceCallbackAsInterface = IKeyguardLockDeadMsgServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                registerKeyguardLockDeadMsgServiceCallback(iKeyguardLockDeadMsgServiceCallbackAsInterface);
                parcel2.writeNoException();
            } else if (i == 2) {
                IKeyguardLockDeadMsgServiceCallback iKeyguardLockDeadMsgServiceCallbackAsInterface2 = IKeyguardLockDeadMsgServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                unregisterKeyguardLockDeadMsgServiceCallback(iKeyguardLockDeadMsgServiceCallbackAsInterface2);
                parcel2.writeNoException();
            } else if (i == 3) {
                String string = parcel.readString();
                Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                parcel.enforceNoDataAvail();
                RemoteViews remoteViewsApplyRemoteView = applyRemoteView(string, bundle);
                parcel2.writeNoException();
                parcel2.writeTypedObject(remoteViewsApplyRemoteView, 1);
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                int i3 = parcel.readInt();
                parcel.enforceNoDataAvail();
                onScreenStateChanged(i3);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    RemoteViews applyRemoteView(String str, Bundle bundle);

    void onScreenStateChanged(int i);

    void registerKeyguardLockDeadMsgServiceCallback(IKeyguardLockDeadMsgServiceCallback iKeyguardLockDeadMsgServiceCallback);

    void unregisterKeyguardLockDeadMsgServiceCallback(IKeyguardLockDeadMsgServiceCallback iKeyguardLockDeadMsgServiceCallback);
}
