package com.oplus.systemui.plugins.qs.customize.data.dao;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SepEditTileDaoWrapper_Impl$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SepEditTileDaoWrapper_Impl f$0;
    public /* synthetic */ List f$1;

    public /* synthetic */ SepEditTileDaoWrapper_Impl$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return super/*com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper*/.deleteTilesBySpec(this.f$1, (Continuation) obj);
            default:
                return super/*com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper*/.insertBatchTilesByTransaction(this.f$1, (Continuation) obj);
        }
    }
}
