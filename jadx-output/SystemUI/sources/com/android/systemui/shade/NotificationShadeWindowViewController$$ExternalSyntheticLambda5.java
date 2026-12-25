package com.android.systemui.shade;

import com.android.keyguard.KeyguardUnfoldTransition;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationShadeWindowViewController$$ExternalSyntheticLambda5 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((KeyguardUnfoldTransition) obj).setup();
    }
}
