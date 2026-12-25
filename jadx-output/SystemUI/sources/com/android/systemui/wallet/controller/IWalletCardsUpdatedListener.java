package com.android.systemui.wallet.controller;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.service.quickaccesswallet.WalletCard;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IWalletCardsUpdatedListener extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.wallet.controller.IWalletCardsUpdatedListener";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IWalletCardsUpdatedListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.wallet.controller.IWalletCardsUpdatedListener
        public void registerNewWalletCards(List<WalletCard> list) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IWalletCardsUpdatedListener {
        static final int TRANSACTION_registerNewWalletCards = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IWalletCardsUpdatedListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IWalletCardsUpdatedListener.DESCRIPTOR;
            }

            @Override // com.android.systemui.wallet.controller.IWalletCardsUpdatedListener
            public void registerNewWalletCards(List<WalletCard> list) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWalletCardsUpdatedListener.DESCRIPTOR);
                    parcelObtain.writeTypedList(list, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IWalletCardsUpdatedListener.DESCRIPTOR);
        }

        public static IWalletCardsUpdatedListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IWalletCardsUpdatedListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IWalletCardsUpdatedListener)) ? new Proxy(iBinder) : (IWalletCardsUpdatedListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IWalletCardsUpdatedListener.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(WalletCard.CREATOR);
            parcel.enforceNoDataAvail();
            registerNewWalletCards(arrayListCreateTypedArrayList);
            parcel2.writeNoException();
            return true;
        }
    }

    void registerNewWalletCards(List<WalletCard> list);
}
