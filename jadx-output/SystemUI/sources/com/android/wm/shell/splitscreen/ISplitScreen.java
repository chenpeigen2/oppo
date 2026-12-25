package com.android.wm.shell.splitscreen;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.UserHandle;
import android.window.RemoteTransition;
import com.android.internal.logging.InstanceId;
import com.android.wm.shell.splitscreen.ISplitScreenListener;
import com.android.wm.shell.splitscreen.ISplitSelectListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ISplitScreen extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.splitscreen.ISplitScreen";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Default implements ISplitScreen {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void exitSplitScreen(int i) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void exitSplitScreenOnHide(boolean z) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void registerSplitScreenListener(ISplitScreenListener iSplitScreenListener) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void registerSplitSelectListener(ISplitSelectListener iSplitSelectListener) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startIntent(PendingIntent pendingIntent, int i, Intent intent, int i2, Bundle bundle, InstanceId instanceId) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startIntentAndTask(PendingIntent pendingIntent, int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startIntents(PendingIntent pendingIntent, int i, ShortcutInfo shortcutInfo, Bundle bundle, PendingIntent pendingIntent2, int i2, ShortcutInfo shortcutInfo2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startShortcut(String str, String str2, int i, Bundle bundle, UserHandle userHandle, InstanceId instanceId) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startShortcutAndTask(ShortcutInfo shortcutInfo, Bundle bundle, int i, Bundle bundle2, int i2, int i3, RemoteTransition remoteTransition, InstanceId instanceId) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startTask(int i, int i2, Bundle bundle) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startTasks(int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void switchSplitPosition() {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void unregisterSplitScreenListener(ISplitScreenListener iSplitScreenListener) {
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void unregisterSplitSelectListener(ISplitSelectListener iSplitSelectListener) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ISplitScreen {
        static final int TRANSACTION_exitSplitScreen = 6;
        static final int TRANSACTION_exitSplitScreenOnHide = 7;
        static final int TRANSACTION_registerSplitScreenListener = 2;
        static final int TRANSACTION_registerSplitSelectListener = 21;
        static final int TRANSACTION_startIntent = 10;
        static final int TRANSACTION_startIntentAndTask = 17;
        static final int TRANSACTION_startIntents = 20;
        static final int TRANSACTION_startShortcut = 9;
        static final int TRANSACTION_startShortcutAndTask = 18;
        static final int TRANSACTION_startTask = 8;
        static final int TRANSACTION_startTasks = 11;
        static final int TRANSACTION_switchSplitPosition = 23;
        static final int TRANSACTION_unregisterSplitScreenListener = 3;
        static final int TRANSACTION_unregisterSplitSelectListener = 22;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        final class Proxy implements ISplitScreen {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void exitSplitScreen(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void exitSplitScreenOnHide(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return ISplitScreen.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void registerSplitScreenListener(ISplitScreenListener iSplitScreenListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSplitScreenListener);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void registerSplitSelectListener(ISplitSelectListener iSplitSelectListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSplitSelectListener);
                    this.mRemote.transact(21, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void startIntent(PendingIntent pendingIntent, int i, Intent intent, int i2, Bundle bundle, InstanceId instanceId) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeTypedObject(pendingIntent, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(intent, 0);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeTypedObject(instanceId, 0);
                    this.mRemote.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void startIntentAndTask(PendingIntent pendingIntent, int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeTypedObject(pendingIntent, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(bundle2, 0);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    parcelObtain.writeTypedObject(instanceId, 0);
                    this.mRemote.transact(17, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void startIntents(PendingIntent pendingIntent, int i, ShortcutInfo shortcutInfo, Bundle bundle, PendingIntent pendingIntent2, int i2, ShortcutInfo shortcutInfo2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeTypedObject(pendingIntent, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(shortcutInfo, 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeTypedObject(pendingIntent2, 0);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(shortcutInfo2, 0);
                    parcelObtain.writeTypedObject(bundle2, 0);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    parcelObtain.writeTypedObject(instanceId, 0);
                    this.mRemote.transact(20, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void startShortcut(String str, String str2, int i, Bundle bundle, UserHandle userHandle, InstanceId instanceId) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeTypedObject(userHandle, 0);
                    parcelObtain.writeTypedObject(instanceId, 0);
                    this.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void startShortcutAndTask(ShortcutInfo shortcutInfo, Bundle bundle, int i, Bundle bundle2, int i2, int i3, RemoteTransition remoteTransition, InstanceId instanceId) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeTypedObject(shortcutInfo, 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(bundle2, 0);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    parcelObtain.writeTypedObject(instanceId, 0);
                    this.mRemote.transact(18, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void startTask(int i, int i2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void startTasks(int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(bundle2, 0);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    parcelObtain.writeTypedObject(instanceId, 0);
                    this.mRemote.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void switchSplitPosition() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    this.mRemote.transact(23, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void unregisterSplitScreenListener(ISplitScreenListener iSplitScreenListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSplitScreenListener);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.splitscreen.ISplitScreen
            public void unregisterSplitSelectListener(ISplitSelectListener iSplitSelectListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISplitScreen.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSplitSelectListener);
                    this.mRemote.transact(22, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISplitScreen.DESCRIPTOR);
        }

        public static ISplitScreen asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISplitScreen.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISplitScreen)) ? new Proxy(iBinder) : (ISplitScreen) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISplitScreen.DESCRIPTOR);
            }
            if (i == 2) {
                ISplitScreenListener iSplitScreenListenerAsInterface = ISplitScreenListener.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                registerSplitScreenListener(iSplitScreenListenerAsInterface);
            } else if (i == 3) {
                ISplitScreenListener iSplitScreenListenerAsInterface2 = ISplitScreenListener.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                unregisterSplitScreenListener(iSplitScreenListenerAsInterface2);
            } else if (i == 17) {
                PendingIntent pendingIntent = (PendingIntent) parcel.readTypedObject(PendingIntent.CREATOR);
                int i3 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundle = (Bundle) parcel.readTypedObject(creator);
                int i4 = parcel.readInt();
                Bundle bundle2 = (Bundle) parcel.readTypedObject(creator);
                int i5 = parcel.readInt();
                int i6 = parcel.readInt();
                RemoteTransition remoteTransition = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                InstanceId instanceId = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                parcel.enforceNoDataAvail();
                startIntentAndTask(pendingIntent, i3, bundle, i4, bundle2, i5, i6, remoteTransition, instanceId);
            } else if (i != 18) {
                switch (i) {
                    case 6:
                        int i7 = parcel.readInt();
                        parcel.enforceNoDataAvail();
                        exitSplitScreen(i7);
                        break;
                    case 7:
                        boolean z = parcel.readBoolean();
                        parcel.enforceNoDataAvail();
                        exitSplitScreenOnHide(z);
                        break;
                    case 8:
                        int i8 = parcel.readInt();
                        int i9 = parcel.readInt();
                        Bundle bundle3 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                        parcel.enforceNoDataAvail();
                        startTask(i8, i9, bundle3);
                        break;
                    case 9:
                        String string = parcel.readString();
                        String string2 = parcel.readString();
                        int i10 = parcel.readInt();
                        Bundle bundle4 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                        UserHandle userHandle = (UserHandle) parcel.readTypedObject(UserHandle.CREATOR);
                        InstanceId instanceId2 = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                        parcel.enforceNoDataAvail();
                        startShortcut(string, string2, i10, bundle4, userHandle, instanceId2);
                        break;
                    case 10:
                        PendingIntent pendingIntent2 = (PendingIntent) parcel.readTypedObject(PendingIntent.CREATOR);
                        int i11 = parcel.readInt();
                        Intent intent = (Intent) parcel.readTypedObject(Intent.CREATOR);
                        int i12 = parcel.readInt();
                        Bundle bundle5 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                        InstanceId instanceId3 = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                        parcel.enforceNoDataAvail();
                        startIntent(pendingIntent2, i11, intent, i12, bundle5, instanceId3);
                        break;
                    case 11:
                        int i13 = parcel.readInt();
                        Parcelable.Creator creator2 = Bundle.CREATOR;
                        Bundle bundle6 = (Bundle) parcel.readTypedObject(creator2);
                        int i14 = parcel.readInt();
                        Bundle bundle7 = (Bundle) parcel.readTypedObject(creator2);
                        int i15 = parcel.readInt();
                        int i16 = parcel.readInt();
                        RemoteTransition remoteTransition2 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                        InstanceId instanceId4 = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                        parcel.enforceNoDataAvail();
                        startTasks(i13, bundle6, i14, bundle7, i15, i16, remoteTransition2, instanceId4);
                        break;
                    default:
                        switch (i) {
                            case 20:
                                Parcelable.Creator creator3 = PendingIntent.CREATOR;
                                PendingIntent pendingIntent3 = (PendingIntent) parcel.readTypedObject(creator3);
                                int i17 = parcel.readInt();
                                Parcelable.Creator creator4 = ShortcutInfo.CREATOR;
                                ShortcutInfo shortcutInfo = (ShortcutInfo) parcel.readTypedObject(creator4);
                                Parcelable.Creator creator5 = Bundle.CREATOR;
                                Bundle bundle8 = (Bundle) parcel.readTypedObject(creator5);
                                PendingIntent pendingIntent4 = (PendingIntent) parcel.readTypedObject(creator3);
                                int i18 = parcel.readInt();
                                ShortcutInfo shortcutInfo2 = (ShortcutInfo) parcel.readTypedObject(creator4);
                                Bundle bundle9 = (Bundle) parcel.readTypedObject(creator5);
                                int i19 = parcel.readInt();
                                int i20 = parcel.readInt();
                                RemoteTransition remoteTransition3 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                                InstanceId instanceId5 = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                                parcel.enforceNoDataAvail();
                                startIntents(pendingIntent3, i17, shortcutInfo, bundle8, pendingIntent4, i18, shortcutInfo2, bundle9, i19, i20, remoteTransition3, instanceId5);
                                break;
                            case 21:
                                ISplitSelectListener iSplitSelectListenerAsInterface = ISplitSelectListener.Stub.asInterface(parcel.readStrongBinder());
                                parcel.enforceNoDataAvail();
                                registerSplitSelectListener(iSplitSelectListenerAsInterface);
                                break;
                            case 22:
                                ISplitSelectListener iSplitSelectListenerAsInterface2 = ISplitSelectListener.Stub.asInterface(parcel.readStrongBinder());
                                parcel.enforceNoDataAvail();
                                unregisterSplitSelectListener(iSplitSelectListenerAsInterface2);
                                break;
                            case 23:
                                switchSplitPosition();
                                break;
                            default:
                                return super.onTransact(i, parcel, parcel2, i2);
                        }
                }
            } else {
                ShortcutInfo shortcutInfo3 = (ShortcutInfo) parcel.readTypedObject(ShortcutInfo.CREATOR);
                Parcelable.Creator creator6 = Bundle.CREATOR;
                Bundle bundle10 = (Bundle) parcel.readTypedObject(creator6);
                int i21 = parcel.readInt();
                Bundle bundle11 = (Bundle) parcel.readTypedObject(creator6);
                int i22 = parcel.readInt();
                int i23 = parcel.readInt();
                RemoteTransition remoteTransition4 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                InstanceId instanceId6 = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                parcel.enforceNoDataAvail();
                startShortcutAndTask(shortcutInfo3, bundle10, i21, bundle11, i22, i23, remoteTransition4, instanceId6);
            }
            return true;
        }
    }

    void exitSplitScreen(int i);

    void exitSplitScreenOnHide(boolean z);

    void registerSplitScreenListener(ISplitScreenListener iSplitScreenListener);

    void registerSplitSelectListener(ISplitSelectListener iSplitSelectListener);

    void startIntent(PendingIntent pendingIntent, int i, Intent intent, int i2, Bundle bundle, InstanceId instanceId);

    void startIntentAndTask(PendingIntent pendingIntent, int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId);

    void startIntents(PendingIntent pendingIntent, int i, ShortcutInfo shortcutInfo, Bundle bundle, PendingIntent pendingIntent2, int i2, ShortcutInfo shortcutInfo2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId);

    void startShortcut(String str, String str2, int i, Bundle bundle, UserHandle userHandle, InstanceId instanceId);

    void startShortcutAndTask(ShortcutInfo shortcutInfo, Bundle bundle, int i, Bundle bundle2, int i2, int i3, RemoteTransition remoteTransition, InstanceId instanceId);

    void startTask(int i, int i2, Bundle bundle);

    void startTasks(int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId);

    void switchSplitPosition();

    void unregisterSplitScreenListener(ISplitScreenListener iSplitScreenListener);

    void unregisterSplitSelectListener(ISplitSelectListener iSplitSelectListener);
}
