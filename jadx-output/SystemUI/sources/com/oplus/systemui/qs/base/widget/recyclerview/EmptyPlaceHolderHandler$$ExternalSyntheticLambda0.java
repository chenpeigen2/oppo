package com.oplus.systemui.qs.base.widget.recyclerview;

import com.oplus.systemui.qs.base.widget.recyclerview.EmptyPlaceHolderHandler;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EmptyPlaceHolderHandler$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ EmptyPlaceHolderHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                EmptyPlaceHolderHandler.Companion companion = EmptyPlaceHolderHandler.Companion;
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, OliveLinkConnector.SEP_QS_SERVER_NAME, "empty_placeholder_alpha_transition", 0.0f, 0.2f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
            case 1:
                EmptyPlaceHolderHandler.Companion companion2 = EmptyPlaceHolderHandler.Companion;
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, OliveLinkConnector.SEP_QS_SERVER_NAME, "空白占位渐隐渐显动画", 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
            case 2:
                EmptyPlaceHolderHandler.Companion companion3 = EmptyPlaceHolderHandler.Companion;
                return new ArrayList();
            default:
                return new EmptyPlaceHolderHandler.ProgressMapper(0.0f, 1.0f, 0.0f);
        }
    }
}
