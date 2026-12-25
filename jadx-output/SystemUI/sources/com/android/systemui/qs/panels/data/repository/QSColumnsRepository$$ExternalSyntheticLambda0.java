package com.android.systemui.qs.panels.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSColumnsRepository$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSColumnsRepository f$0;

    public /* synthetic */ QSColumnsRepository$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Resources.NotFoundException {
        int integer;
        int i = this.$r8$classId;
        QSColumnsRepository qSColumnsRepository = this.f$0;
        switch (i) {
            case 0:
                integer = qSColumnsRepository.resources.getInteger(R.integer.quick_settings_split_shade_num_columns);
                break;
            case 1:
                integer = qSColumnsRepository.resources.getInteger(R.integer.quick_settings_dual_shade_num_columns);
                break;
            default:
                integer = qSColumnsRepository.resources.getInteger(R.integer.quick_settings_infinite_grid_num_columns);
                break;
        }
        return Integer.valueOf(integer);
    }
}
