package com.android.personalcontext.ace.visualizer.templates.message;

import java.util.Set;
import java.util.function.UnaryOperator;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MessageAnimatedListItemVisibilityKt$MessageAnimatedListItemVisibility$listToDraw$2$1$1 implements UnaryOperator {
    public /* synthetic */ Set $diff;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        if (CollectionsKt___CollectionsKt.contains(this.$diff, obj)) {
            return null;
        }
        return obj;
    }
}
