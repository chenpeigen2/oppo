package com.android.systemui.statusbar.phone;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        switch (i) {
            case 0:
                keyguardStatusBarViewController.setAlpha(((Float) obj).floatValue());
                break;
            case 1:
                int i2 = KeyguardStatusBarViewController.$r8$clinit;
                keyguardStatusBarViewController.setAlpha(((Float) obj).floatValue());
                break;
            default:
                int i3 = KeyguardStatusBarViewController.$r8$clinit;
                keyguardStatusBarViewController.updateViewState$1();
                break;
        }
    }
}
