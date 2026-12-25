package com.android.systemui.notifications.intelligence.rules.ui.composable;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenKt$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ SelectionHandler f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SelectionHandler selectionHandler = this.f$0;
        Object obj = this.f$1;
        boolean z = this.f$2;
        EditScreenKt$EditScreen$selectionHandler$1 editScreenKt$EditScreen$selectionHandler$1 = (EditScreenKt$EditScreen$selectionHandler$1) selectionHandler;
        List list = editScreenKt$EditScreen$selectionHandler$1.$currentSelection;
        if (z) {
            list.remove(obj);
        } else if (!list.contains(obj)) {
            editScreenKt$EditScreen$selectionHandler$1.$currentSelection.add(obj);
        }
        return Unit.INSTANCE;
    }
}
