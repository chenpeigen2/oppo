package com.oplus.systemui.plugins.qs.customize.data.repo;

import android.text.TextUtils;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.ContextInstance;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepDefaultGridInfoRepository {
    private final ContextInstance contextInstance;

    public SepDefaultGridInfoRepository(ContextInstance contextInstance) {
        this.contextInstance = contextInstance;
    }

    public final SepDefaultGridInfoRepository copy(ContextInstance contextInstance) {
        return new SepDefaultGridInfoRepository(contextInstance);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SepDefaultGridInfoRepository) && Intrinsics.areEqual(this.contextInstance, ((SepDefaultGridInfoRepository) obj).contextInstance);
    }

    public final List<String> getDefaultGridInfo() {
        List listSplit$default = StringsKt__StringsKt.split$default(this.contextInstance.getSysUiContext().getResources().getString(R.string.sep_qs_grid_info), new String[]{"*"}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!TextUtils.isEmpty((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.contextInstance.hashCode();
    }

    public String toString() {
        return "SepDefaultGridInfoRepository(contextInstance=" + this.contextInstance + ")";
    }
}
