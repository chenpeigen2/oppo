package com.felicanetworks.felica;

import android.app.ActivityThread;
import android.content.Context;
import android.content.pm.IPackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.felicanetworks.felica.IFelicaAdapter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FelicaAdapter {
    public static final HashMap sFelicaAdapters = new HashMap();
    public static boolean sIsInitialized;
    public static IFelicaAdapter sService;
    public Context mContext;

    public static void attemptDeadServiceRecovery(Exception exc) {
        Log.e("FelicaAdapter", "NFC service dead - attempting to recover", exc);
        IFelicaAdapter serviceInterface = getServiceInterface();
        if (serviceInterface == null) {
            Log.e("FelicaAdapter", "could not retrieve NFC service during service recovery");
        } else {
            sService = serviceInterface;
        }
    }

    public static synchronized FelicaAdapter getFelicaAdapter(Context context) {
        FelicaAdapter felicaAdapter;
        try {
            if (!sIsInitialized) {
                IPackageManager packageManager = ActivityThread.getPackageManager();
                boolean zHasSystemFeature = false;
                if (packageManager == null) {
                    Log.e("FelicaAdapter", "Cannot get package manager, assuming no NFC feature");
                } else {
                    try {
                        zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.nfc", 0);
                    } catch (RemoteException e) {
                        Log.e("FelicaAdapter", "Package manager query failed, assuming no NFC feature", e);
                    }
                }
                if (!zHasSystemFeature) {
                    throw new UnsupportedOperationException();
                }
                IFelicaAdapter serviceInterface = getServiceInterface();
                sService = serviceInterface;
                if (serviceInterface == null) {
                    Log.e("FelicaAdapter", "could not retrieve FeliCa with NFC service");
                    throw new UnsupportedOperationException();
                }
                sIsInitialized = true;
            }
            HashMap map = sFelicaAdapters;
            felicaAdapter = (FelicaAdapter) map.get(context);
            if (felicaAdapter == null) {
                felicaAdapter = new FelicaAdapter();
                felicaAdapter.mContext = context;
                VarHandle.storeStoreFence();
                map.put(context, felicaAdapter);
            }
        } catch (Throwable th) {
            throw th;
        }
        return felicaAdapter;
    }

    private static IFelicaAdapter getServiceInterface() {
        IBinder service = ServiceManager.getService("felica");
        if (service == null) {
            return null;
        }
        return IFelicaAdapter.Stub.asInterface(service);
    }

    public Context getContext() {
        return this.mContext;
    }

    public IFelicaAdapterExtra getFelicaAdapterExtraInterface() {
        Context context = this.mContext;
        if (context == null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("You need a context on FelicaAdapter to use the  FeliCa extras APIs");
            return null;
        }
        try {
            return sService.getFelicaAdapterExtraInterface(context.getPackageName());
        } catch (RemoteException e) {
            attemptDeadServiceRecovery(e);
            return null;
        }
    }

    public IFelicaRf getFelicaRfService() {
        Context context = this.mContext;
        if (context == null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("You need a context on NfcAdapter to use the  FeliCa RF APIs");
            return null;
        }
        try {
            return sService.getFelicaRfInterface(context.getPackageName());
        } catch (RemoteException e) {
            attemptDeadServiceRecovery(e);
            return null;
        } catch (SecurityException unused) {
            return null;
        }
    }

    public IFelicaSe getFelicaSeService() {
        Context context = this.mContext;
        if (context == null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("You need a context on NfcAdapter to use the  FeliCa SE APIs");
            return null;
        }
        try {
            return sService.getFelicaSeInterface(context.getPackageName());
        } catch (RemoteException e) {
            attemptDeadServiceRecovery(e);
            return null;
        } catch (SecurityException unused) {
            return null;
        }
    }
}
