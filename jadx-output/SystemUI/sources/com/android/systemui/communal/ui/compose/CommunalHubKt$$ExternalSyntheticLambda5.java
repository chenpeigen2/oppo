package com.android.systemui.communal.ui.compose;

import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                break;
            case 1:
                ((BaseCommunalViewModel) this.f$0).setSelectedKey(((CommunalContentModel.WidgetContent.Widget) this.f$1).getKey());
                break;
            default:
                BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) this.f$0;
                baseCommunalViewModel.setSelectedKey(((CommunalContentModel.WidgetContent.Widget) this.f$1).getKey());
                baseCommunalViewModel.onOpenWidgetEditor(false);
                break;
        }
        return Unit.INSTANCE;
    }
}
