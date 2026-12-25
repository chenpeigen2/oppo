package com.android.wm.shell.desktopmode;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IDesktopTaskListener extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.desktopmode.IDesktopTaskListener";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IDesktopTaskListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        public void onActiveDeskChanged(int i, int i2, int i3) {
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        public void onCanCreateDesksChanged(boolean z) {
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        public void onDeskAdded(int i, int i2) {
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        public void onDeskRemoved(int i, int i2) {
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        public void onEnterDesktopModeTransitionStarted(int i) {
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        public void onExitDesktopModeTransitionStarted(int i, boolean z) {
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        public void onListenerConnected(DisplayDeskState[] displayDeskStateArr, boolean z) {
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        @Deprecated
        public void onStashedChanged(int i, boolean z) {
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        public void onTaskAppearingInDeskWithOverviewShowing(int i, int i2, int i3) {
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        public void onTaskbarCornerRoundingUpdate(boolean z, int i) {
        }

        @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
        public void onTasksVisibilityChanged(int i, int i2) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IDesktopTaskListener {
        static final int TRANSACTION_onActiveDeskChanged = 10;
        static final int TRANSACTION_onCanCreateDesksChanged = 7;
        static final int TRANSACTION_onDeskAdded = 8;
        static final int TRANSACTION_onDeskRemoved = 9;
        static final int TRANSACTION_onEnterDesktopModeTransitionStarted = 5;
        static final int TRANSACTION_onExitDesktopModeTransitionStarted = 6;
        static final int TRANSACTION_onListenerConnected = 1;
        static final int TRANSACTION_onStashedChanged = 3;
        static final int TRANSACTION_onTaskAppearingInDeskWithOverviewShowing = 11;
        static final int TRANSACTION_onTaskbarCornerRoundingUpdate = 4;
        static final int TRANSACTION_onTasksVisibilityChanged = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IDesktopTaskListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IDesktopTaskListener.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            public void onActiveDeskChanged(int i, int i2, int i3) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            public void onCanCreateDesksChanged(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            public void onDeskAdded(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            public void onDeskRemoved(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            public void onEnterDesktopModeTransitionStarted(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            public void onExitDesktopModeTransitionStarted(int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            public void onListenerConnected(DisplayDeskState[] displayDeskStateArr, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeTypedArray(displayDeskStateArr, 0);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            @Deprecated
            public void onStashedChanged(int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            public void onTaskAppearingInDeskWithOverviewShowing(int i, int i2, int i3) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            public void onTaskbarCornerRoundingUpdate(boolean z, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.IDesktopTaskListener
            public void onTasksVisibilityChanged(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IDesktopTaskListener.DESCRIPTOR);
        }

        public static IDesktopTaskListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDesktopTaskListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDesktopTaskListener)) ? new Proxy(iBinder) : (IDesktopTaskListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDesktopTaskListener.DESCRIPTOR);
            }
            switch (i) {
                case 1:
                    DisplayDeskState[] displayDeskStateArr = (DisplayDeskState[]) parcel.createTypedArray(DisplayDeskState.CREATOR);
                    boolean z = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    onListenerConnected(displayDeskStateArr, z);
                    return true;
                case 2:
                    int i3 = parcel.readInt();
                    int i4 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onTasksVisibilityChanged(i3, i4);
                    return true;
                case 3:
                    int i5 = parcel.readInt();
                    boolean z2 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    onStashedChanged(i5, z2);
                    return true;
                case 4:
                    boolean z3 = parcel.readBoolean();
                    int i6 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onTaskbarCornerRoundingUpdate(z3, i6);
                    return true;
                case 5:
                    int i7 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onEnterDesktopModeTransitionStarted(i7);
                    return true;
                case 6:
                    int i8 = parcel.readInt();
                    boolean z4 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    onExitDesktopModeTransitionStarted(i8, z4);
                    return true;
                case 7:
                    boolean z5 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    onCanCreateDesksChanged(z5);
                    return true;
                case 8:
                    int i9 = parcel.readInt();
                    int i10 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onDeskAdded(i9, i10);
                    return true;
                case 9:
                    int i11 = parcel.readInt();
                    int i12 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onDeskRemoved(i11, i12);
                    return true;
                case 10:
                    int i13 = parcel.readInt();
                    int i14 = parcel.readInt();
                    int i15 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onActiveDeskChanged(i13, i14, i15);
                    return true;
                case 11:
                    int i16 = parcel.readInt();
                    int i17 = parcel.readInt();
                    int i18 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onTaskAppearingInDeskWithOverviewShowing(i16, i17, i18);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onActiveDeskChanged(int i, int i2, int i3);

    void onCanCreateDesksChanged(boolean z);

    void onDeskAdded(int i, int i2);

    void onDeskRemoved(int i, int i2);

    void onEnterDesktopModeTransitionStarted(int i);

    void onExitDesktopModeTransitionStarted(int i, boolean z);

    void onListenerConnected(DisplayDeskState[] displayDeskStateArr, boolean z);

    @Deprecated
    void onStashedChanged(int i, boolean z);

    void onTaskAppearingInDeskWithOverviewShowing(int i, int i2, int i3);

    void onTaskbarCornerRoundingUpdate(boolean z, int i);

    void onTasksVisibilityChanged(int i, int i2);
}
