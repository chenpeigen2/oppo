package com.android.systemui.notetask;

import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.UserHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface INoteTaskBubblesService extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.notetask.INoteTaskBubblesService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements INoteTaskBubblesService {
        @Override // com.android.systemui.notetask.INoteTaskBubblesService
        public boolean areBubblesAvailable() {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.notetask.INoteTaskBubblesService
        public void showOrHideNoteBubble(Intent intent, UserHandle userHandle, Icon icon, NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements INoteTaskBubblesService {
        static final int TRANSACTION_areBubblesAvailable = 1;
        static final int TRANSACTION_showOrHideNoteBubble = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements INoteTaskBubblesService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.android.systemui.notetask.INoteTaskBubblesService
            public boolean areBubblesAvailable() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INoteTaskBubblesService.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readBoolean();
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
                return INoteTaskBubblesService.DESCRIPTOR;
            }

            @Override // com.android.systemui.notetask.INoteTaskBubblesService
            public void showOrHideNoteBubble(Intent intent, UserHandle userHandle, Icon icon, NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INoteTaskBubblesService.DESCRIPTOR);
                    parcelObtain.writeTypedObject(intent, 0);
                    parcelObtain.writeTypedObject(userHandle, 0);
                    parcelObtain.writeTypedObject(icon, 0);
                    parcelObtain.writeTypedObject(noteTaskBubbleExpandBehavior, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, INoteTaskBubblesService.DESCRIPTOR);
        }

        public static INoteTaskBubblesService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(INoteTaskBubblesService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof INoteTaskBubblesService)) ? new Proxy(iBinder) : (INoteTaskBubblesService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(INoteTaskBubblesService.DESCRIPTOR);
            }
            if (i == 1) {
                boolean zAreBubblesAvailable = areBubblesAvailable();
                parcel2.writeNoException();
                parcel2.writeBoolean(zAreBubblesAvailable);
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                Intent intent = (Intent) parcel.readTypedObject(Intent.CREATOR);
                UserHandle userHandle = (UserHandle) parcel.readTypedObject(UserHandle.CREATOR);
                Icon icon = (Icon) parcel.readTypedObject(Icon.CREATOR);
                NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior = (NoteTaskBubbleExpandBehavior) parcel.readTypedObject(NoteTaskBubbleExpandBehavior.CREATOR);
                parcel.enforceNoDataAvail();
                showOrHideNoteBubble(intent, userHandle, icon, noteTaskBubbleExpandBehavior);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    boolean areBubblesAvailable();

    void showOrHideNoteBubble(Intent intent, UserHandle userHandle, Icon icon, NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior);
}
