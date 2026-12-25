package com.android.keyguard;

import com.android.systemui.DependencyEx;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusLockIconView$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ OplusLockIconView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusLockIconView oplusLockIconView = this.f$0;
        int i = OplusLockIconView.$r8$clinit;
        OplusLockIconViewEx oplusLockIconViewExCreatOplusLockIconView = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).creatOplusLockIconView();
        oplusLockIconViewExCreatOplusLockIconView.bind(oplusLockIconView);
        return oplusLockIconViewExCreatOplusLockIconView;
    }
}
