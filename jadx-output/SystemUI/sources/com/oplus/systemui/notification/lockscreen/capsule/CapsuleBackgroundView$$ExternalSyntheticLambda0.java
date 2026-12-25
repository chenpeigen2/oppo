package com.oplus.systemui.notification.lockscreen.capsule;

import com.android.systemui.DependencyEx;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleBackgroundView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class CapsuleBackgroundView$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CapsuleBackgroundView.Companion companion = CapsuleBackgroundView.Companion;
        return (MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class);
    }
}
