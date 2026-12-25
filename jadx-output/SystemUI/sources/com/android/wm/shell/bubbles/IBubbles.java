package com.android.wm.shell.bubbles;

import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Point;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.UserHandle;
import com.android.wm.shell.bubbles.IBubblesListener;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.logging.EntryPoint;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IBubbles extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.bubbles.IBubbles";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Default implements IBubbles {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void collapseBubbles() {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void dragBubbleToDismiss(String str, long j) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void moveDraggedBubbleToFullscreen(String str, Point point) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void registerBubbleListener(IBubblesListener iBubblesListener) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void removeAllBubbles() {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void setBubbleBarLocation(BubbleBarLocation bubbleBarLocation, int i) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void setHasBubbleBar(boolean z) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void showAppBubble(Intent intent, UserHandle userHandle, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void showBubble(String str, int i) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void showExpandedView() {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void showShortcutBubble(ShortcutInfo shortcutInfo, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void showUserEducation(int i, int i2) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void startBubbleDrag(String str) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void stopBubbleDrag(BubbleBarLocation bubbleBarLocation, int i) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void unregisterBubbleListener(IBubblesListener iBubblesListener) {
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void updateBubbleBarTopToScreenBottom(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IBubbles {
        static final int TRANSACTION_collapseBubbles = 7;
        static final int TRANSACTION_dragBubbleToDismiss = 5;
        static final int TRANSACTION_moveDraggedBubbleToFullscreen = 16;
        static final int TRANSACTION_registerBubbleListener = 2;
        static final int TRANSACTION_removeAllBubbles = 6;
        static final int TRANSACTION_setBubbleBarLocation = 10;
        static final int TRANSACTION_setHasBubbleBar = 17;
        static final int TRANSACTION_showAppBubble = 14;
        static final int TRANSACTION_showBubble = 4;
        static final int TRANSACTION_showExpandedView = 15;
        static final int TRANSACTION_showShortcutBubble = 13;
        static final int TRANSACTION_showUserEducation = 9;
        static final int TRANSACTION_startBubbleDrag = 8;
        static final int TRANSACTION_stopBubbleDrag = 12;
        static final int TRANSACTION_unregisterBubbleListener = 3;
        static final int TRANSACTION_updateBubbleBarTopToScreenBottom = 11;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        final class Proxy implements IBubbles {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void collapseBubbles() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void dragBubbleToDismiss(String str, long j) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return IBubbles.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void moveDraggedBubbleToFullscreen(String str, Point point) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeTypedObject(point, 0);
                    this.mRemote.transact(16, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void registerBubbleListener(IBubblesListener iBubblesListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBubblesListener);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void removeAllBubbles() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void setBubbleBarLocation(BubbleBarLocation bubbleBarLocation, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bubbleBarLocation, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void setHasBubbleBar(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(17, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void showAppBubble(Intent intent, UserHandle userHandle, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeTypedObject(intent, 0);
                    parcelObtain.writeTypedObject(userHandle, 0);
                    parcelObtain.writeTypedObject(entryPoint, 0);
                    parcelObtain.writeTypedObject(bubbleBarLocation, 0);
                    this.mRemote.transact(14, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void showBubble(String str, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void showExpandedView() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    this.mRemote.transact(15, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void showShortcutBubble(ShortcutInfo shortcutInfo, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeTypedObject(shortcutInfo, 0);
                    parcelObtain.writeTypedObject(entryPoint, 0);
                    parcelObtain.writeTypedObject(bubbleBarLocation, 0);
                    this.mRemote.transact(13, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void showUserEducation(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void startBubbleDrag(String str) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void stopBubbleDrag(BubbleBarLocation bubbleBarLocation, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bubbleBarLocation, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void unregisterBubbleListener(IBubblesListener iBubblesListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iBubblesListener);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.bubbles.IBubbles
            public void updateBubbleBarTopToScreenBottom(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IBubbles.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBubbles.DESCRIPTOR);
        }

        public static IBubbles asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBubbles.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBubbles)) ? new Proxy(iBinder) : (IBubbles) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBubbles.DESCRIPTOR);
            }
            switch (i) {
                case 2:
                    IBubblesListener iBubblesListenerAsInterface = IBubblesListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    registerBubbleListener(iBubblesListenerAsInterface);
                    return true;
                case 3:
                    IBubblesListener iBubblesListenerAsInterface2 = IBubblesListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    unregisterBubbleListener(iBubblesListenerAsInterface2);
                    return true;
                case 4:
                    String string = parcel.readString();
                    int i3 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    showBubble(string, i3);
                    return true;
                case 5:
                    String string2 = parcel.readString();
                    long j = parcel.readLong();
                    parcel.enforceNoDataAvail();
                    dragBubbleToDismiss(string2, j);
                    return true;
                case 6:
                    removeAllBubbles();
                    return true;
                case 7:
                    collapseBubbles();
                    return true;
                case 8:
                    String string3 = parcel.readString();
                    parcel.enforceNoDataAvail();
                    startBubbleDrag(string3);
                    return true;
                case 9:
                    int i4 = parcel.readInt();
                    int i5 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    showUserEducation(i4, i5);
                    return true;
                case 10:
                    BubbleBarLocation bubbleBarLocation = (BubbleBarLocation) parcel.readTypedObject(BubbleBarLocation.CREATOR);
                    int i6 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setBubbleBarLocation(bubbleBarLocation, i6);
                    return true;
                case 11:
                    int i7 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    updateBubbleBarTopToScreenBottom(i7);
                    return true;
                case 12:
                    BubbleBarLocation bubbleBarLocation2 = (BubbleBarLocation) parcel.readTypedObject(BubbleBarLocation.CREATOR);
                    int i8 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    stopBubbleDrag(bubbleBarLocation2, i8);
                    return true;
                case 13:
                    ShortcutInfo shortcutInfo = (ShortcutInfo) parcel.readTypedObject(ShortcutInfo.CREATOR);
                    EntryPoint entryPoint = (EntryPoint) parcel.readTypedObject(EntryPoint.CREATOR);
                    BubbleBarLocation bubbleBarLocation3 = (BubbleBarLocation) parcel.readTypedObject(BubbleBarLocation.CREATOR);
                    parcel.enforceNoDataAvail();
                    showShortcutBubble(shortcutInfo, entryPoint, bubbleBarLocation3);
                    return true;
                case 14:
                    Intent intent = (Intent) parcel.readTypedObject(Intent.CREATOR);
                    UserHandle userHandle = (UserHandle) parcel.readTypedObject(UserHandle.CREATOR);
                    EntryPoint entryPoint2 = (EntryPoint) parcel.readTypedObject(EntryPoint.CREATOR);
                    BubbleBarLocation bubbleBarLocation4 = (BubbleBarLocation) parcel.readTypedObject(BubbleBarLocation.CREATOR);
                    parcel.enforceNoDataAvail();
                    showAppBubble(intent, userHandle, entryPoint2, bubbleBarLocation4);
                    return true;
                case 15:
                    showExpandedView();
                    return true;
                case 16:
                    String string4 = parcel.readString();
                    Point point = (Point) parcel.readTypedObject(Point.CREATOR);
                    parcel.enforceNoDataAvail();
                    moveDraggedBubbleToFullscreen(string4, point);
                    return true;
                case 17:
                    boolean z = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    setHasBubbleBar(z);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void collapseBubbles();

    void dragBubbleToDismiss(String str, long j);

    void moveDraggedBubbleToFullscreen(String str, Point point);

    void registerBubbleListener(IBubblesListener iBubblesListener);

    void removeAllBubbles();

    void setBubbleBarLocation(BubbleBarLocation bubbleBarLocation, int i);

    void setHasBubbleBar(boolean z);

    void showAppBubble(Intent intent, UserHandle userHandle, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation);

    void showBubble(String str, int i);

    void showExpandedView();

    void showShortcutBubble(ShortcutInfo shortcutInfo, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation);

    void showUserEducation(int i, int i2);

    void startBubbleDrag(String str);

    void stopBubbleDrag(BubbleBarLocation bubbleBarLocation, int i);

    void unregisterBubbleListener(IBubblesListener iBubblesListener);

    void updateBubbleBarTopToScreenBottom(int i);
}
