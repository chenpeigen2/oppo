package com.oplus.ovoicemanager.service;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.ovoicemanager.service.ISkillListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IOVoiceSkillService extends IInterface {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IOVoiceSkillService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
        public boolean onResult(String str, int i, String str2) {
            return false;
        }

        @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
        public boolean registerActionExecutionListener(String str, String str2, ISkillListener iSkillListener) {
            return false;
        }

        @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
        public boolean registerListener(String str, ISkillListener iSkillListener) {
            return false;
        }

        @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
        public boolean registerPendingIntent(String str, PendingIntent pendingIntent) {
            return false;
        }

        @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
        public boolean unregisterActionExecutionListener(String str, String str2) {
            return false;
        }

        @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
        public boolean unregisterActionExecutionListenerByAppID(String str) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOVoiceSkillService {
        private static final String DESCRIPTOR = "com.oplus.ovoicemanager.service.IOVoiceSkillService";
        static final int TRANSACTION_onResult = 3;
        static final int TRANSACTION_registerActionExecutionListener = 4;
        static final int TRANSACTION_registerListener = 1;
        static final int TRANSACTION_registerPendingIntent = 2;
        static final int TRANSACTION_unregisterActionExecutionListener = 5;
        static final int TRANSACTION_unregisterActionExecutionListenerByAppID = 6;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IOVoiceSkillService {
            public static IOVoiceSkillService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
            public boolean onResult(String str, int i, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().onResult(str, i, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
            public boolean registerActionExecutionListener(String str, String str2, ISkillListener iSkillListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongBinder(iSkillListener != null ? iSkillListener.asBinder() : null);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean zRegisterActionExecutionListener = Stub.getDefaultImpl().registerActionExecutionListener(str, str2, iSkillListener);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zRegisterActionExecutionListener;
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

            @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
            public boolean registerListener(String str, ISkillListener iSkillListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iSkillListener != null ? iSkillListener.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean zRegisterListener = Stub.getDefaultImpl().registerListener(str, iSkillListener);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zRegisterListener;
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

            @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
            public boolean registerPendingIntent(String str, PendingIntent pendingIntent) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (pendingIntent != null) {
                        parcelObtain.writeInt(1);
                        pendingIntent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean zRegisterPendingIntent = Stub.getDefaultImpl().registerPendingIntent(str, pendingIntent);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zRegisterPendingIntent;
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

            @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
            public boolean unregisterActionExecutionListener(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().unregisterActionExecutionListener(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.ovoicemanager.service.IOVoiceSkillService
            public boolean unregisterActionExecutionListenerByAppID(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().unregisterActionExecutionListenerByAppID(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IOVoiceSkillService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOVoiceSkillService)) ? new Proxy(iBinder) : (IOVoiceSkillService) iInterfaceQueryLocalInterface;
        }

        public static IOVoiceSkillService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IOVoiceSkillService iOVoiceSkillService) {
            if (Proxy.sDefaultImpl != null || iOVoiceSkillService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iOVoiceSkillService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zRegisterListener = registerListener(parcel.readString(), ISkillListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRegisterListener ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zRegisterPendingIntent = registerPendingIntent(parcel.readString(), parcel.readInt() != 0 ? (PendingIntent) PendingIntent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zRegisterPendingIntent ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zOnResult = onResult(parcel.readString(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zOnResult ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zRegisterActionExecutionListener = registerActionExecutionListener(parcel.readString(), parcel.readString(), ISkillListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRegisterActionExecutionListener ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zUnregisterActionExecutionListener = unregisterActionExecutionListener(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zUnregisterActionExecutionListener ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zUnregisterActionExecutionListenerByAppID = unregisterActionExecutionListenerByAppID(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zUnregisterActionExecutionListenerByAppID ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    boolean onResult(String str, int i, String str2);

    boolean registerActionExecutionListener(String str, String str2, ISkillListener iSkillListener);

    boolean registerListener(String str, ISkillListener iSkillListener);

    boolean registerPendingIntent(String str, PendingIntent pendingIntent);

    boolean unregisterActionExecutionListener(String str, String str2);

    boolean unregisterActionExecutionListenerByAppID(String str);
}
