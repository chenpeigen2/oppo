package com.oplus.systemui.plugins.qs.customize.data.dao;

import androidx.sqlite.SQLiteConnection;
import com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SepEditTileDaoWrapper_Impl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SepEditTileDaoWrapper_Impl f$0;
    public /* synthetic */ SepTileEntity f$1;

    public /* synthetic */ SepEditTileDaoWrapper_Impl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SepEditTileDaoWrapper_Impl sepEditTileDaoWrapper_Impl = this.f$0;
                SepTileEntity sepTileEntity = this.f$1;
                sepEditTileDaoWrapper_Impl.__updateAdapterOfSepTileEntity.handle((SQLiteConnection) obj, sepTileEntity);
                break;
            default:
                SepEditTileDaoWrapper_Impl sepEditTileDaoWrapper_Impl2 = this.f$0;
                SepTileEntity sepTileEntity2 = this.f$1;
                sepEditTileDaoWrapper_Impl2.__insertAdapterOfSepTileEntity.insert((SQLiteConnection) obj, sepTileEntity2);
                break;
        }
        return Unit.INSTANCE;
    }
}
