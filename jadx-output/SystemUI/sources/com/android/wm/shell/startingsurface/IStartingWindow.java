package com.android.wm.shell.startingsurface;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.wm.shell.startingsurface.IStartingWindowListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IStartingWindow extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.startingsurface.IStartingWindow";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Default implements IStartingWindow {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.startingsurface.IStartingWindow
        public void setStartingWindowListener(IStartingWindowListener iStartingWindowListener) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class Stub extends Binder implements IStartingWindow {
        static final int TRANSACTION_setStartingWindowListener = 44;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        final class Proxy implements IStartingWindow {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IStartingWindow.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.startingsurface.IStartingWindow
            public void setStartingWindowListener(IStartingWindowListener iStartingWindowListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IStartingWindow.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iStartingWindowListener);
                    this.mRemote.transact(44, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IStartingWindow.DESCRIPTOR);
        }

        public static IStartingWindow asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IStartingWindow.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IStartingWindow)) ? new Proxy(iBinder) : (IStartingWindow) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IStartingWindow.DESCRIPTOR);
            }
            if (i != 44) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            IStartingWindowListener iStartingWindowListenerAsInterface = IStartingWindowListener.Stub.asInterface(parcel.readStrongBinder());
            parcel.enforceNoDataAvail();
            setStartingWindowListener(iStartingWindowListenerAsInterface);
            return true;
        }
    }

    void setStartingWindowListener(IStartingWindowListener iStartingWindowListener);
}
