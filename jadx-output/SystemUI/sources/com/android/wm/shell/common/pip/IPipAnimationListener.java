package com.android.wm.shell.common.pip;

import android.gui.BorderSettings;
import android.gui.BorderSettings$1$$ExternalSyntheticBUOutline0;
import android.gui.BoxShadowSettings;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IPipAnimationListener extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.common.pip.IPipAnimationListener";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Default implements IPipAnimationListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.common.pip.IPipAnimationListener
        public void onExpandPip() {
        }

        @Override // com.android.wm.shell.common.pip.IPipAnimationListener
        public void onPipAnimationStarted() {
        }

        @Override // com.android.wm.shell.common.pip.IPipAnimationListener
        public void onPipResourceDimensionsChanged(PipResources pipResources) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class Stub extends Binder implements IPipAnimationListener {
        static final int TRANSACTION_onExpandPip = 3;
        static final int TRANSACTION_onPipAnimationStarted = 1;
        static final int TRANSACTION_onPipResourceDimensionsChanged = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IPipAnimationListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IPipAnimationListener.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.common.pip.IPipAnimationListener
            public void onExpandPip() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPipAnimationListener.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.common.pip.IPipAnimationListener
            public void onPipAnimationStarted() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPipAnimationListener.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.common.pip.IPipAnimationListener
            public void onPipResourceDimensionsChanged(PipResources pipResources) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPipAnimationListener.DESCRIPTOR);
                    parcelObtain.writeTypedObject(pipResources, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPipAnimationListener.DESCRIPTOR);
        }

        public static IPipAnimationListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPipAnimationListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPipAnimationListener)) ? new Proxy(iBinder) : (IPipAnimationListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IPipAnimationListener.DESCRIPTOR);
            }
            if (i == 1) {
                onPipAnimationStarted();
            } else if (i == 2) {
                PipResources pipResources = (PipResources) parcel.readTypedObject(PipResources.CREATOR);
                parcel.enforceNoDataAvail();
                onPipResourceDimensionsChanged(pipResources);
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onExpandPip();
            }
            return true;
        }
    }

    void onExpandPip();

    void onPipAnimationStarted();

    void onPipResourceDimensionsChanged(PipResources pipResources);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public class PipResources implements Parcelable {
        public static final Parcelable.Creator<PipResources> CREATOR = new Parcelable.Creator<PipResources>() { // from class: com.android.wm.shell.common.pip.IPipAnimationListener.PipResources.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PipResources createFromParcel(Parcel parcel) {
                PipResources pipResources = new PipResources();
                pipResources.readFromParcel(parcel);
                return pipResources;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PipResources[] newArray(int i) {
                return new PipResources[i];
            }
        };
        public BorderSettings borderSettings;
        public BoxShadowSettings boxShadowSettings;
        public int cornerRadius = 0;
        public int shadowRadius = 0;

        private int describeContents(Object obj) {
            if (obj != null && (obj instanceof Parcelable)) {
                return ((Parcelable) obj).describeContents();
            }
            return 0;
        }

        public final void readFromParcel(Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            try {
                if (i < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i) {
                    this.boxShadowSettings = (BoxShadowSettings) parcel.readTypedObject(BoxShadowSettings.CREATOR);
                    if (parcel.dataPosition() - iDataPosition < i) {
                        this.cornerRadius = parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            this.shadowRadius = parcel.readInt();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                this.borderSettings = (BorderSettings) parcel.readTypedObject(BorderSettings.CREATOR);
                                if (iDataPosition > Integer.MAX_VALUE - i) {
                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                    return;
                                }
                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                return;
                            }
                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                        return;
                    }
                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                parcel.setDataPosition(iDataPosition + i);
            } catch (Throwable th) {
                if (iDataPosition > Integer.MAX_VALUE - i) {
                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                } else {
                    parcel.setDataPosition(iDataPosition + i);
                    throw th;
                }
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int iDataPosition = parcel.dataPosition();
            parcel.writeInt(0);
            parcel.writeTypedObject(this.boxShadowSettings, i);
            parcel.writeInt(this.cornerRadius);
            parcel.writeInt(this.shadowRadius);
            parcel.writeTypedObject(this.borderSettings, i);
            int iDataPosition2 = parcel.dataPosition();
            parcel.setDataPosition(iDataPosition);
            parcel.writeInt(iDataPosition2 - iDataPosition);
            parcel.setDataPosition(iDataPosition2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return describeContents(this.borderSettings) | describeContents(this.boxShadowSettings);
        }
    }
}
