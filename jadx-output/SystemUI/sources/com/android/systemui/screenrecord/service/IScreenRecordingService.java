package com.android.systemui.screenrecord.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IScreenRecordingService extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.screenrecord.service.IScreenRecordingService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IScreenRecordingService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public void setCallback(IScreenRecordingServiceCallback iScreenRecordingServiceCallback) {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public void startRecording(ScreenRecordingParameters screenRecordingParameters) {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public void stopRecording(int i) {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public void updateParameters(ScreenRecordingParameters screenRecordingParameters) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IScreenRecordingService {
        static final int TRANSACTION_setCallback = 1;
        static final int TRANSACTION_startRecording = 3;
        static final int TRANSACTION_stopRecording = 2;
        static final int TRANSACTION_updateParameters = 4;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IScreenRecordingService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IScreenRecordingService.DESCRIPTOR;
            }

            @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
            public void setCallback(IScreenRecordingServiceCallback iScreenRecordingServiceCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IScreenRecordingService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iScreenRecordingServiceCallback);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
            public void startRecording(ScreenRecordingParameters screenRecordingParameters) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IScreenRecordingService.DESCRIPTOR);
                    parcelObtain.writeTypedObject(screenRecordingParameters, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
            public void stopRecording(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IScreenRecordingService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
            public void updateParameters(ScreenRecordingParameters screenRecordingParameters) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IScreenRecordingService.DESCRIPTOR);
                    parcelObtain.writeTypedObject(screenRecordingParameters, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IScreenRecordingService.DESCRIPTOR);
        }

        public static IScreenRecordingService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IScreenRecordingService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IScreenRecordingService)) ? new Proxy(iBinder) : (IScreenRecordingService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IScreenRecordingService.DESCRIPTOR);
            }
            if (i == 1) {
                IScreenRecordingServiceCallback iScreenRecordingServiceCallbackAsInterface = IScreenRecordingServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                setCallback(iScreenRecordingServiceCallbackAsInterface);
                parcel2.writeNoException();
            } else if (i == 2) {
                int i3 = parcel.readInt();
                parcel.enforceNoDataAvail();
                stopRecording(i3);
                parcel2.writeNoException();
            } else if (i == 3) {
                ScreenRecordingParameters screenRecordingParameters = (ScreenRecordingParameters) parcel.readTypedObject(ScreenRecordingParameters.CREATOR);
                parcel.enforceNoDataAvail();
                startRecording(screenRecordingParameters);
                parcel2.writeNoException();
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                ScreenRecordingParameters screenRecordingParameters2 = (ScreenRecordingParameters) parcel.readTypedObject(ScreenRecordingParameters.CREATOR);
                parcel.enforceNoDataAvail();
                updateParameters(screenRecordingParameters2);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void setCallback(IScreenRecordingServiceCallback iScreenRecordingServiceCallback);

    void startRecording(ScreenRecordingParameters screenRecordingParameters);

    void stopRecording(int i);

    void updateParameters(ScreenRecordingParameters screenRecordingParameters);
}
