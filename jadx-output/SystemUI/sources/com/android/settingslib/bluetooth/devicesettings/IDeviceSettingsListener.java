package com.android.settingslib.bluetooth.devicesettings;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface IDeviceSettingsListener extends IInterface {
    public static final String DESCRIPTOR = "com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsListener";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IDeviceSettingsListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsListener
        public void onDeviceSettingsChanged(List<DeviceSetting> list) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IDeviceSettingsListener {
        static final int TRANSACTION_onDeviceSettingsChanged = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IDeviceSettingsListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IDeviceSettingsListener.DESCRIPTOR;
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsListener
            public void onDeviceSettingsChanged(List<DeviceSetting> list) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDeviceSettingsListener.DESCRIPTOR);
                    if (list == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        int size = list.size();
                        parcelObtain.writeInt(size);
                        for (int i = 0; i < size; i++) {
                            DeviceSetting deviceSetting = list.get(i);
                            if (deviceSetting != null) {
                                parcelObtain.writeInt(1);
                                deviceSetting.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                        }
                    }
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IDeviceSettingsListener.DESCRIPTOR);
        }

        public static IDeviceSettingsListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDeviceSettingsListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDeviceSettingsListener)) ? new Proxy(iBinder) : (IDeviceSettingsListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDeviceSettingsListener.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onDeviceSettingsChanged(parcel.createTypedArrayList(DeviceSetting.CREATOR));
            return true;
        }
    }

    void onDeviceSettingsChanged(List<DeviceSetting> list);
}
