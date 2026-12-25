package com.oplus.systemui;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.systemui.ISubDisplayCallBack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ISubDisplayUiControl extends IInterface {
    public static final int AOD_TYPE_FULLSCREEN = 1;
    public static final int AOD_TYPE_NORMAL = 0;
    public static final int AOD_VISIBILITY_OFF_TO_DOZE = 2;
    public static final int AOD_VISIBILITY_OFF_TO_ON = 5;
    public static final int AOD_VISIBILITY_ON_TO_DOZE = 1;
    public static final int AOD_VISIBILITY_SUSPEND_TO_OFF = 4;
    public static final int AOD_VISIBILITY_SUSPEND_TO_ON = 3;
    public static final String DESCRIPTOR = "com.oplus.systemui.ISubDisplayUiControl";
    public static final int STATE_FACE_AND_FINGER_COUNT_DOWN = 16;
    public static final int STATE_FACE_CANCEL = 17;
    public static final int STATE_FACE_COUNT_DOWN = 15;
    public static final int STATE_FACE_ERROR = 4;
    public static final int STATE_FACE_FAILED = 5;
    public static final int STATE_FACE_LOCKOUT = 6;
    public static final int STATE_FACE_SCANNING = 3;
    public static final int STATE_FINGER_ACQUIRED = 7;
    public static final int STATE_FINGER_COUNT_DOWN = 14;
    public static final int STATE_FINGER_FAILED = 10;
    public static final int STATE_FINGER_LOCKOUT = 11;
    public static final int STATE_FINGER_MOVING_PARTIAL_SHIFT = 9;
    public static final int STATE_FINGER_MOVING_TOO_FAST = 8;
    public static final int STATE_LOCKED = 0;
    public static final int STATE_LOCKOUT_FINISH = 12;
    public static final int STATE_LOCK_OPEN = 1;
    public static final int STATE_PASSWORD_COUNT_DOWN = 13;
    public static final int STATE_PASSWORD_LOCKOUT = 2;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements ISubDisplayUiControl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void collapsePanels() {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void enableSystemUIWindow(boolean z, String str) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void onAodAnimationEnd() {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void onAodRemoveNoAnim() {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void onDreamingStart(int i) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void onDreamingStop(int i) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void onHomeCardLeaving() {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void onHomeCardVisible(boolean z) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void registerCallback(ISubDisplayCallBack iSubDisplayCallBack) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void registerClientBinder(IBinder iBinder) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void requestKeyguardOnHomeCard() {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void setCountDownInfo(int i, int i2) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void setLockIconState(int i) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void setSecureState(boolean z) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void setSimSecureState(boolean z, int i) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void setStrongAuthState(int i) {
        }

        @Override // com.oplus.systemui.ISubDisplayUiControl
        public void unRegisterCallback(ISubDisplayCallBack iSubDisplayCallBack) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ISubDisplayUiControl {
        static final int TRANSACTION_collapsePanels = 8;
        static final int TRANSACTION_enableSystemUIWindow = 7;
        static final int TRANSACTION_onAodAnimationEnd = 13;
        static final int TRANSACTION_onAodRemoveNoAnim = 14;
        static final int TRANSACTION_onDreamingStart = 11;
        static final int TRANSACTION_onDreamingStop = 12;
        static final int TRANSACTION_onHomeCardLeaving = 17;
        static final int TRANSACTION_onHomeCardVisible = 16;
        static final int TRANSACTION_registerCallback = 2;
        static final int TRANSACTION_registerClientBinder = 9;
        static final int TRANSACTION_requestKeyguardOnHomeCard = 10;
        static final int TRANSACTION_setCountDownInfo = 5;
        static final int TRANSACTION_setLockIconState = 1;
        static final int TRANSACTION_setSecureState = 6;
        static final int TRANSACTION_setSimSecureState = 15;
        static final int TRANSACTION_setStrongAuthState = 4;
        static final int TRANSACTION_unRegisterCallback = 3;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements ISubDisplayUiControl {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void collapsePanels() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void enableSystemUIWindow(boolean z, String str) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return ISubDisplayUiControl.DESCRIPTOR;
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void onAodAnimationEnd() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void onAodRemoveNoAnim() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void onDreamingStart(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void onDreamingStop(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void onHomeCardLeaving() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void onHomeCardVisible(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void registerCallback(ISubDisplayCallBack iSubDisplayCallBack) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSubDisplayCallBack);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void registerClientBinder(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void requestKeyguardOnHomeCard() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void setCountDownInfo(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void setLockIconState(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void setSecureState(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void setSimSecureState(boolean z, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void setStrongAuthState(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayUiControl
            public void unRegisterCallback(ISubDisplayCallBack iSubDisplayCallBack) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayUiControl.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSubDisplayCallBack);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISubDisplayUiControl.DESCRIPTOR);
        }

        public static ISubDisplayUiControl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISubDisplayUiControl.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISubDisplayUiControl)) ? new Proxy(iBinder) : (ISubDisplayUiControl) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISubDisplayUiControl.DESCRIPTOR);
            }
            switch (i) {
                case 1:
                    int i3 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setLockIconState(i3);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    ISubDisplayCallBack iSubDisplayCallBackAsInterface = ISubDisplayCallBack.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    registerCallback(iSubDisplayCallBackAsInterface);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    ISubDisplayCallBack iSubDisplayCallBackAsInterface2 = ISubDisplayCallBack.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    unRegisterCallback(iSubDisplayCallBackAsInterface2);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    int i4 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setStrongAuthState(i4);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    int i5 = parcel.readInt();
                    int i6 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setCountDownInfo(i5, i6);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    boolean z = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    setSecureState(z);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    boolean z2 = parcel.readBoolean();
                    String string = parcel.readString();
                    parcel.enforceNoDataAvail();
                    enableSystemUIWindow(z2, string);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    collapsePanels();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    IBinder strongBinder = parcel.readStrongBinder();
                    parcel.enforceNoDataAvail();
                    registerClientBinder(strongBinder);
                    parcel2.writeNoException();
                    return true;
                case 10:
                    requestKeyguardOnHomeCard();
                    parcel2.writeNoException();
                    return true;
                case 11:
                    int i7 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onDreamingStart(i7);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    int i8 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onDreamingStop(i8);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    onAodAnimationEnd();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    onAodRemoveNoAnim();
                    parcel2.writeNoException();
                    return true;
                case 15:
                    boolean z3 = parcel.readBoolean();
                    int i9 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setSimSecureState(z3, i9);
                    parcel2.writeNoException();
                    return true;
                case 16:
                    boolean z4 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    onHomeCardVisible(z4);
                    parcel2.writeNoException();
                    return true;
                case 17:
                    onHomeCardLeaving();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void collapsePanels();

    void enableSystemUIWindow(boolean z, String str);

    void onAodAnimationEnd();

    void onAodRemoveNoAnim();

    void onDreamingStart(int i);

    void onDreamingStop(int i);

    void onHomeCardLeaving();

    void onHomeCardVisible(boolean z);

    void registerCallback(ISubDisplayCallBack iSubDisplayCallBack);

    void registerClientBinder(IBinder iBinder);

    void requestKeyguardOnHomeCard();

    void setCountDownInfo(int i, int i2);

    void setLockIconState(int i);

    void setSecureState(boolean z);

    void setSimSecureState(boolean z, int i);

    void setStrongAuthState(int i);

    void unRegisterCallback(ISubDisplayCallBack iSubDisplayCallBack);
}
