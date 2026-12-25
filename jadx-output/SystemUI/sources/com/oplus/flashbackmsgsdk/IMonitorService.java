package com.oplus.flashbackmsgsdk;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.flashbackmsgsdk.IMonitorListener;
import com.oplus.flashbackmsgsdk.ISendCallback;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IMonitorService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.flashbackmsgsdk.IMonitorService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class Default implements IMonitorService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public boolean isSupported() {
            return false;
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void registerListener(IMonitorListener iMonitorListener) {
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void registerListenerWithOption(IMonitorListener iMonitorListener, Bundle bundle) {
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void registerPackageListener(String str, IMonitorListener iMonitorListener) {
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void registerTagListener(int i, IMonitorListener iMonitorListener) {
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void send(MessageStub messageStub, int i, ISendCallback iSendCallback) {
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void unregisterListener(IMonitorListener iMonitorListener) {
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void unregisterPackageListener(String str, IMonitorListener iMonitorListener) {
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void unregisterTagListener(int i, IMonitorListener iMonitorListener) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IMonitorService {
        static final int TRANSACTION_isSupported = 1;
        static final int TRANSACTION_registerListener = 2;
        static final int TRANSACTION_registerListenerWithOption = 3;
        static final int TRANSACTION_registerPackageListener = 7;
        static final int TRANSACTION_registerTagListener = 5;
        static final int TRANSACTION_send = 9;
        static final int TRANSACTION_unregisterListener = 4;
        static final int TRANSACTION_unregisterPackageListener = 8;
        static final int TRANSACTION_unregisterTagListener = 6;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        class Proxy implements IMonitorService {
            public static IMonitorService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMonitorService.DESCRIPTOR;
            }

            @Override // com.oplus.flashbackmsgsdk.IMonitorService
            public boolean isSupported() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMonitorService.DESCRIPTOR);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isSupported();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.flashbackmsgsdk.IMonitorService
            public void registerListener(IMonitorListener iMonitorListener) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMonitorService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iMonitorListener != null ? iMonitorListener.asBinder() : null);
                    if (this.mRemote.transact(2, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().registerListener(iMonitorListener);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbackmsgsdk.IMonitorService
            public void registerListenerWithOption(IMonitorListener iMonitorListener, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMonitorService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iMonitorListener != null ? iMonitorListener.asBinder() : null);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(3, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().registerListenerWithOption(iMonitorListener, bundle);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbackmsgsdk.IMonitorService
            public void registerPackageListener(String str, IMonitorListener iMonitorListener) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMonitorService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iMonitorListener != null ? iMonitorListener.asBinder() : null);
                    if (this.mRemote.transact(7, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().registerPackageListener(str, iMonitorListener);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbackmsgsdk.IMonitorService
            public void registerTagListener(int i, IMonitorListener iMonitorListener) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMonitorService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iMonitorListener != null ? iMonitorListener.asBinder() : null);
                    if (this.mRemote.transact(5, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().registerTagListener(i, iMonitorListener);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbackmsgsdk.IMonitorService
            public void send(MessageStub messageStub, int i, ISendCallback iSendCallback) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMonitorService.DESCRIPTOR);
                    if (messageStub != null) {
                        parcelObtain.writeInt(1);
                        messageStub.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iSendCallback != null ? iSendCallback.asBinder() : null);
                    if (this.mRemote.transact(9, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().send(messageStub, i, iSendCallback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbackmsgsdk.IMonitorService
            public void unregisterListener(IMonitorListener iMonitorListener) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMonitorService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iMonitorListener != null ? iMonitorListener.asBinder() : null);
                    if (this.mRemote.transact(4, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().unregisterListener(iMonitorListener);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbackmsgsdk.IMonitorService
            public void unregisterPackageListener(String str, IMonitorListener iMonitorListener) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMonitorService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iMonitorListener != null ? iMonitorListener.asBinder() : null);
                    if (this.mRemote.transact(8, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().unregisterPackageListener(str, iMonitorListener);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbackmsgsdk.IMonitorService
            public void unregisterTagListener(int i, IMonitorListener iMonitorListener) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMonitorService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iMonitorListener != null ? iMonitorListener.asBinder() : null);
                    if (this.mRemote.transact(6, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().unregisterTagListener(i, iMonitorListener);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, IMonitorService.DESCRIPTOR);
        }

        public static IMonitorService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IMonitorService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMonitorService)) ? new Proxy(iBinder) : (IMonitorService) iInterfaceQueryLocalInterface;
        }

        public static IMonitorService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IMonitorService iMonitorService) {
            if (Proxy.sDefaultImpl != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("setDefaultImpl() called twice");
                return false;
            }
            if (iMonitorService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iMonitorService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(IMonitorService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(IMonitorService.DESCRIPTOR);
                    boolean zIsSupported = isSupported();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSupported ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface(IMonitorService.DESCRIPTOR);
                    registerListener(IMonitorListener.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 3:
                    parcel.enforceInterface(IMonitorService.DESCRIPTOR);
                    registerListenerWithOption(IMonitorListener.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 4:
                    parcel.enforceInterface(IMonitorService.DESCRIPTOR);
                    unregisterListener(IMonitorListener.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 5:
                    parcel.enforceInterface(IMonitorService.DESCRIPTOR);
                    registerTagListener(parcel.readInt(), IMonitorListener.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 6:
                    parcel.enforceInterface(IMonitorService.DESCRIPTOR);
                    unregisterTagListener(parcel.readInt(), IMonitorListener.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 7:
                    parcel.enforceInterface(IMonitorService.DESCRIPTOR);
                    registerPackageListener(parcel.readString(), IMonitorListener.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 8:
                    parcel.enforceInterface(IMonitorService.DESCRIPTOR);
                    unregisterPackageListener(parcel.readString(), IMonitorListener.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 9:
                    parcel.enforceInterface(IMonitorService.DESCRIPTOR);
                    send(parcel.readInt() != 0 ? MessageStub.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), ISendCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    boolean isSupported();

    void registerListener(IMonitorListener iMonitorListener);

    void registerListenerWithOption(IMonitorListener iMonitorListener, Bundle bundle);

    void registerPackageListener(String str, IMonitorListener iMonitorListener);

    void registerTagListener(int i, IMonitorListener iMonitorListener);

    void send(MessageStub messageStub, int i, ISendCallback iSendCallback);

    void unregisterListener(IMonitorListener iMonitorListener);

    void unregisterPackageListener(String str, IMonitorListener iMonitorListener);

    void unregisterTagListener(int i, IMonitorListener iMonitorListener);
}
