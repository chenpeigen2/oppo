package com.oplus.systemui.keyguard.clockstyle;

import com.google.gson.GsonBuilder;
import com.oplus.keyguard.config.KeyguardStyleConfig;
import com.oplus.keyguard.config.KeyguardStyleConfigTypeAdapter;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((GsonBuilder) obj).registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, null), KeyguardStyleConfig.class);
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(((OneShotState) obj).isAnimScene());
        }
    }
}
