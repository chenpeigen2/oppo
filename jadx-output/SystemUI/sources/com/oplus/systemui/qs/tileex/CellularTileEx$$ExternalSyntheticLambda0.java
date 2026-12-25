package com.oplus.systemui.qs.tileex;

import android.os.customize.OplusCustomizeRestrictionManager;
import android.os.customize.OplusCustomizeSecurityManager;
import com.oplus.systemui.qs.tileex.CellularTileEx;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class CellularTileEx$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CellularTileEx f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        CellularTileEx cellularTileEx = this.f$0;
        switch (i) {
            case 0:
                CellularTileEx.Companion companion = CellularTileEx.Companion;
                return OplusCustomizeRestrictionManager.getInstance(cellularTileEx.getContext());
            default:
                CellularTileEx.Companion companion2 = CellularTileEx.Companion;
                return OplusCustomizeSecurityManager.getInstance(cellularTileEx.getContext());
        }
    }
}
