package com.oplus.posteffect.drawable;

import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MetaBallBlurDrawable$addMetaBall$$inlined$sortBy$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
        }
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((MetaBallBlurDrawable.MetaBall) obj).getIndex()), Integer.valueOf(((MetaBallBlurDrawable.MetaBall) obj2).getIndex()));
    }
}
