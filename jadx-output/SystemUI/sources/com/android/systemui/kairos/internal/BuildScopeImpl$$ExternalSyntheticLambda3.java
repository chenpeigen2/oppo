package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.EffectScope;
import com.android.systemui.kairos.HasNetwork;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ HasNetwork f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ BuildScopeImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return BuildScopeImpl.m5824$r8$lambda$gGvWaOy1QBBEnP9TrviO0Feui4((BuildScopeImpl) this.f$0, (BuildScopeImpl) this.f$1, (Output) this.f$2);
            default:
                ((Function2) this.f$0).invoke((EffectScope) this.f$1, this.f$2);
                return Unit.INSTANCE;
        }
    }
}
