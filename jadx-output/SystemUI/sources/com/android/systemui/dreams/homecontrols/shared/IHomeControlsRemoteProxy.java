package com.android.systemui.dreams.homecontrols.shared;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IHomeControlsRemoteProxy extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IHomeControlsRemoteProxy {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy
        public void registerListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener) {
        }

        @Override // com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy
        public void unregisterListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IHomeControlsRemoteProxy {
        static final int TRANSACTION_registerListenerForCurrentUser = 1;
        static final int TRANSACTION_unregisterListenerForCurrentUser = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IHomeControlsRemoteProxy {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IHomeControlsRemoteProxy.DESCRIPTOR;
            }

            @Override // com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy
            public void registerListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IHomeControlsRemoteProxy.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOnControlsSettingsChangeListener);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy
            public void unregisterListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IHomeControlsRemoteProxy.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOnControlsSettingsChangeListener);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IHomeControlsRemoteProxy.DESCRIPTOR);
        }

        public static IHomeControlsRemoteProxy asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IHomeControlsRemoteProxy.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IHomeControlsRemoteProxy)) ? new Proxy(iBinder) : (IHomeControlsRemoteProxy) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IHomeControlsRemoteProxy.DESCRIPTOR);
            }
            if (i == 1) {
                IOnControlsSettingsChangeListener iOnControlsSettingsChangeListenerAsInterface = IOnControlsSettingsChangeListener.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                registerListenerForCurrentUser(iOnControlsSettingsChangeListenerAsInterface);
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                IOnControlsSettingsChangeListener iOnControlsSettingsChangeListenerAsInterface2 = IOnControlsSettingsChangeListener.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                unregisterListenerForCurrentUser(iOnControlsSettingsChangeListenerAsInterface2);
            }
            return true;
        }
    }

    void registerListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener);

    void unregisterListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener);
}
