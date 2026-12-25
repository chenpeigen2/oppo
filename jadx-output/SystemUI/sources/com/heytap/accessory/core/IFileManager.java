package com.heytap.accessory.core;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.heytap.accessory.api.IDeathCallback;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IFileManager extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.accessory.core.IFileManager";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IFileManager {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.accessory.core.IFileManager
        public boolean handleAuthenticationWithPermission(int i, String str) {
            return false;
        }

        @Override // com.heytap.accessory.core.IFileManager
        public boolean registerCallbackFacilitator(int i, ResultReceiver resultReceiver) {
            return false;
        }

        @Override // com.heytap.accessory.core.IFileManager
        public boolean registerDeathCallback(IDeathCallback iDeathCallback, long j, long j2) {
            return false;
        }

        @Override // com.heytap.accessory.core.IFileManager
        public Bundle sendCommand(String str) {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IFileManager {
        static final int TRANSACTION_handleAuthenticationWithPermission = 3;
        static final int TRANSACTION_registerCallbackFacilitator = 1;
        static final int TRANSACTION_registerDeathCallback = 4;
        static final int TRANSACTION_sendCommand = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IFileManager {
            public static IFileManager sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IFileManager.DESCRIPTOR;
            }

            @Override // com.heytap.accessory.core.IFileManager
            public boolean handleAuthenticationWithPermission(int i, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFileManager.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().handleAuthenticationWithPermission(i, str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.core.IFileManager
            public boolean registerCallbackFacilitator(int i, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFileManager.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (resultReceiver != null) {
                        parcelObtain.writeInt(1);
                        resultReceiver.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean zRegisterCallbackFacilitator = Stub.getDefaultImpl().registerCallbackFacilitator(i, resultReceiver);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zRegisterCallbackFacilitator;
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.core.IFileManager
            public boolean registerDeathCallback(IDeathCallback iDeathCallback, long j, long j2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFileManager.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iDeathCallback != null ? iDeathCallback.asBinder() : null);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean zRegisterDeathCallback = Stub.getDefaultImpl().registerDeathCallback(iDeathCallback, j, j2);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zRegisterDeathCallback;
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.core.IFileManager
            public Bundle sendCommand(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFileManager.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendCommand(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IFileManager.DESCRIPTOR);
        }

        public static IFileManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IFileManager.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IFileManager)) ? new Proxy(iBinder) : (IFileManager) iInterfaceQueryLocalInterface;
        }

        public static IFileManager getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IFileManager iFileManager) {
            if (Proxy.sDefaultImpl != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("setDefaultImpl() called twice");
                return false;
            }
            if (iFileManager == null) {
                return false;
            }
            Proxy.sDefaultImpl = iFileManager;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(IFileManager.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                parcel.enforceInterface(IFileManager.DESCRIPTOR);
                boolean zRegisterCallbackFacilitator = registerCallbackFacilitator(parcel.readInt(), parcel.readInt() != 0 ? (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zRegisterCallbackFacilitator ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(IFileManager.DESCRIPTOR);
                Bundle bundleSendCommand = sendCommand(parcel.readString());
                parcel2.writeNoException();
                if (bundleSendCommand != null) {
                    parcel2.writeInt(1);
                    bundleSendCommand.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(IFileManager.DESCRIPTOR);
                boolean zHandleAuthenticationWithPermission = handleAuthenticationWithPermission(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zHandleAuthenticationWithPermission ? 1 : 0);
                return true;
            }
            if (i != 4) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(IFileManager.DESCRIPTOR);
            boolean zRegisterDeathCallback = registerDeathCallback(IDeathCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readLong(), parcel.readLong());
            parcel2.writeNoException();
            parcel2.writeInt(zRegisterDeathCallback ? 1 : 0);
            return true;
        }
    }

    boolean handleAuthenticationWithPermission(int i, String str);

    boolean registerCallbackFacilitator(int i, ResultReceiver resultReceiver);

    boolean registerDeathCallback(IDeathCallback iDeathCallback, long j, long j2);

    Bundle sendCommand(String str);
}
