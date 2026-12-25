package com.heytap.accessory.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.heytap.accessory.api.IP2pChangeListener;
import com.heytap.accessory.api.IWifiP2pChangeReceiver;
import com.heytap.accessory.bean.DeviceInfo;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IWifiP2pService extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.accessory.api.IWifiP2pService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IWifiP2pService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.accessory.api.IWifiP2pService
        public List<DeviceInfo> getCurrentWifiP2pDevices() {
            return null;
        }

        @Override // com.heytap.accessory.api.IWifiP2pService
        public String joinWifiP2p(DeviceInfo deviceInfo) {
            return null;
        }

        @Override // com.heytap.accessory.api.IWifiP2pService
        public void leaveWifiP2p(DeviceInfo deviceInfo) {
        }

        @Override // com.heytap.accessory.api.IWifiP2pService
        public boolean registerReceiver(IWifiP2pChangeReceiver iWifiP2pChangeReceiver) {
            return false;
        }

        @Override // com.heytap.accessory.api.IWifiP2pService
        public void removeP2pChangeListener(String str) {
        }

        @Override // com.heytap.accessory.api.IWifiP2pService
        public void setP2pChangeListener(String str, IP2pChangeListener iP2pChangeListener) {
        }

        @Override // com.heytap.accessory.api.IWifiP2pService
        public boolean unregisterReceiver(IWifiP2pChangeReceiver iWifiP2pChangeReceiver) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IWifiP2pService {
        static final int TRANSACTION_getCurrentWifiP2pDevices = 1;
        static final int TRANSACTION_joinWifiP2p = 2;
        static final int TRANSACTION_leaveWifiP2p = 3;
        static final int TRANSACTION_registerReceiver = 4;
        static final int TRANSACTION_removeP2pChangeListener = 7;
        static final int TRANSACTION_setP2pChangeListener = 6;
        static final int TRANSACTION_unregisterReceiver = 5;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IWifiP2pService {
            public static IWifiP2pService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.accessory.api.IWifiP2pService
            public List<DeviceInfo> getCurrentWifiP2pDevices() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWifiP2pService.DESCRIPTOR);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCurrentWifiP2pDevices();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(DeviceInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IWifiP2pService.DESCRIPTOR;
            }

            @Override // com.heytap.accessory.api.IWifiP2pService
            public String joinWifiP2p(DeviceInfo deviceInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWifiP2pService.DESCRIPTOR);
                    if (deviceInfo != null) {
                        parcelObtain.writeInt(1);
                        deviceInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        String strJoinWifiP2p = Stub.getDefaultImpl().joinWifiP2p(deviceInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strJoinWifiP2p;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IWifiP2pService
            public void leaveWifiP2p(DeviceInfo deviceInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWifiP2pService.DESCRIPTOR);
                    if (deviceInfo != null) {
                        parcelObtain.writeInt(1);
                        deviceInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().leaveWifiP2p(deviceInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IWifiP2pService
            public boolean registerReceiver(IWifiP2pChangeReceiver iWifiP2pChangeReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWifiP2pService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iWifiP2pChangeReceiver != null ? iWifiP2pChangeReceiver.asBinder() : null);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean zRegisterReceiver = Stub.getDefaultImpl().registerReceiver(iWifiP2pChangeReceiver);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zRegisterReceiver;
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

            @Override // com.heytap.accessory.api.IWifiP2pService
            public void removeP2pChangeListener(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWifiP2pService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().removeP2pChangeListener(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IWifiP2pService
            public void setP2pChangeListener(String str, IP2pChangeListener iP2pChangeListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWifiP2pService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iP2pChangeListener != null ? iP2pChangeListener.asBinder() : null);
                    if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().setP2pChangeListener(str, iP2pChangeListener);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IWifiP2pService
            public boolean unregisterReceiver(IWifiP2pChangeReceiver iWifiP2pChangeReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWifiP2pService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iWifiP2pChangeReceiver != null ? iWifiP2pChangeReceiver.asBinder() : null);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean zUnregisterReceiver = Stub.getDefaultImpl().unregisterReceiver(iWifiP2pChangeReceiver);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zUnregisterReceiver;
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
        }

        public Stub() {
            attachInterface(this, IWifiP2pService.DESCRIPTOR);
        }

        public static IWifiP2pService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IWifiP2pService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IWifiP2pService)) ? new Proxy(iBinder) : (IWifiP2pService) iInterfaceQueryLocalInterface;
        }

        public static IWifiP2pService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IWifiP2pService iWifiP2pService) {
            if (Proxy.sDefaultImpl != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("setDefaultImpl() called twice");
                return false;
            }
            if (iWifiP2pService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iWifiP2pService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(IWifiP2pService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(IWifiP2pService.DESCRIPTOR);
                    List<DeviceInfo> currentWifiP2pDevices = getCurrentWifiP2pDevices();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(currentWifiP2pDevices);
                    return true;
                case 2:
                    parcel.enforceInterface(IWifiP2pService.DESCRIPTOR);
                    String strJoinWifiP2p = joinWifiP2p(parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeString(strJoinWifiP2p);
                    return true;
                case 3:
                    parcel.enforceInterface(IWifiP2pService.DESCRIPTOR);
                    leaveWifiP2p(parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(IWifiP2pService.DESCRIPTOR);
                    boolean zRegisterReceiver = registerReceiver(IWifiP2pChangeReceiver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRegisterReceiver ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface(IWifiP2pService.DESCRIPTOR);
                    boolean zUnregisterReceiver = unregisterReceiver(IWifiP2pChangeReceiver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zUnregisterReceiver ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface(IWifiP2pService.DESCRIPTOR);
                    setP2pChangeListener(parcel.readString(), IP2pChangeListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(IWifiP2pService.DESCRIPTOR);
                    removeP2pChangeListener(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    List<DeviceInfo> getCurrentWifiP2pDevices();

    String joinWifiP2p(DeviceInfo deviceInfo);

    void leaveWifiP2p(DeviceInfo deviceInfo);

    boolean registerReceiver(IWifiP2pChangeReceiver iWifiP2pChangeReceiver);

    void removeP2pChangeListener(String str);

    void setP2pChangeListener(String str, IP2pChangeListener iP2pChangeListener);

    boolean unregisterReceiver(IWifiP2pChangeReceiver iWifiP2pChangeReceiver);
}
