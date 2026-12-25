package com.android.systemui.screenshot.appclips;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IAppClipsScreenshotHelperService extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IAppClipsScreenshotHelperService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService
        public ScreenshotHardwareBufferInternal takeScreenshot(int i) {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IAppClipsScreenshotHelperService {
        static final int TRANSACTION_takeScreenshot = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IAppClipsScreenshotHelperService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IAppClipsScreenshotHelperService.DESCRIPTOR;
            }

            @Override // com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService
            public ScreenshotHardwareBufferInternal takeScreenshot(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAppClipsScreenshotHelperService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ScreenshotHardwareBufferInternal) parcelObtain2.readTypedObject(ScreenshotHardwareBufferInternal.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IAppClipsScreenshotHelperService.DESCRIPTOR);
        }

        public static IAppClipsScreenshotHelperService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IAppClipsScreenshotHelperService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAppClipsScreenshotHelperService)) ? new Proxy(iBinder) : (IAppClipsScreenshotHelperService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAppClipsScreenshotHelperService.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            int i3 = parcel.readInt();
            parcel.enforceNoDataAvail();
            ScreenshotHardwareBufferInternal screenshotHardwareBufferInternalTakeScreenshot = takeScreenshot(i3);
            parcel2.writeNoException();
            parcel2.writeTypedObject(screenshotHardwareBufferInternalTakeScreenshot, 1);
            return true;
        }
    }

    ScreenshotHardwareBufferInternal takeScreenshot(int i);
}
