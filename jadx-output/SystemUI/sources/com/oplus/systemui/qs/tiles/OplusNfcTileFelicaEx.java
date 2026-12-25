package com.oplus.systemui.qs.tiles;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSTile;
import com.felicanetworks.felica.FelicaAdapter;
import com.felicanetworks.felicaextra.FelicaAdapterExtra;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNfcTileFelicaEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusNfcTileFelicaEx";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile OplusNfcTileFelicaEx sInstance;
    private final Context mContext;
    private FelicaAdapterExtra mFelicaAdapterExtra;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusNfcTileFelicaEx getInstance(Context context) {
            OplusNfcTileFelicaEx oplusNfcTileFelicaEx;
            OplusNfcTileFelicaEx oplusNfcTileFelicaEx2 = OplusNfcTileFelicaEx.sInstance;
            if (oplusNfcTileFelicaEx2 != null) {
                return oplusNfcTileFelicaEx2;
            }
            synchronized (OplusNfcTileFelicaEx.class) {
                oplusNfcTileFelicaEx = OplusNfcTileFelicaEx.sInstance;
                if (oplusNfcTileFelicaEx == null) {
                    oplusNfcTileFelicaEx = new OplusNfcTileFelicaEx(context);
                    OplusNfcTileFelicaEx.sInstance = oplusNfcTileFelicaEx;
                }
            }
            return oplusNfcTileFelicaEx;
        }
    }

    public OplusNfcTileFelicaEx(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public final FelicaAdapterExtra ensureFelicaAdapterExtra() {
        Object objM10817constructorimpl;
        Context context;
        FelicaAdapter felicaAdapter;
        FelicaAdapterExtra felicaAdapterExtra = this.mFelicaAdapterExtra;
        if (felicaAdapterExtra != null) {
            return felicaAdapterExtra;
        }
        try {
            context = this.mContext;
            boolean z = FelicaAdapter.sIsInitialized;
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalArgumentException("context not associated with any application (using a mock context?)");
        }
        try {
            felicaAdapter = FelicaAdapter.getFelicaAdapter(applicationContext);
        } catch (UnsupportedOperationException unused) {
            felicaAdapter = null;
        }
        objM10817constructorimpl = Result.m10817constructorimpl(FelicaAdapterExtra.get(felicaAdapter));
        boolean z2 = objM10817constructorimpl instanceof Result.Failure;
        if (!z2) {
            this.mFelicaAdapterExtra = (FelicaAdapterExtra) objM10817constructorimpl;
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusNfcTileFelicaEx-->ensureFelicaAdapterExtra Failed.");
        }
        return (FelicaAdapterExtra) (z2 ? null : objM10817constructorimpl);
    }

    public final void handleUpdateState(QSTile.BooleanState booleanState) {
        FelicaAdapterExtra felicaAdapterExtraEnsureFelicaAdapterExtra = ensureFelicaAdapterExtra();
        if (felicaAdapterExtraEnsureFelicaAdapterExtra == null) {
            return;
        }
        int adapterRwP2pState = felicaAdapterExtraEnsureFelicaAdapterExtra.getAdapterRwP2pState();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(adapterRwP2pState, "handleUpdateState felicaState=", "OplusNfcTileFelicaEx-->", "SystemUi--Statusbar");
        }
        boolean z = adapterRwP2pState == 13 || adapterRwP2pState == 12;
        int adapterState = felicaAdapterExtraEnsureFelicaAdapterExtra.getAdapterState();
        boolean z2 = adapterState == 1 || adapterState == 4;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", KeyguardVFXController$$ExternalSyntheticOutline0.m("handleUpdateState locked=", adapterState, " lockState=", "OplusNfcTileFelicaEx-->", z2));
        }
        booleanState.state = z2 ? 0 : z ? 2 : 1;
        booleanState.value = z;
    }
}
