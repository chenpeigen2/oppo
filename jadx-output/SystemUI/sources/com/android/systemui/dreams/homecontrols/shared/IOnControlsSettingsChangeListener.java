package com.android.systemui.dreams.homecontrols.shared;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IOnControlsSettingsChangeListener extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IOnControlsSettingsChangeListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener
        public void onControlsSettingsChanged(ComponentName componentName, boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOnControlsSettingsChangeListener {
        static final int TRANSACTION_onControlsSettingsChanged = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IOnControlsSettingsChangeListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IOnControlsSettingsChangeListener.DESCRIPTOR;
            }

            @Override // com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener
            public void onControlsSettingsChanged(ComponentName componentName, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOnControlsSettingsChangeListener.DESCRIPTOR);
                    parcelObtain.writeTypedObject(componentName, 0);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOnControlsSettingsChangeListener.DESCRIPTOR);
        }

        public static IOnControlsSettingsChangeListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOnControlsSettingsChangeListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOnControlsSettingsChangeListener)) ? new Proxy(iBinder) : (IOnControlsSettingsChangeListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOnControlsSettingsChangeListener.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            ComponentName componentName = (ComponentName) parcel.readTypedObject(ComponentName.CREATOR);
            boolean z = parcel.readBoolean();
            parcel.enforceNoDataAvail();
            onControlsSettingsChanged(componentName, z);
            return true;
        }
    }

    void onControlsSettingsChanged(ComponentName componentName, boolean z);
}
