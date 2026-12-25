package com.oplus.systemui.qs.base.widget.recyclerview;

import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.SpanSize;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final /* synthetic */ class StaggeredPagerLayoutManager$emptyPlaceHolderHandler$2$1 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StaggeredPagerLayoutManager) this.receiver).getItemRect((Loc) obj, (SpanSize) obj2);
    }
}
