package com.android.systemui.communal.data.db;

import androidx.sqlite.SQLiteConnection;
import com.android.systemui.communal.nano.CommunalHubState;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalWidgetDao_Impl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ CommunalWidgetDao_Impl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return CommunalWidgetDao_Impl.$r8$lambda$HEN7P2SzoXJ75RoG99cgSjesDU0(this.f$0, (CommunalHubState) this.f$1);
            case 1:
                return CommunalWidgetDao_Impl.$r8$lambda$YvtKfsBAHeC4bD7pDFMRNi5M1IY(this.f$0, (CommunalWidgetItem[]) this.f$1, (SQLiteConnection) obj);
            case 2:
                return CommunalWidgetDao_Impl.$r8$lambda$UX86DzlT0iGjTWHjdALOcNzBtAE(this.f$0, (CommunalWidgetItem) this.f$1, (SQLiteConnection) obj);
            default:
                return CommunalWidgetDao_Impl.$r8$lambda$EIG6S8vCD9GfE_lUrZzu7ingRso(this.f$0, (Map) this.f$1);
        }
    }
}
