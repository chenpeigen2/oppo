package com.aiunit.aon.utils;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.Surface;
import com.aiunit.aon.utils.IAONEventListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface IAONService extends IInterface {
    public static final String DESCRIPTOR = "com.aiunit.aon.utils.IAONService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IAONService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public int enroll(int i, String str, Surface surface) {
            return 0;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public int getEnrolledFaceCount(int i, String str) {
            return 0;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public String getServerState() {
            return null;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public String getVersionInfo() {
            return null;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public int notifyAON(int i, Bundle bundle) {
            return 0;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public int registerListener(IAONEventListener iAONEventListener, int i) {
            return 0;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public int remove(int i, String str) {
            return 0;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public int setGestureCourseState(int i) {
            return 0;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public int start(int i) {
            return 0;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public int stop(int i) {
            return 0;
        }

        @Override // com.aiunit.aon.utils.IAONService
        public int unRegisterListener(IAONEventListener iAONEventListener, int i) {
            return 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IAONService {
        public static final int TRANSACTION_enroll = 9;
        public static final int TRANSACTION_getEnrolledFaceCount = 8;
        public static final int TRANSACTION_getServerState = 1;
        public static final int TRANSACTION_getVersionInfo = 2;
        public static final int TRANSACTION_notifyAON = 11;
        public static final int TRANSACTION_registerListener = 5;
        public static final int TRANSACTION_remove = 10;
        public static final int TRANSACTION_setGestureCourseState = 7;
        public static final int TRANSACTION_start = 3;
        public static final int TRANSACTION_stop = 4;
        public static final int TRANSACTION_unRegisterListener = 6;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IAONService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.aiunit.aon.utils.IAONService
            public int enroll(int i, String str, Surface surface) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    _Parcel.writeTypedObject(parcelObtain, surface, 0);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.aiunit.aon.utils.IAONService
            public int getEnrolledFaceCount(int i, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IAONService.DESCRIPTOR;
            }

            @Override // com.aiunit.aon.utils.IAONService
            public String getServerState() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.aiunit.aon.utils.IAONService
            public String getVersionInfo() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.aiunit.aon.utils.IAONService
            public int notifyAON(int i, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i2 = parcelObtain2.readInt();
                    if (parcelObtain2.readInt() != 0) {
                        bundle.readFromParcel(parcelObtain2);
                    }
                    return i2;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.aiunit.aon.utils.IAONService
            public int registerListener(IAONEventListener iAONEventListener, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iAONEventListener);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.aiunit.aon.utils.IAONService
            public int remove(int i, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.aiunit.aon.utils.IAONService
            public int setGestureCourseState(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.aiunit.aon.utils.IAONService
            public int start(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.aiunit.aon.utils.IAONService
            public int stop(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.aiunit.aon.utils.IAONService
            public int unRegisterListener(IAONEventListener iAONEventListener, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAONService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iAONEventListener);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IAONService.DESCRIPTOR);
        }

        public static IAONService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IAONService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAONService)) ? new Proxy(iBinder) : (IAONService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAONService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IAONService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    String serverState = getServerState();
                    parcel2.writeNoException();
                    parcel2.writeString(serverState);
                    return true;
                case 2:
                    String versionInfo = getVersionInfo();
                    parcel2.writeNoException();
                    parcel2.writeString(versionInfo);
                    return true;
                case 3:
                    int iStart = start(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStart);
                    return true;
                case 4:
                    int iStop = stop(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStop);
                    return true;
                case 5:
                    int iRegisterListener = registerListener(IAONEventListener.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iRegisterListener);
                    return true;
                case 6:
                    int iUnRegisterListener = unRegisterListener(IAONEventListener.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iUnRegisterListener);
                    return true;
                case 7:
                    int gestureCourseState = setGestureCourseState(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(gestureCourseState);
                    return true;
                case 8:
                    int enrolledFaceCount = getEnrolledFaceCount(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(enrolledFaceCount);
                    return true;
                case 9:
                    int iEnroll = enroll(parcel.readInt(), parcel.readString(), (Surface) _Parcel.readTypedObject(parcel, Surface.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iEnroll);
                    return true;
                case 10:
                    int iRemove = remove(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iRemove);
                    return true;
                case 11:
                    int i3 = parcel.readInt();
                    Bundle bundle = (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR);
                    int iNotifyAON = notifyAON(i3, bundle);
                    parcel2.writeNoException();
                    parcel2.writeInt(iNotifyAON);
                    _Parcel.writeTypedObject(parcel2, bundle, 1);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    int enroll(int i, String str, Surface surface);

    int getEnrolledFaceCount(int i, String str);

    String getServerState();

    String getVersionInfo();

    int notifyAON(int i, Bundle bundle);

    int registerListener(IAONEventListener iAONEventListener, int i);

    int remove(int i, String str);

    int setGestureCourseState(int i);

    int start(int i);

    int stop(int i);

    int unRegisterListener(IAONEventListener iAONEventListener, int i);
}
