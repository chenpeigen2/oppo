package com.oplus.epona.internal;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.utils.Logger;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BinderCache {
    public static volatile BinderCache sInstance;
    public Map mCache;

    public static BinderCache getInstance() {
        if (sInstance == null) {
            synchronized (BinderCache.class) {
                try {
                    if (sInstance == null) {
                        BinderCache binderCache = new BinderCache();
                        binderCache.mCache = new HashMap();
                        VarHandle.storeStoreFence();
                        sInstance = binderCache;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final void put(String str, IBinder iBinder) throws RemoteException {
        this.mCache.put(str, iBinder);
        try {
            BinderCache$$ExternalSyntheticLambda0 binderCache$$ExternalSyntheticLambda0 = new BinderCache$$ExternalSyntheticLambda0();
            binderCache$$ExternalSyntheticLambda0.f$0 = this;
            binderCache$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            iBinder.linkToDeath(binderCache$$ExternalSyntheticLambda0, 0);
        } catch (RemoteException e) {
            String string = e.toString();
            if (Logger.sDEBUG) {
                if (string == null) {
                    string = "";
                }
                Log.w("Epona->BinderCache", string);
            }
        }
    }
}
