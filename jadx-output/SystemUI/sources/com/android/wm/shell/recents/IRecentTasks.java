package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.app.IApplicationThread;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.recents.IRecentTasksListener;
import com.android.wm.shell.recents.IRecentsAnimationRunner;
import com.android.wm.shell.shared.GroupedTaskInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IRecentTasks extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.recents.IRecentTasks";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Default implements IRecentTasks {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.recents.IRecentTasks
        public GroupedTaskInfo[] getRecentTasks(int i, int i2, int i3) {
            return null;
        }

        @Override // com.android.wm.shell.recents.IRecentTasks
        public ActivityManager.RunningTaskInfo[] getRunningTasks(int i) {
            return null;
        }

        @Override // com.android.wm.shell.recents.IRecentTasks
        public void registerRecentTasksListener(IRecentTasksListener iRecentTasksListener) {
        }

        @Override // com.android.wm.shell.recents.IRecentTasks
        public void startRecentsTransition(PendingIntent pendingIntent, Intent intent, Bundle bundle, WindowContainerTransaction windowContainerTransaction, IApplicationThread iApplicationThread, IRecentsAnimationRunner iRecentsAnimationRunner) {
        }

        @Override // com.android.wm.shell.recents.IRecentTasks
        public void unregisterRecentTasksListener(IRecentTasksListener iRecentTasksListener) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class Stub extends Binder implements IRecentTasks {
        static final int TRANSACTION_getRecentTasks = 4;
        static final int TRANSACTION_getRunningTasks = 5;
        static final int TRANSACTION_registerRecentTasksListener = 2;
        static final int TRANSACTION_startRecentsTransition = 6;
        static final int TRANSACTION_unregisterRecentTasksListener = 3;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        final class Proxy implements IRecentTasks {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IRecentTasks.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.recents.IRecentTasks
            public GroupedTaskInfo[] getRecentTasks(int i, int i2, int i3) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentTasks.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (GroupedTaskInfo[]) parcelObtain2.createTypedArray(GroupedTaskInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentTasks
            public ActivityManager.RunningTaskInfo[] getRunningTasks(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentTasks.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ActivityManager.RunningTaskInfo[]) parcelObtain2.createTypedArray(ActivityManager.RunningTaskInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentTasks
            public void registerRecentTasksListener(IRecentTasksListener iRecentTasksListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentTasks.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iRecentTasksListener);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentTasks
            public void startRecentsTransition(PendingIntent pendingIntent, Intent intent, Bundle bundle, WindowContainerTransaction windowContainerTransaction, IApplicationThread iApplicationThread, IRecentsAnimationRunner iRecentsAnimationRunner) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentTasks.DESCRIPTOR);
                    parcelObtain.writeTypedObject(pendingIntent, 0);
                    parcelObtain.writeTypedObject(intent, 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeTypedObject(windowContainerTransaction, 0);
                    parcelObtain.writeStrongInterface(iApplicationThread);
                    parcelObtain.writeStrongInterface(iRecentsAnimationRunner);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentTasks
            public void unregisterRecentTasksListener(IRecentTasksListener iRecentTasksListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentTasks.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iRecentTasksListener);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IRecentTasks.DESCRIPTOR);
        }

        public static IRecentTasks asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IRecentTasks.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IRecentTasks)) ? new Proxy(iBinder) : (IRecentTasks) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IRecentTasks.DESCRIPTOR);
            }
            if (i == 2) {
                IRecentTasksListener iRecentTasksListenerAsInterface = IRecentTasksListener.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                registerRecentTasksListener(iRecentTasksListenerAsInterface);
            } else if (i == 3) {
                IRecentTasksListener iRecentTasksListenerAsInterface2 = IRecentTasksListener.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                unregisterRecentTasksListener(iRecentTasksListenerAsInterface2);
            } else if (i == 4) {
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                int i5 = parcel.readInt();
                parcel.enforceNoDataAvail();
                GroupedTaskInfo[] recentTasks = getRecentTasks(i3, i4, i5);
                parcel2.writeNoException();
                parcel2.writeTypedArray(recentTasks, 1);
            } else if (i == 5) {
                int i6 = parcel.readInt();
                parcel.enforceNoDataAvail();
                ActivityManager.RunningTaskInfo[] runningTasks = getRunningTasks(i6);
                parcel2.writeNoException();
                parcel2.writeTypedArray(runningTasks, 1);
            } else {
                if (i != 6) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                PendingIntent pendingIntent = (PendingIntent) parcel.readTypedObject(PendingIntent.CREATOR);
                Intent intent = (Intent) parcel.readTypedObject(Intent.CREATOR);
                Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                WindowContainerTransaction windowContainerTransaction = (WindowContainerTransaction) parcel.readTypedObject(WindowContainerTransaction.CREATOR);
                IApplicationThread iApplicationThreadAsInterface = IApplicationThread.Stub.asInterface(parcel.readStrongBinder());
                IRecentsAnimationRunner iRecentsAnimationRunnerAsInterface = IRecentsAnimationRunner.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                startRecentsTransition(pendingIntent, intent, bundle, windowContainerTransaction, iApplicationThreadAsInterface, iRecentsAnimationRunnerAsInterface);
            }
            return true;
        }
    }

    GroupedTaskInfo[] getRecentTasks(int i, int i2, int i3);

    ActivityManager.RunningTaskInfo[] getRunningTasks(int i);

    void registerRecentTasksListener(IRecentTasksListener iRecentTasksListener);

    void startRecentsTransition(PendingIntent pendingIntent, Intent intent, Bundle bundle, WindowContainerTransaction windowContainerTransaction, IApplicationThread iApplicationThread, IRecentsAnimationRunner iRecentsAnimationRunner);

    void unregisterRecentTasksListener(IRecentTasksListener iRecentTasksListener);
}
