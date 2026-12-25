package com.android.systemui.wallet.controller;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.systemui.wallet.controller.IWalletCardsUpdatedListener;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IWalletContextualLocationsService extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.wallet.controller.IWalletContextualLocationsService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IWalletContextualLocationsService {
        @Override // com.android.systemui.wallet.controller.IWalletContextualLocationsService
        public void addWalletCardsUpdatedListener(IWalletCardsUpdatedListener iWalletCardsUpdatedListener) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.wallet.controller.IWalletContextualLocationsService
        public void onWalletContextualLocationsStateUpdated(List<String> list) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IWalletContextualLocationsService {
        static final int TRANSACTION_addWalletCardsUpdatedListener = 1;
        static final int TRANSACTION_onWalletContextualLocationsStateUpdated = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IWalletContextualLocationsService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.android.systemui.wallet.controller.IWalletContextualLocationsService
            public void addWalletCardsUpdatedListener(IWalletCardsUpdatedListener iWalletCardsUpdatedListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWalletContextualLocationsService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iWalletCardsUpdatedListener);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IWalletContextualLocationsService.DESCRIPTOR;
            }

            @Override // com.android.systemui.wallet.controller.IWalletContextualLocationsService
            public void onWalletContextualLocationsStateUpdated(List<String> list) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWalletContextualLocationsService.DESCRIPTOR);
                    parcelObtain.writeStringList(list);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IWalletContextualLocationsService.DESCRIPTOR);
        }

        public static IWalletContextualLocationsService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IWalletContextualLocationsService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IWalletContextualLocationsService)) ? new Proxy(iBinder) : (IWalletContextualLocationsService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IWalletContextualLocationsService.DESCRIPTOR);
            }
            if (i == 1) {
                IWalletCardsUpdatedListener iWalletCardsUpdatedListenerAsInterface = IWalletCardsUpdatedListener.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                addWalletCardsUpdatedListener(iWalletCardsUpdatedListenerAsInterface);
                parcel2.writeNoException();
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                parcel.enforceNoDataAvail();
                onWalletContextualLocationsStateUpdated(arrayListCreateStringArrayList);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void addWalletCardsUpdatedListener(IWalletCardsUpdatedListener iWalletCardsUpdatedListener);

    void onWalletContextualLocationsStateUpdated(List<String> list);
}
