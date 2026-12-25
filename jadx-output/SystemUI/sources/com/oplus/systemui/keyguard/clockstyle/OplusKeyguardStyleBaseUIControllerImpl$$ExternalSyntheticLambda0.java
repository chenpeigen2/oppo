package com.oplus.systemui.keyguard.clockstyle;

import android.content.res.Resources;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.f$0;
        OplusKeyguardStyleBaseUIControllerImpl.Companion companion = OplusKeyguardStyleBaseUIControllerImpl.Companion;
        oplusKeyguardStyleBaseUIControllerImpl.updateCapsulePosition();
        return Unit.INSTANCE;
    }
}
