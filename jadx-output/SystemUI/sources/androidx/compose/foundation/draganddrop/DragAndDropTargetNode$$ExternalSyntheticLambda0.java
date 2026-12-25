package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draganddrop.DragAndDropEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DragAndDropTargetNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DragAndDropTargetNode f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(((Boolean) this.f$0.shouldStartDragAndDrop.invoke((DragAndDropEvent) obj)).booleanValue());
    }
}
