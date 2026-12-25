package com.oplus.splitscreen;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.hardware.HardwareBuffer;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.oplus.splitscreen.ISplitRecommendationCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOplusStackDividerConnection extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.splitscreen.IOplusStackDividerConnection";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class Default implements IOplusStackDividerConnection {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void breakPairedTaskInRecent(int i, int i2) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void dismissSplitScreenMode(int i) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void enterSplitScreenNormal() {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void exitSplitScreen(int i, int i2) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void matainSplitState(boolean z) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void moveTaskAndIntentActivityToSplitScreen(ActivityManager.RunningTaskInfo runningTaskInfo, HardwareBuffer hardwareBuffer, int i, boolean z, int i2, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i3) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void moveTaskToSplitStage(int i, boolean z) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void moveTasksToSplitStages(int i, int i2, int i3, int i4) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void moveToSplitScreen(int i, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i2) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public boolean needInterceptStartForSplitScreen(String str, String str2, boolean z) {
            return false;
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void removeSplitRecommendation(IBinder iBinder) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void setDividerShow(boolean z) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void showEnterMinimizedToast() {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void showNotSupportSplitWarn(CharSequence charSequence, boolean z) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void showSplitRecommendationIfNeed(String str, String str2, ISplitRecommendationCallback iSplitRecommendationCallback, Bundle bundle) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void showSplitToast(int i, Bundle bundle) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void startIntent(PendingIntent pendingIntent, Intent intent, int i, Bundle bundle) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void startPairIntent(Intent intent, Intent intent2, int i, int i2, Bundle bundle) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void startTask(int i, int i2, Bundle bundle) {
        }

        @Override // com.oplus.splitscreen.IOplusStackDividerConnection
        public void toggleSplitScreen(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOplusStackDividerConnection {
        static final int TRANSACTION_breakPairedTaskInRecent = 15;
        static final int TRANSACTION_dismissSplitScreenMode = 2;
        static final int TRANSACTION_enterSplitScreenNormal = 18;
        static final int TRANSACTION_exitSplitScreen = 12;
        static final int TRANSACTION_matainSplitState = 14;
        static final int TRANSACTION_moveTaskAndIntentActivityToSplitScreen = 11;
        static final int TRANSACTION_moveTaskToSplitStage = 6;
        static final int TRANSACTION_moveTasksToSplitStages = 5;
        static final int TRANSACTION_moveToSplitScreen = 8;
        static final int TRANSACTION_needInterceptStartForSplitScreen = 4;
        static final int TRANSACTION_removeSplitRecommendation = 20;
        static final int TRANSACTION_setDividerShow = 7;
        static final int TRANSACTION_showEnterMinimizedToast = 17;
        static final int TRANSACTION_showNotSupportSplitWarn = 9;
        static final int TRANSACTION_showSplitRecommendationIfNeed = 19;
        static final int TRANSACTION_showSplitToast = 16;
        static final int TRANSACTION_startIntent = 13;
        static final int TRANSACTION_startPairIntent = 3;
        static final int TRANSACTION_startTask = 1;
        static final int TRANSACTION_toggleSplitScreen = 10;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        final class Proxy implements IOplusStackDividerConnection {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void breakPairedTaskInRecent(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void dismissSplitScreenMode(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void enterSplitScreenNormal() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    this.mRemote.transact(18, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void exitSplitScreen(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return IOplusStackDividerConnection.DESCRIPTOR;
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void matainSplitState(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void moveTaskAndIntentActivityToSplitScreen(ActivityManager.RunningTaskInfo runningTaskInfo, HardwareBuffer hardwareBuffer, int i, boolean z, int i2, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i3) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeTypedObject(runningTaskInfo, 0);
                    parcelObtain.writeTypedObject(hardwareBuffer, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(pendingIntent, 0);
                    parcelObtain.writeTypedObject(intent, 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void moveTaskToSplitStage(int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void moveTasksToSplitStages(int i, int i2, int i3, int i4) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void moveToSplitScreen(int i, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(pendingIntent, 0);
                    parcelObtain.writeTypedObject(intent, 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public boolean needInterceptStartForSplitScreen(String str, String str2, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readBoolean();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void removeSplitRecommendation(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(20, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void setDividerShow(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void showEnterMinimizedToast() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    this.mRemote.transact(17, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void showNotSupportSplitWarn(CharSequence charSequence, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    if (charSequence != null) {
                        parcelObtain.writeInt(1);
                        TextUtils.writeToParcel(charSequence, parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void showSplitRecommendationIfNeed(String str, String str2, ISplitRecommendationCallback iSplitRecommendationCallback, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iSplitRecommendationCallback);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(19, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void showSplitToast(int i, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(16, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void startIntent(PendingIntent pendingIntent, Intent intent, int i, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeTypedObject(pendingIntent, 0);
                    parcelObtain.writeTypedObject(intent, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void startPairIntent(Intent intent, Intent intent2, int i, int i2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeTypedObject(intent, 0);
                    parcelObtain.writeTypedObject(intent2, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void startTask(int i, int i2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusStackDividerConnection
            public void toggleSplitScreen(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusStackDividerConnection.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOplusStackDividerConnection.DESCRIPTOR);
        }

        public static IOplusStackDividerConnection asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOplusStackDividerConnection.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOplusStackDividerConnection)) ? new Proxy(iBinder) : (IOplusStackDividerConnection) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOplusStackDividerConnection.DESCRIPTOR);
            }
            switch (i) {
                case 1:
                    int i3 = parcel.readInt();
                    int i4 = parcel.readInt();
                    Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    startTask(i3, i4, bundle);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    int i5 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    dismissSplitScreenMode(i5);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    Parcelable.Creator creator = Intent.CREATOR;
                    Intent intent = (Intent) parcel.readTypedObject(creator);
                    Intent intent2 = (Intent) parcel.readTypedObject(creator);
                    int i6 = parcel.readInt();
                    int i7 = parcel.readInt();
                    Bundle bundle2 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    startPairIntent(intent, intent2, i6, i7, bundle2);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    String string = parcel.readString();
                    String string2 = parcel.readString();
                    boolean z = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    boolean zNeedInterceptStartForSplitScreen = needInterceptStartForSplitScreen(string, string2, z);
                    parcel2.writeNoException();
                    parcel2.writeBoolean(zNeedInterceptStartForSplitScreen);
                    return true;
                case 5:
                    int i8 = parcel.readInt();
                    int i9 = parcel.readInt();
                    int i10 = parcel.readInt();
                    int i11 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    moveTasksToSplitStages(i8, i9, i10, i11);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    int i12 = parcel.readInt();
                    boolean z2 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    moveTaskToSplitStage(i12, z2);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    boolean z3 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    setDividerShow(z3);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    int i13 = parcel.readInt();
                    PendingIntent pendingIntent = (PendingIntent) parcel.readTypedObject(PendingIntent.CREATOR);
                    Intent intent3 = (Intent) parcel.readTypedObject(Intent.CREATOR);
                    Bundle bundle3 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    int i14 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    moveToSplitScreen(i13, pendingIntent, intent3, bundle3, i14);
                    parcel2.writeNoException();
                    return true;
                case 9:
                    CharSequence charSequence = (CharSequence) parcel.readTypedObject(TextUtils.CHAR_SEQUENCE_CREATOR);
                    boolean z4 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    showNotSupportSplitWarn(charSequence, z4);
                    parcel2.writeNoException();
                    return true;
                case 10:
                    int i15 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    toggleSplitScreen(i15);
                    parcel2.writeNoException();
                    return true;
                case 11:
                    ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    HardwareBuffer hardwareBuffer = (HardwareBuffer) parcel.readTypedObject(HardwareBuffer.CREATOR);
                    int i16 = parcel.readInt();
                    boolean z5 = parcel.readBoolean();
                    int i17 = parcel.readInt();
                    PendingIntent pendingIntent2 = (PendingIntent) parcel.readTypedObject(PendingIntent.CREATOR);
                    Intent intent4 = (Intent) parcel.readTypedObject(Intent.CREATOR);
                    Bundle bundle4 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    int i18 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    moveTaskAndIntentActivityToSplitScreen(runningTaskInfo, hardwareBuffer, i16, z5, i17, pendingIntent2, intent4, bundle4, i18);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    int i19 = parcel.readInt();
                    int i20 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    exitSplitScreen(i19, i20);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    PendingIntent pendingIntent3 = (PendingIntent) parcel.readTypedObject(PendingIntent.CREATOR);
                    Intent intent5 = (Intent) parcel.readTypedObject(Intent.CREATOR);
                    int i21 = parcel.readInt();
                    Bundle bundle5 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    startIntent(pendingIntent3, intent5, i21, bundle5);
                    parcel2.writeNoException();
                    return true;
                case 14:
                    boolean z6 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    matainSplitState(z6);
                    parcel2.writeNoException();
                    return true;
                case 15:
                    int i22 = parcel.readInt();
                    int i23 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    breakPairedTaskInRecent(i22, i23);
                    parcel2.writeNoException();
                    return true;
                case 16:
                    int i24 = parcel.readInt();
                    Bundle bundle6 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    showSplitToast(i24, bundle6);
                    return true;
                case 17:
                    showEnterMinimizedToast();
                    return true;
                case 18:
                    enterSplitScreenNormal();
                    return true;
                case 19:
                    String string3 = parcel.readString();
                    String string4 = parcel.readString();
                    ISplitRecommendationCallback iSplitRecommendationCallbackAsInterface = ISplitRecommendationCallback.Stub.asInterface(parcel.readStrongBinder());
                    Bundle bundle7 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    showSplitRecommendationIfNeed(string3, string4, iSplitRecommendationCallbackAsInterface, bundle7);
                    return true;
                case 20:
                    IBinder strongBinder = parcel.readStrongBinder();
                    parcel.enforceNoDataAvail();
                    removeSplitRecommendation(strongBinder);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void breakPairedTaskInRecent(int i, int i2);

    void dismissSplitScreenMode(int i);

    void enterSplitScreenNormal();

    void exitSplitScreen(int i, int i2);

    void matainSplitState(boolean z);

    void moveTaskAndIntentActivityToSplitScreen(ActivityManager.RunningTaskInfo runningTaskInfo, HardwareBuffer hardwareBuffer, int i, boolean z, int i2, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i3);

    void moveTaskToSplitStage(int i, boolean z);

    void moveTasksToSplitStages(int i, int i2, int i3, int i4);

    void moveToSplitScreen(int i, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i2);

    boolean needInterceptStartForSplitScreen(String str, String str2, boolean z);

    void removeSplitRecommendation(IBinder iBinder);

    void setDividerShow(boolean z);

    void showEnterMinimizedToast();

    void showNotSupportSplitWarn(CharSequence charSequence, boolean z);

    void showSplitRecommendationIfNeed(String str, String str2, ISplitRecommendationCallback iSplitRecommendationCallback, Bundle bundle);

    void showSplitToast(int i, Bundle bundle);

    void startIntent(PendingIntent pendingIntent, Intent intent, int i, Bundle bundle);

    void startPairIntent(Intent intent, Intent intent2, int i, int i2, Bundle bundle);

    void startTask(int i, int i2, Bundle bundle);

    void toggleSplitScreen(int i);
}
