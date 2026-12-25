package com.android.settingslib.bluetooth.devicesettings;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface IDeviceSettingsProviderService extends IInterface {
    public static final String DESCRIPTOR = "com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IDeviceSettingsProviderService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService
        public DeviceSettingsProviderServiceStatus getServiceStatus() {
            return null;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService
        public void registerDeviceSettingsListener(DeviceInfo deviceInfo, IDeviceSettingsListener iDeviceSettingsListener) {
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService
        public void unregisterDeviceSettingsListener(DeviceInfo deviceInfo, IDeviceSettingsListener iDeviceSettingsListener) {
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService
        public void updateDeviceSettings(DeviceInfo deviceInfo, DeviceSettingState deviceSettingState) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IDeviceSettingsProviderService {
        static final int TRANSACTION_getServiceStatus = 1;
        static final int TRANSACTION_registerDeviceSettingsListener = 2;
        static final int TRANSACTION_unregisterDeviceSettingsListener = 3;
        static final int TRANSACTION_updateDeviceSettings = 4;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IDeviceSettingsProviderService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IDeviceSettingsProviderService.DESCRIPTOR;
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService
            public DeviceSettingsProviderServiceStatus getServiceStatus() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDeviceSettingsProviderService.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (DeviceSettingsProviderServiceStatus) _Parcel.m5355$$Nest$smreadTypedObject(parcelObtain2, DeviceSettingsProviderServiceStatus.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService
            public void registerDeviceSettingsListener(DeviceInfo deviceInfo, IDeviceSettingsListener iDeviceSettingsListener) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDeviceSettingsProviderService.DESCRIPTOR);
                    _Parcel.m5356$$Nest$smwriteTypedObject(parcelObtain, deviceInfo, 0);
                    parcelObtain.writeStrongInterface(iDeviceSettingsListener);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService
            public void unregisterDeviceSettingsListener(DeviceInfo deviceInfo, IDeviceSettingsListener iDeviceSettingsListener) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDeviceSettingsProviderService.DESCRIPTOR);
                    _Parcel.m5356$$Nest$smwriteTypedObject(parcelObtain, deviceInfo, 0);
                    parcelObtain.writeStrongInterface(iDeviceSettingsListener);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService
            public void updateDeviceSettings(DeviceInfo deviceInfo, DeviceSettingState deviceSettingState) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDeviceSettingsProviderService.DESCRIPTOR);
                    _Parcel.m5356$$Nest$smwriteTypedObject(parcelObtain, deviceInfo, 0);
                    _Parcel.m5356$$Nest$smwriteTypedObject(parcelObtain, deviceSettingState, 0);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IDeviceSettingsProviderService.DESCRIPTOR);
        }

        public static IDeviceSettingsProviderService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDeviceSettingsProviderService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDeviceSettingsProviderService)) ? new Proxy(iBinder) : (IDeviceSettingsProviderService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDeviceSettingsProviderService.DESCRIPTOR);
            }
            if (i == 1) {
                DeviceSettingsProviderServiceStatus serviceStatus = getServiceStatus();
                parcel2.writeNoException();
                _Parcel.m5356$$Nest$smwriteTypedObject(parcel2, serviceStatus, 1);
            } else if (i == 2) {
                registerDeviceSettingsListener((DeviceInfo) _Parcel.m5355$$Nest$smreadTypedObject(parcel, DeviceInfo.CREATOR), IDeviceSettingsListener.Stub.asInterface(parcel.readStrongBinder()));
            } else if (i == 3) {
                unregisterDeviceSettingsListener((DeviceInfo) _Parcel.m5355$$Nest$smreadTypedObject(parcel, DeviceInfo.CREATOR), IDeviceSettingsListener.Stub.asInterface(parcel.readStrongBinder()));
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                updateDeviceSettings((DeviceInfo) _Parcel.m5355$$Nest$smreadTypedObject(parcel, DeviceInfo.CREATOR), (DeviceSettingState) _Parcel.m5355$$Nest$smreadTypedObject(parcel, DeviceSettingState.CREATOR));
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class _Parcel {
        /* renamed from: -$$Nest$smreadTypedObject, reason: not valid java name */
        public static Object m5355$$Nest$smreadTypedObject(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* renamed from: -$$Nest$smwriteTypedObject, reason: not valid java name */
        public static void m5356$$Nest$smwriteTypedObject(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }
    }

    DeviceSettingsProviderServiceStatus getServiceStatus();

    void registerDeviceSettingsListener(DeviceInfo deviceInfo, IDeviceSettingsListener iDeviceSettingsListener);

    void unregisterDeviceSettingsListener(DeviceInfo deviceInfo, IDeviceSettingsListener iDeviceSettingsListener);

    void updateDeviceSettings(DeviceInfo deviceInfo, DeviceSettingState deviceSettingState);
}
