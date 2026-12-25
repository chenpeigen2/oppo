package com.oplus.flashbacksdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IViewsSession extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.flashbacksdk.IViewsSession";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IViewsSession {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.flashbacksdk.IViewsSession
        public void destroy() {
        }

        @Override // com.oplus.flashbacksdk.IViewsSession
        public String getAuthCode() {
            return null;
        }

        @Override // com.oplus.flashbacksdk.IViewsSession
        public String getPackageName() {
            return null;
        }

        @Override // com.oplus.flashbacksdk.IViewsSession
        public int getSdkVersion() {
            return 0;
        }

        @Override // com.oplus.flashbacksdk.IViewsSession
        public void onClick(int i) {
        }

        @Override // com.oplus.flashbacksdk.IViewsSession
        public void onLongClick(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IViewsSession {
        static final int TRANSACTION_destroy = 3;
        static final int TRANSACTION_getAuthCode = 5;
        static final int TRANSACTION_getPackageName = 4;
        static final int TRANSACTION_getSdkVersion = 6;
        static final int TRANSACTION_onClick = 1;
        static final int TRANSACTION_onLongClick = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IViewsSession {
            public static IViewsSession sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.flashbacksdk.IViewsSession
            public void destroy() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsSession.DESCRIPTOR);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().destroy();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsSession
            public String getAuthCode() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsSession.DESCRIPTOR);
                    if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = Stub.getDefaultImpl().getAuthCode();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IViewsSession.DESCRIPTOR;
            }

            @Override // com.oplus.flashbacksdk.IViewsSession
            public String getPackageName() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsSession.DESCRIPTOR);
                    if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = Stub.getDefaultImpl().getPackageName();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsSession
            public int getSdkVersion() {
                int sdkVersion;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsSession.DESCRIPTOR);
                    if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        sdkVersion = parcelObtain2.readInt();
                    } else {
                        sdkVersion = Stub.getDefaultImpl().getSdkVersion();
                    }
                    return sdkVersion;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsSession
            public void onClick(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsSession.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onClick(i);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsSession
            public void onLongClick(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsSession.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onLongClick(i);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IViewsSession.DESCRIPTOR);
        }

        public static IViewsSession asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IViewsSession.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IViewsSession)) ? new Proxy(iBinder) : (IViewsSession) iInterfaceQueryLocalInterface;
        }

        public static IViewsSession getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IViewsSession iViewsSession) {
            if (Proxy.sDefaultImpl != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("setDefaultImpl() called twice");
                return false;
            }
            if (iViewsSession == null) {
                return false;
            }
            Proxy.sDefaultImpl = iViewsSession;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(IViewsSession.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(IViewsSession.DESCRIPTOR);
                    onClick(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(IViewsSession.DESCRIPTOR);
                    onLongClick(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(IViewsSession.DESCRIPTOR);
                    destroy();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(IViewsSession.DESCRIPTOR);
                    String packageName = getPackageName();
                    parcel2.writeNoException();
                    parcel2.writeString(packageName);
                    return true;
                case 5:
                    parcel.enforceInterface(IViewsSession.DESCRIPTOR);
                    String authCode = getAuthCode();
                    parcel2.writeNoException();
                    parcel2.writeString(authCode);
                    return true;
                case 6:
                    parcel.enforceInterface(IViewsSession.DESCRIPTOR);
                    int sdkVersion = getSdkVersion();
                    parcel2.writeNoException();
                    parcel2.writeInt(sdkVersion);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void destroy();

    String getAuthCode();

    String getPackageName();

    int getSdkVersion();

    void onClick(int i);

    void onLongClick(int i);
}
