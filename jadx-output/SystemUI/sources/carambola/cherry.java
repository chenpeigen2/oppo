package carambola;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface cherry extends IInterface {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class carambola extends Binder implements cherry {

        /* renamed from: carambola, reason: collision with root package name */
        public static final /* synthetic */ int f127carambola = 0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: carambola.cherry$carambola$carambola, reason: collision with other inner class name */
        public final class C0054carambola implements cherry {

            /* renamed from: carambola, reason: collision with root package name */
            public IBinder f128carambola;

            public C0054carambola(IBinder iBinder) {
                this.f128carambola = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f128carambola;
            }

            @Override // carambola.cherry
            public final byte[] carambola(String str, String str2, byte[] bArr, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.pantaconnect.service.IOuterIpcInterface");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    if (!this.f128carambola.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = carambola.f127carambola;
                    }
                    parcelObtain2.readException();
                    byte[] bArrCreateByteArray = parcelObtain2.createByteArray();
                    parcelObtain2.readByteArray(bArr);
                    if (parcelObtain2.readInt() != 0) {
                        bundle.readFromParcel(parcelObtain2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return bArrCreateByteArray;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }
    }

    byte[] carambola(String str, String str2, byte[] bArr, Bundle bundle);
}
