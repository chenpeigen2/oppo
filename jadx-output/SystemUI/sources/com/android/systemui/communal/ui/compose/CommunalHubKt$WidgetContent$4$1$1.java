package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.geometry.Offset;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$WidgetContent$4$1$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $viewModel;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                long j = ((Offset) obj).packedValue;
                ((BaseCommunalViewModel) this.$viewModel).onOpenEnableWorkProfileDialog();
                return Unit.INSTANCE;
            default:
                return ((CommunalContentModel) ((List) this.$viewModel).get(((Number) obj).intValue())).getKey();
        }
    }
}
