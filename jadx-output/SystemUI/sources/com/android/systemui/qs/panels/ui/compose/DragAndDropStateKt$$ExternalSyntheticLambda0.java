package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DragAndDropStateKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zContains;
        DragAndDropEvent dragAndDropEvent = (DragAndDropEvent) obj;
        switch (this.$r8$classId) {
            case 0:
                zContains = DragAndDrop_androidKt.mimeTypes(dragAndDropEvent).contains("qstile/tilespec");
                break;
            default:
                zContains = DragAndDrop_androidKt.mimeTypes(dragAndDropEvent).contains("qstile/tilespec");
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
