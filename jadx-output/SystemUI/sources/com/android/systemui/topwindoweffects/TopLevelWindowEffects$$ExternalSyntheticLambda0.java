package com.android.systemui.topwindoweffects;

import com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class TopLevelWindowEffects$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((SqueezeEffectHapticPlayer.Factory) obj).create();
            default:
                ((Function0) obj).invoke();
                return Unit.INSTANCE;
        }
    }
}
