package com.oplus.wallpapers.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IInspirationThemeApplyService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.wallpapers.aidl.IInspirationThemeApplyService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IInspirationThemeApplyService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.wallpapers.aidl.IInspirationThemeApplyService
        public boolean reapplyCurrentThemeClock() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IInspirationThemeApplyService {
        static final int TRANSACTION_reapplyCurrentThemeClock = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IInspirationThemeApplyService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IInspirationThemeApplyService.DESCRIPTOR;
            }

            @Override // com.oplus.wallpapers.aidl.IInspirationThemeApplyService
            public boolean reapplyCurrentThemeClock() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IInspirationThemeApplyService.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readBoolean();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IInspirationThemeApplyService.DESCRIPTOR);
        }

        public static IInspirationThemeApplyService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IInspirationThemeApplyService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IInspirationThemeApplyService)) ? new Proxy(iBinder) : (IInspirationThemeApplyService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IInspirationThemeApplyService.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            boolean zReapplyCurrentThemeClock = reapplyCurrentThemeClock();
            parcel2.writeNoException();
            parcel2.writeBoolean(zReapplyCurrentThemeClock);
            return true;
        }
    }

    boolean reapplyCurrentThemeClock();
}
