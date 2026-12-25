package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.content.Context;
import com.android.systemui.qs.panels.ui.viewmodel.IconProvider;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IconProvider f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        IconProvider iconProvider = this.f$0;
        Context context = (Context) obj;
        switch (i) {
        }
        return TileKt.getTileIcon(context, iconProvider);
    }
}
