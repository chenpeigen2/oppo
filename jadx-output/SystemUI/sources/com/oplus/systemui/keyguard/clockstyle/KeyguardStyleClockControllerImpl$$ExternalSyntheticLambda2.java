package com.oplus.systemui.keyguard.clockstyle;

import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda2 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return CoroutineScopeKt.CoroutineScope(KeyguardThreadUtil.Companion.getWorkCoroutineDispatcher());
    }
}
