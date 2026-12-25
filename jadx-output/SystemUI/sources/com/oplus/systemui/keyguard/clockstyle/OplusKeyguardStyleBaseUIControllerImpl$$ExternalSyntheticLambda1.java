package com.oplus.systemui.keyguard.clockstyle;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda1 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusKeyguardStyleBaseUIControllerImpl.Companion companion = OplusKeyguardStyleBaseUIControllerImpl.Companion;
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController();
    }
}
