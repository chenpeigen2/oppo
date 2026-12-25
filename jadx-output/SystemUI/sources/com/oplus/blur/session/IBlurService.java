package com.oplus.blur.session;

import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.SurfaceControl;
import com.oplus.blur.session.IBlurConnection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IBlurService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.blur.session.IBlurService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class Default implements IBlurService {
        @Override // com.oplus.blur.session.IBlurService
        public void addBlurDrawable(int i, int i2, Rect rect, float[] fArr, boolean z, SurfaceControl surfaceControl, IBlurConnection iBlurConnection) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.blur.session.IBlurService
        public Bundle blurBuffers(Bundle bundle) {
            return null;
        }

        @Override // com.oplus.blur.session.IBlurService
        public void pauseBlur(IBlurConnection iBlurConnection) {
        }

        @Override // com.oplus.blur.session.IBlurService
        public void pauseBlurDrawable(IBlurConnection iBlurConnection, int i) {
        }

        @Override // com.oplus.blur.session.IBlurService
        public void removeBlurDrawable(IBlurConnection iBlurConnection, int i) {
        }

        @Override // com.oplus.blur.session.IBlurService
        public void resumeBlur(IBlurConnection iBlurConnection) {
        }

        @Override // com.oplus.blur.session.IBlurService
        public void resumeBlurDrawable(IBlurConnection iBlurConnection, int i, SurfaceControl surfaceControl) {
        }

        @Override // com.oplus.blur.session.IBlurService
        public void setBlurFrequency(IBlurConnection iBlurConnection, int i) {
        }

        @Override // com.oplus.blur.session.IBlurService
        public void setBlurParams(IBlurConnection iBlurConnection, int i, float[] fArr, boolean z) {
        }

        @Override // com.oplus.blur.session.IBlurService
        public void setBlurParamsSync(IBlurConnection iBlurConnection, int i, float[] fArr, boolean z) {
        }

        @Override // com.oplus.blur.session.IBlurService
        public void setBlurPreemptive(IBlurConnection iBlurConnection, boolean z) {
        }

        @Override // com.oplus.blur.session.IBlurService
        public void setCaptureTarget(IBlurConnection iBlurConnection, String str, SurfaceControl surfaceControl, Rect rect, boolean z, int i, long j) {
        }

        @Override // com.oplus.blur.session.IBlurService
        public void updateCapture(IBlurConnection iBlurConnection, SurfaceControl surfaceControl) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IBlurService {
        static final int TRANSACTION_addBlurDrawable = 1;
        static final int TRANSACTION_blurBuffers = 11;
        static final int TRANSACTION_pauseBlur = 5;
        static final int TRANSACTION_pauseBlurDrawable = 9;
        static final int TRANSACTION_removeBlurDrawable = 2;
        static final int TRANSACTION_resumeBlur = 4;
        static final int TRANSACTION_resumeBlurDrawable = 8;
        static final int TRANSACTION_setBlurFrequency = 6;
        static final int TRANSACTION_setBlurParams = 3;
        static final int TRANSACTION_setBlurParamsSync = 12;
        static final int TRANSACTION_setBlurPreemptive = 7;
        static final int TRANSACTION_setCaptureTarget = 13;
        static final int TRANSACTION_updateCapture = 10;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IBlurService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplus.blur.session.IBlurService
            public void addBlurDrawable(int i, int i2, Rect rect, float[] fArr, boolean z, SurfaceControl surfaceControl, IBlurConnection iBlurConnection) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    _Parcel.access$100(parcelObtain, rect, 0);
                    parcelObtain.writeFloatArray(fArr);
                    parcelObtain.writeInt(z ? 1 : 0);
                    _Parcel.access$100(parcelObtain, surfaceControl, 0);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.blur.session.IBlurService
            public Bundle blurBuffers(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    _Parcel.access$100(parcelObtain, bundle, 0);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.access$000(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBlurService.DESCRIPTOR;
            }

            @Override // com.oplus.blur.session.IBlurService
            public void pauseBlur(IBlurConnection iBlurConnection) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurService
            public void pauseBlurDrawable(IBlurConnection iBlurConnection, int i) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurService
            public void removeBlurDrawable(IBlurConnection iBlurConnection, int i) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurService
            public void resumeBlur(IBlurConnection iBlurConnection) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurService
            public void resumeBlurDrawable(IBlurConnection iBlurConnection, int i, SurfaceControl surfaceControl) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    parcelObtain.writeInt(i);
                    _Parcel.access$100(parcelObtain, surfaceControl, 0);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurService
            public void setBlurFrequency(IBlurConnection iBlurConnection, int i) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurService
            public void setBlurParams(IBlurConnection iBlurConnection, int i, float[] fArr, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeFloatArray(fArr);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurService
            public void setBlurParamsSync(IBlurConnection iBlurConnection, int i, float[] fArr, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeFloatArray(fArr);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurService
            public void setBlurPreemptive(IBlurConnection iBlurConnection, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurService
            public void setCaptureTarget(IBlurConnection iBlurConnection, String str, SurfaceControl surfaceControl, Rect rect, boolean z, int i, long j) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    parcelObtain.writeString(str);
                    _Parcel.access$100(parcelObtain, surfaceControl, 0);
                    _Parcel.access$100(parcelObtain, rect, 0);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(13, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurService
            public void updateCapture(IBlurConnection iBlurConnection, SurfaceControl surfaceControl) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBlurConnection);
                    _Parcel.access$100(parcelObtain, surfaceControl, 0);
                    this.mRemote.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBlurService.DESCRIPTOR);
        }

        public static IBlurService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBlurService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBlurService)) ? new Proxy(iBinder) : (IBlurService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBlurService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBlurService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    addBlurDrawable(parcel.readInt(), parcel.readInt(), (Rect) _Parcel.access$000(parcel, Rect.CREATOR), parcel.createFloatArray(), parcel.readInt() != 0, (SurfaceControl) _Parcel.access$000(parcel, SurfaceControl.CREATOR), IBlurConnection.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 2:
                    removeBlurDrawable(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3:
                    setBlurParams(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.createFloatArray(), parcel.readInt() != 0);
                    return true;
                case 4:
                    resumeBlur(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 5:
                    pauseBlur(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 6:
                    setBlurFrequency(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 7:
                    setBlurPreemptive(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt() != 0);
                    return true;
                case 8:
                    resumeBlurDrawable(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (SurfaceControl) _Parcel.access$000(parcel, SurfaceControl.CREATOR));
                    return true;
                case 9:
                    pauseBlurDrawable(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 10:
                    updateCapture(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()), (SurfaceControl) _Parcel.access$000(parcel, SurfaceControl.CREATOR));
                    return true;
                case 11:
                    Bundle bundleBlurBuffers = blurBuffers((Bundle) _Parcel.access$000(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    _Parcel.access$100(parcel2, bundleBlurBuffers, 1);
                    return true;
                case 12:
                    setBlurParamsSync(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.createFloatArray(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    setCaptureTarget(IBlurConnection.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), (SurfaceControl) _Parcel.access$000(parcel, SurfaceControl.CREATOR), (Rect) _Parcel.access$000(parcel, Rect.CREATOR), parcel.readInt() != 0, parcel.readInt(), parcel.readLong());
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class _Parcel {
        public static Object access$000(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void access$100(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }
    }

    void addBlurDrawable(int i, int i2, Rect rect, float[] fArr, boolean z, SurfaceControl surfaceControl, IBlurConnection iBlurConnection);

    Bundle blurBuffers(Bundle bundle);

    void pauseBlur(IBlurConnection iBlurConnection);

    void pauseBlurDrawable(IBlurConnection iBlurConnection, int i);

    void removeBlurDrawable(IBlurConnection iBlurConnection, int i);

    void resumeBlur(IBlurConnection iBlurConnection);

    void resumeBlurDrawable(IBlurConnection iBlurConnection, int i, SurfaceControl surfaceControl);

    void setBlurFrequency(IBlurConnection iBlurConnection, int i);

    void setBlurParams(IBlurConnection iBlurConnection, int i, float[] fArr, boolean z);

    void setBlurParamsSync(IBlurConnection iBlurConnection, int i, float[] fArr, boolean z);

    void setBlurPreemptive(IBlurConnection iBlurConnection, boolean z);

    void setCaptureTarget(IBlurConnection iBlurConnection, String str, SurfaceControl surfaceControl, Rect rect, boolean z, int i, long j);

    void updateCapture(IBlurConnection iBlurConnection, SurfaceControl surfaceControl);
}
