package com.android.systemui.communal.ui.compose;

import androidx.compose.material3.SheetState;
import androidx.compose.runtime.State;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda18 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer numValueOf;
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default((CoroutineScope) this.f$0, null, null, new CommunalHubKt$WidgetConfigureButton$1$1$1$1((WidgetConfigurator) this.f$1, (CommunalContentModel.WidgetContent.Widget) this.f$2, null), 3);
                break;
            case 1:
                CoroutineScope coroutineScope = (CoroutineScope) this.f$0;
                SheetState sheetState = (SheetState) this.f$1;
                BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) this.f$2;
                Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new CommunalHubKt$CommunalHub$7$8$1$1$1(sheetState, null), 3);
                CommunalHubKt$$ExternalSyntheticLambda42 communalHubKt$$ExternalSyntheticLambda42 = new CommunalHubKt$$ExternalSyntheticLambda42();
                communalHubKt$$ExternalSyntheticLambda42.f$0 = sheetState;
                communalHubKt$$ExternalSyntheticLambda42.f$1 = baseCommunalViewModel;
                VarHandle.storeStoreFence();
                jobLaunch$default.invokeOnCompletion(communalHubKt$$ExternalSyntheticLambda42);
                break;
            default:
                State state = (State) this.f$0;
                ContentListState contentListState = (ContentListState) this.f$1;
                BaseCommunalViewModel baseCommunalViewModel2 = (BaseCommunalViewModel) this.f$2;
                String str = (String) state.getValue();
                if (str != null) {
                    Iterator it = contentListState.getList().iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                        } else if (!Intrinsics.areEqual(((CommunalContentModel) it.next()).getKey(), str)) {
                            i++;
                        }
                    }
                    numValueOf = Integer.valueOf(i);
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    contentListState.onRemove(numValueOf.intValue());
                    contentListState.onSaveList(null, null, null);
                    baseCommunalViewModel2.setSelectedKey(null);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
