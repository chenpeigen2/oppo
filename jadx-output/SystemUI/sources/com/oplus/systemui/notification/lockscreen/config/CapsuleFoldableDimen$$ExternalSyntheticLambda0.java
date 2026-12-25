package com.oplus.systemui.notification.lockscreen.config;

import android.content.Context;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.notification.lockscreen.config.CapsuleFoldableDimen;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class CapsuleFoldableDimen$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CapsuleFoldableDimen.Companion companion = CapsuleFoldableDimen.Companion;
        Object dependency = DependencyEx.sDependency.getDependency(Context.class);
        dependency.getClass();
        return (Context) dependency;
    }
}
