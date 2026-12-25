package com.oplusos.systemui.common.shader;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class MetaballLightRenderer$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MetaballLightRenderer f$0;

    public /* synthetic */ MetaballLightRenderer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        MetaballLightRenderer metaballLightRenderer = this.f$0;
        switch (i) {
            case 0:
                return MetaballLightRenderer.m10811$r8$lambda$6wH59fr__VH483BFsBLy0C1LLQ(metaballLightRenderer);
            default:
                metaballLightRenderer.startPlay();
                return Unit.INSTANCE;
        }
    }
}
