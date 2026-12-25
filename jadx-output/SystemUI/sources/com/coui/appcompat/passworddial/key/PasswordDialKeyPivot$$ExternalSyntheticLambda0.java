package com.coui.appcompat.passworddial.key;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class PasswordDialKeyPivot$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ View f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        if (PasswordDialKeyPivot.INSTANCE.applyCenterPivot(view)) {
            if (Math.abs(view.getScaleX() - f) > 5.0E-4f || Math.abs(view.getScaleY() - f2) > 5.0E-4f) {
                view.setScaleX(f);
                view.setScaleY(f2);
            }
        }
    }
}
