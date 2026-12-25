package com.android.systemui.biometrics;

import android.content.Context;
import android.os.Handler;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusAuthControllerEx {
    public Context createDialogContext(Context context) {
        return context;
    }

    public void handleFaceEnrollmentsChanged(int i, int i2, SparseBooleanArray sparseBooleanArray) {
    }

    public boolean handleOnBiometricError(AuthContainerView authContainerView, int i, String str, boolean z) {
        return false;
    }

    public void handleSystemKey(KeyEvent keyEvent, AuthContainerView authContainerView, Context context, Handler handler) {
    }

    public boolean handleVibrateError(String str) {
        return false;
    }

    public boolean handleVibrateSuccess(String str) {
        return false;
    }

    public boolean isPalmEnrolled(int i) {
        return false;
    }

    public void onFaceStateChanged(int i, SparseBooleanArray sparseBooleanArray) {
    }

    public void onStateChanged(int i, Handler handler) {
    }
}
