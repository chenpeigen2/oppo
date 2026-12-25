package com.oplus.tingle.ipc;

import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.RemoteException;
import android.system.Os;
import com.oplus.tingle.Constants;
import com.oplus.tingle.ipc.IMaster;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class Master extends IMaster.Stub {
    private static final String TAG = "Master";
    private static final Object mLock = new Object();
    private static volatile Master sInstance;

    private Master() {
    }

    public static Master getInstance() {
        if (sInstance == null) {
            synchronized (mLock) {
                try {
                    if (sInstance == null) {
                        sInstance = new Master();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void transactRemote(android.os.Parcel r19, android.os.Parcel r20, int r21) throws android.content.pm.PackageManager.NameNotFoundException, android.os.RemoteException {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tingle.ipc.Master.transactRemote(android.os.Parcel, android.os.Parcel, int):void");
    }

    @Override // com.oplus.tingle.ipc.IMaster
    public int getUid() {
        return Os.getuid();
    }

    @Override // com.oplus.tingle.ipc.IMaster.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws PackageManager.NameNotFoundException, RemoteException {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        parcel.enforceInterface(Constants.getBinderDescriptor());
        transactRemote(parcel, parcel2, i2);
        return true;
    }
}
