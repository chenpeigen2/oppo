package com.oplus.systemui.biometrics.finger.udfps;

import android.content.Context;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBlindUnlockController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusBlindUnlockController";
    private final Context context;
    public boolean fpVisible;
    private final Lazy keyguardUpdateMonitor;
    private final OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener observer;
    private final OnScreenFingerprintUiMech onScreenFingerprintUiMech;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusBlindUnlockController(Context context, OnScreenFingerprintUiMech onScreenFingerprintUiMech, Lazy lazy) {
        this.context = context;
        this.onScreenFingerprintUiMech = onScreenFingerprintUiMech;
        this.keyguardUpdateMonitor = lazy;
        OplusBlindUnlockController$observer$1 oplusBlindUnlockController$observer$1 = new OplusBlindUnlockController$observer$1();
        oplusBlindUnlockController$observer$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.observer = oplusBlindUnlockController$observer$1;
    }

    public final boolean getFpVisible() {
        return this.fpVisible;
    }

    public final OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener getObserver() {
        return this.observer;
    }

    public final void init() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.addVisibilityListener(this.observer);
        }
    }

    public final void setFpVisible(boolean z) {
        this.fpVisible = z;
    }
}
