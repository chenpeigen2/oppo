package com.android.wm.shell.bubbles;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IBubblesListener extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.bubbles.IBubblesListener";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IBubblesListener {
        @Override // com.android.wm.shell.bubbles.IBubblesListener
        public void animateBubbleBarLocation(BubbleBarLocation bubbleBarLocation) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.bubbles.IBubblesListener
        public void onBubbleStateChange(Bundle bundle) {
        }

        @Override // com.android.wm.shell.bubbles.IBubblesListener
        public void showBubbleBarDropTargetAt(BubbleBarLocation bubbleBarLocation) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IBubblesListener {
        static final int TRANSACTION_animateBubbleBarLocation = 2;
        static final int TRANSACTION_onBubbleStateChange = 1;
        static final int TRANSACTION_showBubbleBarDropTargetAt = 3;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IBubblesListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.android.wm.shell.bubbles.IBubblesListener
            public void animateBubbleBarLocation(BubbleBarLocation bubbleBarLocation) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubblesListener.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bubbleBarLocation, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IBubblesListener.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.bubbles.IBubblesListener
            public void onBubbleStateChange(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubblesListener.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubblesListener
            public void showBubbleBarDropTargetAt(BubbleBarLocation bubbleBarLocation) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubblesListener.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bubbleBarLocation, 0);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBubblesListener.DESCRIPTOR);
        }

        public static IBubblesListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBubblesListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBubblesListener)) ? new Proxy(iBinder) : (IBubblesListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBubblesListener.DESCRIPTOR);
            }
            if (i == 1) {
                Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                parcel.enforceNoDataAvail();
                onBubbleStateChange(bundle);
            } else if (i == 2) {
                BubbleBarLocation bubbleBarLocation = (BubbleBarLocation) parcel.readTypedObject(BubbleBarLocation.CREATOR);
                parcel.enforceNoDataAvail();
                animateBubbleBarLocation(bubbleBarLocation);
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                BubbleBarLocation bubbleBarLocation2 = (BubbleBarLocation) parcel.readTypedObject(BubbleBarLocation.CREATOR);
                parcel.enforceNoDataAvail();
                showBubbleBarDropTargetAt(bubbleBarLocation2);
            }
            return true;
        }
    }

    void animateBubbleBarLocation(BubbleBarLocation bubbleBarLocation);

    void onBubbleStateChange(Bundle bundle);

    void showBubbleBarDropTargetAt(BubbleBarLocation bubbleBarLocation);
}
