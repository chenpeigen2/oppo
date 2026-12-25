package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DragAndDropTargetStateKt$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        Set<String> setMimeTypes = DragAndDrop_androidKt.mimeTypes((DragAndDropEvent) obj);
        if ((setMimeTypes instanceof Collection) && setMimeTypes.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = setMimeTypes.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual((String) it.next(), "text/vnd.android.intent")) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
