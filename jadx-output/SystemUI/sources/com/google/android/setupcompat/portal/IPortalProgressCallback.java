package com.google.android.setupcompat.portal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IPortalProgressCallback extends IInterface {
    public static final String DESCRIPTOR = "com.google.android.setupcompat.portal.IPortalProgressCallback";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IPortalProgressCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
        public Bundle setComplete(int i, int i2, int[] iArr) {
            return null;
        }

        @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
        public Bundle setFailure(int i, int i2, int[] iArr) {
            return null;
        }

        @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
        public Bundle setPendingReason(int i, int i2, int[] iArr, int i3) {
            return null;
        }

        @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
        public Bundle setProgressCount(int i, int i2, int i3) {
            return null;
        }

        @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
        public Bundle setProgressPercentage(int i) {
            return null;
        }

        @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
        public Bundle setSummary(String str) {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IPortalProgressCallback {
        static final int TRANSACTION_setComplete = 5;
        static final int TRANSACTION_setFailure = 6;
        static final int TRANSACTION_setPendingReason = 4;
        static final int TRANSACTION_setProgressCount = 1;
        static final int TRANSACTION_setProgressPercentage = 2;
        static final int TRANSACTION_setSummary = 3;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IPortalProgressCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IPortalProgressCallback.DESCRIPTOR;
            }

            @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
            public Bundle setComplete(int i, int i2, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPortalProgressCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeIntArray(iArr);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m8958$$Nest$smreadTypedObject(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
            public Bundle setFailure(int i, int i2, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPortalProgressCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeIntArray(iArr);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m8958$$Nest$smreadTypedObject(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
            public Bundle setPendingReason(int i, int i2, int[] iArr, int i3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPortalProgressCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeIntArray(iArr);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m8958$$Nest$smreadTypedObject(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
            public Bundle setProgressCount(int i, int i2, int i3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPortalProgressCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m8958$$Nest$smreadTypedObject(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
            public Bundle setProgressPercentage(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPortalProgressCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m8958$$Nest$smreadTypedObject(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.google.android.setupcompat.portal.IPortalProgressCallback
            public Bundle setSummary(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPortalProgressCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m8958$$Nest$smreadTypedObject(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPortalProgressCallback.DESCRIPTOR);
        }

        public static IPortalProgressCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPortalProgressCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPortalProgressCallback)) ? new Proxy(iBinder) : (IPortalProgressCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IPortalProgressCallback.DESCRIPTOR);
            }
            switch (i) {
                case 1:
                    Bundle progressCount = setProgressCount(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.m8959$$Nest$smwriteTypedObject(parcel2, progressCount);
                    return true;
                case 2:
                    Bundle progressPercentage = setProgressPercentage(parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.m8959$$Nest$smwriteTypedObject(parcel2, progressPercentage);
                    return true;
                case 3:
                    Bundle summary = setSummary(parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.m8959$$Nest$smwriteTypedObject(parcel2, summary);
                    return true;
                case 4:
                    Bundle pendingReason = setPendingReason(parcel.readInt(), parcel.readInt(), parcel.createIntArray(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.m8959$$Nest$smwriteTypedObject(parcel2, pendingReason);
                    return true;
                case 5:
                    Bundle complete = setComplete(parcel.readInt(), parcel.readInt(), parcel.createIntArray());
                    parcel2.writeNoException();
                    _Parcel.m8959$$Nest$smwriteTypedObject(parcel2, complete);
                    return true;
                case 6:
                    Bundle failure = setFailure(parcel.readInt(), parcel.readInt(), parcel.createIntArray());
                    parcel2.writeNoException();
                    _Parcel.m8959$$Nest$smwriteTypedObject(parcel2, failure);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class _Parcel {
        /* renamed from: -$$Nest$smreadTypedObject, reason: not valid java name */
        public static Object m8958$$Nest$smreadTypedObject(Parcel parcel) {
            Parcelable.Creator creator = Bundle.CREATOR;
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* renamed from: -$$Nest$smwriteTypedObject, reason: not valid java name */
        public static void m8959$$Nest$smwriteTypedObject(Parcel parcel, Parcelable parcelable) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                ((Bundle) parcelable).writeToParcel(parcel, 1);
            }
        }
    }

    Bundle setComplete(int i, int i2, int[] iArr);

    Bundle setFailure(int i, int i2, int[] iArr);

    Bundle setPendingReason(int i, int i2, int[] iArr, int i3);

    Bundle setProgressCount(int i, int i2, int i3);

    Bundle setProgressPercentage(int i);

    Bundle setSummary(String str);
}
