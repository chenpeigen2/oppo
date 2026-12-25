package com.android.systemui.qs.tiles.impl.work.domain.interactor;

import android.content.Intent;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.work.domain.model.WorkModeTileModel;
import com.android.systemui.statusbar.phone.ManagedProfileController;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WorkModeTileUserActionInteractor implements QSTileUserActionInteractor {
    private final ManagedProfileController profileController;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;

    public WorkModeTileUserActionInteractor(ManagedProfileController managedProfileController, QSTileIntentUserInputHandler qSTileIntentUserInputHandler) {
        this.profileController = managedProfileController;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            if (qSTileInput.getData() instanceof WorkModeTileModel.HasActiveProfile) {
                this.profileController.setWorkModeEnabled(!((WorkModeTileModel.HasActiveProfile) qSTileInput.getData()).isEnabled);
            }
        } else if (action instanceof QSTileUserAction.LongClick) {
            if (qSTileInput.getData() instanceof WorkModeTileModel.HasActiveProfile) {
                this.qsTileIntentUserActionHandler.handle(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable(), new Intent("android.settings.MANAGED_PROFILE_SETTINGS"), false);
            }
        } else if (!(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
