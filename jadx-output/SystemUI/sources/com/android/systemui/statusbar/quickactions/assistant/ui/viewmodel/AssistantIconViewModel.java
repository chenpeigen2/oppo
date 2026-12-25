package com.android.systemui.statusbar.quickactions.assistant.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.quickactions.assistant.domain.interactor.AssistantIconInteractor;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipId;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AssistantIconViewModel extends HydratedActivatable implements StatusBarPopupChipViewModel {
    private final State chip$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AssistantIconViewModel create();
    }

    public AssistantIconViewModel(AssistantIconInteractor assistantIconInteractor) {
        super(3, null, false);
        StateFlow assistantIconSharedModel = assistantIconInteractor.getAssistantIconSharedModel();
        AssistantIconViewModel$special$$inlined$map$1 assistantIconViewModel$special$$inlined$map$1 = new AssistantIconViewModel$special$$inlined$map$1();
        assistantIconViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = assistantIconSharedModel;
        assistantIconViewModel$special$$inlined$map$1.$assistantIconInteractor$inlined = assistantIconInteractor;
        VarHandle.storeStoreFence();
        this.chip$delegate = hydratedStateOf(assistantIconViewModel$special$$inlined$map$1, "AssistantIcon", new QuickActionChipModel.Hidden(QuickActionChipId.AssistantIcon.INSTANCE, true));
    }

    @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel
    public QuickActionChipModel getChip() {
        return (QuickActionChipModel) this.chip$delegate.getValue();
    }
}
