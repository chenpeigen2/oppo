package com.oplus.systemui.qs.base.widget.recyclerview;

import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class RecyclerViewHeightChangeAnimation$$ExternalSyntheticLambda4 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, OliveLinkConnector.SEP_QS_SERVER_NAME, "container_alpha_spring", 0.0f, 0.25f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
    }
}
