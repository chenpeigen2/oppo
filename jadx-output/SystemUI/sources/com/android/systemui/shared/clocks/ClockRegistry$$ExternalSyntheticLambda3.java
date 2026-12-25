package com.android.systemui.shared.clocks;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClockRegistry$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((ClockRegistry) obj2).verifyLoadedProviders();
                return Unit.INSTANCE;
            case 1:
                return ClockSettings.copy$default((ClockSettings) obj, (String) obj2, null, null, 6, null);
            default:
                return ClockSettings.copy$default((ClockSettings) obj, null, (Integer) obj2, null, 5, null);
        }
    }
}
