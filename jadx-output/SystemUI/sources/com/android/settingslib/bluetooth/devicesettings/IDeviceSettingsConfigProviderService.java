package com.android.settingslib.bluetooth.devicesettings;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.settingslib.bluetooth.devicesettings.IGetDeviceSettingsConfigCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface IDeviceSettingsConfigProviderService extends IInterface {
    public static final String DESCRIPTOR = "com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsConfigProviderService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IDeviceSettingsConfigProviderService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsConfigProviderService
        public void getDeviceSettingsConfig(DeviceInfo deviceInfo, IGetDeviceSettingsConfigCallback iGetDeviceSettingsConfigCallback) {
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsConfigProviderService
        public void getDeviceSettingsConfigWithOptions(DeviceInfo deviceInfo, IGetDeviceSettingsConfigCallback iGetDeviceSettingsConfigCallback, DeviceSettingConfigOptions deviceSettingConfigOptions) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IDeviceSettingsConfigProviderService {
        static final int TRANSACTION_getDeviceSettingsConfig = 1;
        static final int TRANSACTION_getDeviceSettingsConfigWithOptions = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IDeviceSettingsConfigProviderService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsConfigProviderService
            public void getDeviceSettingsConfig(DeviceInfo deviceInfo, IGetDeviceSettingsConfigCallback iGetDeviceSettingsConfigCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDeviceSettingsConfigProviderService.DESCRIPTOR);
                    if (deviceInfo != null) {
                        parcelObtain.writeInt(1);
                        deviceInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongInterface(iGetDeviceSettingsConfigCallback);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsConfigProviderService
            public void getDeviceSettingsConfigWithOptions(DeviceInfo deviceInfo, IGetDeviceSettingsConfigCallback iGetDeviceSettingsConfigCallback, DeviceSettingConfigOptions deviceSettingConfigOptions) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDeviceSettingsConfigProviderService.DESCRIPTOR);
                    if (deviceInfo != null) {
                        parcelObtain.writeInt(1);
                        deviceInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongInterface(iGetDeviceSettingsConfigCallback);
                    if (deviceSettingConfigOptions != null) {
                        parcelObtain.writeInt(1);
                        deviceSettingConfigOptions.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return IDeviceSettingsConfigProviderService.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IDeviceSettingsConfigProviderService.DESCRIPTOR);
        }

        public static IDeviceSettingsConfigProviderService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDeviceSettingsConfigProviderService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDeviceSettingsConfigProviderService)) ? new Proxy(iBinder) : (IDeviceSettingsConfigProviderService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDeviceSettingsConfigProviderService.DESCRIPTOR);
            }
            if (i == 1) {
                getDeviceSettingsConfig((DeviceInfo) (parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null), IGetDeviceSettingsConfigCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            getDeviceSettingsConfigWithOptions(parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null, IGetDeviceSettingsConfigCallback.Stub.asInterface(parcel.readStrongBinder()), (DeviceSettingConfigOptions) (parcel.readInt() != 0 ? DeviceSettingConfigOptions.CREATOR.createFromParcel(parcel) : null));
            parcel2.writeNoException();
            return true;
        }
    }

    void getDeviceSettingsConfig(DeviceInfo deviceInfo, IGetDeviceSettingsConfigCallback iGetDeviceSettingsConfigCallback);

    void getDeviceSettingsConfigWithOptions(DeviceInfo deviceInfo, IGetDeviceSettingsConfigCallback iGetDeviceSettingsConfigCallback, DeviceSettingConfigOptions deviceSettingConfigOptions);
}
