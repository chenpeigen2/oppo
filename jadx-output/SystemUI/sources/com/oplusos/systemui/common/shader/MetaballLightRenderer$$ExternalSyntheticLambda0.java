package com.oplusos.systemui.common.shader;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class MetaballLightRenderer$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MetaballLightRenderer f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MetaballLightRenderer metaballLightRenderer = this.f$0;
        Function0 function0 = this.f$1;
        metaballLightRenderer.isVisible = false;
        metaballLightRenderer.alphaMultiplier = 1.0f;
        function0.invoke();
        return Unit.INSTANCE;
    }
}
