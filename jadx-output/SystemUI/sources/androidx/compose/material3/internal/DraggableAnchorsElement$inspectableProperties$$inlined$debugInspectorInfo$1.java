package androidx.compose.material3.internal;

import androidx.compose.ui.platform.InspectorInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DraggableAnchorsElement$inspectableProperties$$inlined$debugInspectorInfo$1 extends Lambda implements Function1 {
    final /* synthetic */ DraggableAnchorsElement this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InspectorInfo inspectorInfo = (InspectorInfo) obj;
        inspectorInfo.getProperties().set("state", this.this$0.state);
        inspectorInfo.getProperties().set("anchors", this.this$0.anchors);
        inspectorInfo.getProperties().set("orientation", this.this$0.orientation);
        return Unit.INSTANCE;
    }
}
