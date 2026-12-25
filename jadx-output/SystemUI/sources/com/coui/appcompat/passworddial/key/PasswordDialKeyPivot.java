package com.coui.appcompat.passworddial.key;

import android.view.View;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialKeyPivot {
    public static final PasswordDialKeyPivot INSTANCE = new PasswordDialKeyPivot();

    public final boolean applyCenterPivot(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return false;
        }
        float f = width * 0.5f;
        float f2 = height * 0.5f;
        if (Math.abs(view.getPivotX() - f) <= 0.5f && Math.abs(view.getPivotY() - f2) <= 0.5f) {
            return true;
        }
        view.setPivotX(f);
        view.setPivotY(f2);
        return true;
    }

    public final void applyCenteredScale(View view, float f, float f2) {
        if (applyCenterPivot(view)) {
            if (Math.abs(view.getScaleX() - f) > 5.0E-4f || Math.abs(view.getScaleY() - f2) > 5.0E-4f) {
                view.setScaleX(f);
                view.setScaleY(f2);
                return;
            }
            return;
        }
        PasswordDialKeyPivot$$ExternalSyntheticLambda0 passwordDialKeyPivot$$ExternalSyntheticLambda0 = new PasswordDialKeyPivot$$ExternalSyntheticLambda0();
        passwordDialKeyPivot$$ExternalSyntheticLambda0.f$0 = view;
        passwordDialKeyPivot$$ExternalSyntheticLambda0.f$1 = f;
        passwordDialKeyPivot$$ExternalSyntheticLambda0.f$2 = f2;
        VarHandle.storeStoreFence();
        view.post(passwordDialKeyPivot$$ExternalSyntheticLambda0);
    }
}
