package com.felicanetworks.felicaextra;

import android.os.RemoteException;
import android.util.Log;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.felicanetworks.felica.FelicaAdapter;
import com.felicanetworks.felica.IFelicaAdapterExtra;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FelicaAdapterExtra {
    public static final HashMap sFelicaExtras = new HashMap();
    public static IFelicaAdapterExtra sService;
    public FelicaAdapter mAdapter;

    public static FelicaAdapterExtra get(FelicaAdapter felicaAdapter) {
        FelicaAdapterExtra felicaAdapterExtra;
        IFelicaAdapterExtra felicaAdapterExtraInterface;
        if (felicaAdapter.getContext() == null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("You must pass a context to your FelicaAdapter to use the FeliCa extra APIs");
            return null;
        }
        synchronized (FelicaAdapterExtra.class) {
            try {
                if (sService == null && (felicaAdapterExtraInterface = felicaAdapter.getFelicaAdapterExtraInterface()) != null) {
                    sService = felicaAdapterExtraInterface;
                }
                HashMap map = sFelicaExtras;
                felicaAdapterExtra = (FelicaAdapterExtra) map.get(felicaAdapter);
                if (felicaAdapterExtra == null) {
                    felicaAdapterExtra = new FelicaAdapterExtra();
                    felicaAdapterExtra.mAdapter = felicaAdapter;
                    felicaAdapter.getContext();
                    felicaAdapter.getContext().getPackageName();
                    VarHandle.storeStoreFence();
                    map.put(felicaAdapter, felicaAdapterExtra);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return felicaAdapterExtra;
    }

    public final void attemptDeadServiceRecovery(Exception exc) {
        Log.e("FelicaAdapterExtra", "FeliCa Adapter Extra dead - attempting to recover");
        HashMap map = sFelicaExtras;
        FelicaAdapter felicaAdapter = this.mAdapter;
        map.remove(felicaAdapter);
        felicaAdapter.getClass();
        FelicaAdapter.attemptDeadServiceRecovery(exc);
        IFelicaAdapterExtra felicaAdapterExtraInterface = felicaAdapter.getFelicaAdapterExtraInterface();
        if (felicaAdapterExtraInterface != null) {
            sService = felicaAdapterExtraInterface;
        }
    }

    public int getAdapterRwP2pState() {
        try {
            return sService.getRwP2pState();
        } catch (RemoteException e) {
            this.attemptDeadServiceRecovery(e);
            return 11;
        }
    }

    public int getAdapterState() {
        try {
            return sService.getState();
        } catch (RemoteException e) {
            this.attemptDeadServiceRecovery(e);
            return 1;
        }
    }

    public boolean setRwP2pMode(boolean z) {
        try {
            return sService.setRwP2pMode(z);
        } catch (RemoteException e) {
            this.attemptDeadServiceRecovery(e);
            return false;
        }
    }
}
