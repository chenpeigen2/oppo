package com.oplus.systemui.qs.base.widget.recyclerview;

import android.view.View;
import com.android.systemui.R;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StaggeredPagerLayoutManager$$ExternalSyntheticLambda5 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(((View) obj).getTag(R.id.empty_view_holder_loc) != null);
    }
}
