package com.android.systemui.communal.domain.suppression;

import com.android.systemui.communal.data.model.SuppressionReason;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FlowExtKt {
    public static final Flow mapToReasonIfNotAllowed(Flow flow, SuppressionReason suppressionReason) {
        FlowExtKt$mapToReasonIfNotAllowed$$inlined$map$1 flowExtKt$mapToReasonIfNotAllowed$$inlined$map$1 = new FlowExtKt$mapToReasonIfNotAllowed$$inlined$map$1();
        flowExtKt$mapToReasonIfNotAllowed$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        flowExtKt$mapToReasonIfNotAllowed$$inlined$map$1.$reason$inlined = suppressionReason;
        VarHandle.storeStoreFence();
        return flowExtKt$mapToReasonIfNotAllowed$$inlined$map$1;
    }
}
