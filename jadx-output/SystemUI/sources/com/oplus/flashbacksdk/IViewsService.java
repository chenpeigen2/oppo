package com.oplus.flashbacksdk;

import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.flashbacksdk.IViewsSession;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IViewsService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.flashbacksdk.IViewsService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class Default implements IViewsService {
        @Override // com.oplus.flashbacksdk.IViewsService
        public boolean addViews(IViewsSession iViewsSession, Bundle bundle) {
            return false;
        }

        @Override // com.oplus.flashbacksdk.IViewsService
        public void applyViewAction(IViewsSession iViewsSession, Bundle bundle) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.flashbacksdk.IViewsService
        public void destroy(IViewsSession iViewsSession) {
        }

        @Override // com.oplus.flashbacksdk.IViewsService
        public int getViewsState(IViewsSession iViewsSession) {
            return 0;
        }

        @Override // com.oplus.flashbacksdk.IViewsService
        public void hideViews(IViewsSession iViewsSession) {
        }

        @Override // com.oplus.flashbacksdk.IViewsService
        public boolean requestFocus(IViewsSession iViewsSession) {
            return false;
        }

        @Override // com.oplus.flashbacksdk.IViewsService
        public void setData(IViewsSession iViewsSession, Bundle bundle) {
        }

        @Override // com.oplus.flashbacksdk.IViewsService
        public void setReturnActivity(IViewsSession iViewsSession, Intent intent) {
        }

        @Override // com.oplus.flashbacksdk.IViewsService
        public void showViews(IViewsSession iViewsSession) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IViewsService {
        static final int TRANSACTION_addViews = 1;
        static final int TRANSACTION_applyViewAction = 6;
        static final int TRANSACTION_destroy = 4;
        static final int TRANSACTION_getViewsState = 7;
        static final int TRANSACTION_hideViews = 3;
        static final int TRANSACTION_requestFocus = 8;
        static final int TRANSACTION_setData = 9;
        static final int TRANSACTION_setReturnActivity = 5;
        static final int TRANSACTION_showViews = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        class Proxy implements IViewsService {
            public static IViewsService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public boolean addViews(IViewsSession iViewsSession, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iViewsSession != null ? iViewsSession.asBinder() : null);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean zAddViews = Stub.getDefaultImpl().addViews(iViewsSession, bundle);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zAddViews;
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void applyViewAction(IViewsSession iViewsSession, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iViewsSession != null ? iViewsSession.asBinder() : null);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(6, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().applyViewAction(iViewsSession, bundle);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void destroy(IViewsSession iViewsSession) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iViewsSession != null ? iViewsSession.asBinder() : null);
                    if (this.mRemote.transact(4, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().destroy(iViewsSession);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            public String getInterfaceDescriptor() {
                return IViewsService.DESCRIPTOR;
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public int getViewsState(IViewsSession iViewsSession) {
                int viewsState;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iViewsSession != null ? iViewsSession.asBinder() : null);
                    if (this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        viewsState = parcelObtain2.readInt();
                    } else {
                        viewsState = Stub.getDefaultImpl().getViewsState(iViewsSession);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return viewsState;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void hideViews(IViewsSession iViewsSession) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iViewsSession != null ? iViewsSession.asBinder() : null);
                    if (this.mRemote.transact(3, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().hideViews(iViewsSession);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public boolean requestFocus(IViewsSession iViewsSession) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iViewsSession != null ? iViewsSession.asBinder() : null);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean zRequestFocus = Stub.getDefaultImpl().requestFocus(iViewsSession);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zRequestFocus;
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void setData(IViewsSession iViewsSession, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iViewsSession != null ? iViewsSession.asBinder() : null);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(9, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().setData(iViewsSession, bundle);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void setReturnActivity(IViewsSession iViewsSession, Intent intent) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iViewsSession != null ? iViewsSession.asBinder() : null);
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(5, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().setReturnActivity(iViewsSession, intent);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void showViews(IViewsSession iViewsSession) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IViewsService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iViewsSession != null ? iViewsSession.asBinder() : null);
                    if (this.mRemote.transact(2, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().showViews(iViewsSession);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, IViewsService.DESCRIPTOR);
        }

        public static IViewsService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IViewsService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IViewsService)) ? new Proxy(iBinder) : (IViewsService) iInterfaceQueryLocalInterface;
        }

        public static IViewsService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IViewsService iViewsService) {
            if (Proxy.sDefaultImpl != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("setDefaultImpl() called twice");
                return false;
            }
            if (iViewsService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iViewsService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(IViewsService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(IViewsService.DESCRIPTOR);
                    boolean zAddViews = addViews(IViewsSession.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zAddViews ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface(IViewsService.DESCRIPTOR);
                    showViews(IViewsSession.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 3:
                    parcel.enforceInterface(IViewsService.DESCRIPTOR);
                    hideViews(IViewsSession.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 4:
                    parcel.enforceInterface(IViewsService.DESCRIPTOR);
                    destroy(IViewsSession.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 5:
                    parcel.enforceInterface(IViewsService.DESCRIPTOR);
                    setReturnActivity(IViewsSession.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 6:
                    parcel.enforceInterface(IViewsService.DESCRIPTOR);
                    applyViewAction(IViewsSession.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 7:
                    parcel.enforceInterface(IViewsService.DESCRIPTOR);
                    int viewsState = getViewsState(IViewsSession.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(viewsState);
                    return true;
                case 8:
                    parcel.enforceInterface(IViewsService.DESCRIPTOR);
                    boolean zRequestFocus = requestFocus(IViewsSession.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRequestFocus ? 1 : 0);
                    return true;
                case 9:
                    parcel.enforceInterface(IViewsService.DESCRIPTOR);
                    setData(IViewsSession.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    boolean addViews(IViewsSession iViewsSession, Bundle bundle);

    void applyViewAction(IViewsSession iViewsSession, Bundle bundle);

    void destroy(IViewsSession iViewsSession);

    int getViewsState(IViewsSession iViewsSession);

    void hideViews(IViewsSession iViewsSession);

    boolean requestFocus(IViewsSession iViewsSession);

    void setData(IViewsSession iViewsSession, Bundle bundle);

    void setReturnActivity(IViewsSession iViewsSession, Intent intent);

    void showViews(IViewsSession iViewsSession);
}
