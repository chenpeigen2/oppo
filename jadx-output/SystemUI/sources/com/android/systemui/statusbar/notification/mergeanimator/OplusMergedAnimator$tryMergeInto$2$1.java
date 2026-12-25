package com.android.systemui.statusbar.notification.mergeanimator;

import androidx.collection.ArraySet;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OplusMergedAnimator$tryMergeInto$2$1 implements BiConsumer {
    public /* synthetic */ Ref$IntRef $count;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Ref$IntRef ref$IntRef = this.$count;
        ref$IntRef.element = ((ArraySet) obj2).getSize() + ref$IntRef.element;
    }
}
