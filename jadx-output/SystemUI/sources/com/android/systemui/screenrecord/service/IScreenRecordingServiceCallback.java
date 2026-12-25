package com.android.systemui.screenrecord.service;

import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IScreenRecordingServiceCallback extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class Default implements IScreenRecordingServiceCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public void onRecordingInterrupted(int i, int i2) {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public void onRecordingSaveError(Uri uri, int i) {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public void onRecordingSaved(Uri uri, Icon icon, int i) {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public void onRecordingStarted() {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public void onSavingRecording(Uri uri, int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IScreenRecordingServiceCallback {
        static final int TRANSACTION_onRecordingInterrupted = 2;
        static final int TRANSACTION_onRecordingSaveError = 5;
        static final int TRANSACTION_onRecordingSaved = 4;
        static final int TRANSACTION_onRecordingStarted = 1;
        static final int TRANSACTION_onSavingRecording = 3;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        final class Proxy implements IScreenRecordingServiceCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IScreenRecordingServiceCallback.DESCRIPTOR;
            }

            @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
            public void onRecordingInterrupted(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IScreenRecordingServiceCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
            public void onRecordingSaveError(Uri uri, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IScreenRecordingServiceCallback.DESCRIPTOR);
                    parcelObtain.writeTypedObject(uri, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
            public void onRecordingSaved(Uri uri, Icon icon, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IScreenRecordingServiceCallback.DESCRIPTOR);
                    parcelObtain.writeTypedObject(uri, 0);
                    parcelObtain.writeTypedObject(icon, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
            public void onRecordingStarted() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IScreenRecordingServiceCallback.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
            public void onSavingRecording(Uri uri, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IScreenRecordingServiceCallback.DESCRIPTOR);
                    parcelObtain.writeTypedObject(uri, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IScreenRecordingServiceCallback.DESCRIPTOR);
        }

        public static IScreenRecordingServiceCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IScreenRecordingServiceCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IScreenRecordingServiceCallback)) ? new Proxy(iBinder) : (IScreenRecordingServiceCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IScreenRecordingServiceCallback.DESCRIPTOR);
            }
            if (i == 1) {
                onRecordingStarted();
            } else if (i == 2) {
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                parcel.enforceNoDataAvail();
                onRecordingInterrupted(i3, i4);
            } else if (i == 3) {
                Uri uri = (Uri) parcel.readTypedObject(Uri.CREATOR);
                int i5 = parcel.readInt();
                parcel.enforceNoDataAvail();
                onSavingRecording(uri, i5);
            } else if (i == 4) {
                Uri uri2 = (Uri) parcel.readTypedObject(Uri.CREATOR);
                Icon icon = (Icon) parcel.readTypedObject(Icon.CREATOR);
                int i6 = parcel.readInt();
                parcel.enforceNoDataAvail();
                onRecordingSaved(uri2, icon, i6);
            } else {
                if (i != 5) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                Uri uri3 = (Uri) parcel.readTypedObject(Uri.CREATOR);
                int i7 = parcel.readInt();
                parcel.enforceNoDataAvail();
                onRecordingSaveError(uri3, i7);
            }
            return true;
        }
    }

    void onRecordingInterrupted(int i, int i2);

    void onRecordingSaveError(Uri uri, int i);

    void onRecordingSaved(Uri uri, Icon icon, int i);

    void onRecordingStarted();

    void onSavingRecording(Uri uri, int i);
}
