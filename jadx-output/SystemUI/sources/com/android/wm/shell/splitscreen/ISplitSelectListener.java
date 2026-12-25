package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.window.WindowContainerTransaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface ISplitSelectListener extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.splitscreen.ISplitSelectListener";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements ISplitSelectListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.splitscreen.ISplitSelectListener
        public void onRequestSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, WindowContainerTransaction windowContainerTransaction) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ISplitSelectListener {
        static final int TRANSACTION_onRequestSplitSelect = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements ISplitSelectListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return ISplitSelectListener.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.splitscreen.ISplitSelectListener
            public void onRequestSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, WindowContainerTransaction windowContainerTransaction) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitSelectListener.DESCRIPTOR);
                    parcelObtain.writeTypedObject(runningTaskInfo, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(rect, 0);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeTypedObject(windowContainerTransaction, 0);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISplitSelectListener.DESCRIPTOR);
        }

        public static ISplitSelectListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISplitSelectListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISplitSelectListener)) ? new Proxy(iBinder) : (ISplitSelectListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISplitSelectListener.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
            int i3 = parcel.readInt();
            Rect rect = (Rect) parcel.readTypedObject(Rect.CREATOR);
            boolean z = parcel.readBoolean();
            WindowContainerTransaction windowContainerTransaction = (WindowContainerTransaction) parcel.readTypedObject(WindowContainerTransaction.CREATOR);
            parcel.enforceNoDataAvail();
            onRequestSplitSelect(runningTaskInfo, i3, rect, z, windowContainerTransaction);
            return true;
        }
    }

    void onRequestSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, WindowContainerTransaction windowContainerTransaction);
}
