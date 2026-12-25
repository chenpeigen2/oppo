package com.android.keyguard;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardUnfoldTransition$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ StatusBarStateController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.f$0.getState() == 1);
    }
}
