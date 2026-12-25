package carambola;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface carambola extends IInterface {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: carambola.carambola$carambola, reason: collision with other inner class name */
    public abstract class AbstractBinderC0052carambola extends Binder implements carambola {
        private static final String DESCRIPTOR = "com.oplus.pantaconnect.service.IOuterIpcCallback";
        public static final int TRANSACTION_callback = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: carambola.carambola$carambola$carambola, reason: collision with other inner class name */
        public final class C0053carambola implements carambola {
            public static carambola cherry;

            /* renamed from: carambola, reason: collision with root package name */
            public IBinder f126carambola;

            public C0053carambola(IBinder iBinder) {
                this.f126carambola = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f126carambola;
            }
        }

        public AbstractBinderC0052carambola() {
            attachInterface(this, DESCRIPTOR);
        }

        public static carambola asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof carambola)) ? new C0053carambola(iBinder) : (carambola) iInterfaceQueryLocalInterface;
        }

        public static carambola getDefaultImpl() {
            return C0053carambola.cherry;
        }

        public static boolean setDefaultImpl(carambola carambolaVar) {
            if (C0053carambola.cherry != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("setDefaultImpl() called twice");
                return false;
            }
            if (carambolaVar == null) {
                return false;
            }
            C0053carambola.cherry = carambolaVar;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            boolean zCallback = callback(parcel.readString(), parcel.createByteArray(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeInt(zCallback ? 1 : 0);
            return true;
        }
    }

    boolean callback(String str, byte[] bArr, Bundle bundle);
}
