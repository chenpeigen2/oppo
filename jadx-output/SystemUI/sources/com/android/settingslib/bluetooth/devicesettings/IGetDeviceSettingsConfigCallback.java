package com.android.settingslib.bluetooth.devicesettings;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface IGetDeviceSettingsConfigCallback extends IInterface {
    public static final String DESCRIPTOR = "com.android.settingslib.bluetooth.devicesettings.IGetDeviceSettingsConfigCallback";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IGetDeviceSettingsConfigCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.IGetDeviceSettingsConfigCallback
        public void onResult(DeviceSettingsConfigServiceStatus deviceSettingsConfigServiceStatus, DeviceSettingsConfig deviceSettingsConfig) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IGetDeviceSettingsConfigCallback {
        static final int TRANSACTION_onResult = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IGetDeviceSettingsConfigCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IGetDeviceSettingsConfigCallback.DESCRIPTOR;
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.IGetDeviceSettingsConfigCallback
            public void onResult(DeviceSettingsConfigServiceStatus deviceSettingsConfigServiceStatus, DeviceSettingsConfig deviceSettingsConfig) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetDeviceSettingsConfigCallback.DESCRIPTOR);
                    if (deviceSettingsConfigServiceStatus != null) {
                        parcelObtain.writeInt(1);
                        deviceSettingsConfigServiceStatus.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (deviceSettingsConfig != null) {
                        parcelObtain.writeInt(1);
                        deviceSettingsConfig.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IGetDeviceSettingsConfigCallback.DESCRIPTOR);
        }

        public static IGetDeviceSettingsConfigCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGetDeviceSettingsConfigCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGetDeviceSettingsConfigCallback)) ? new Proxy(iBinder) : (IGetDeviceSettingsConfigCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IGetDeviceSettingsConfigCallback.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onResult(parcel.readInt() != 0 ? DeviceSettingsConfigServiceStatus.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? DeviceSettingsConfig.CREATOR.createFromParcel(parcel) : null);
            return true;
        }
    }

    void onResult(DeviceSettingsConfigServiceStatus deviceSettingsConfigServiceStatus, DeviceSettingsConfig deviceSettingsConfig);
}
