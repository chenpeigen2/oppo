package com.android.systemui.shade;

import com.android.keyguard.KeyguardUnfoldTransition;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda30 implements Consumer {
    public /* synthetic */ boolean f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z = this.f$0;
        boolean z2 = NotificationPanelViewController.DEBUG_LOGCAT;
        ((KeyguardUnfoldTransition) obj).setStatusViewCentered(z);
    }
}
