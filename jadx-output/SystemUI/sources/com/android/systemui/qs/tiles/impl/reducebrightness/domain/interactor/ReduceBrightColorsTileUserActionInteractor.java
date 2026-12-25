package com.android.systemui.qs.tiles.impl.reducebrightness.domain.interactor;

import android.R;
import android.content.Intent;
import android.content.res.Resources;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager;
import com.android.systemui.qs.ReduceBrightColorsController;
import com.android.systemui.qs.ReduceBrightColorsControllerImpl;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.reducebrightness.domain.model.ReduceBrightColorsTileModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ReduceBrightColorsTileUserActionInteractor implements QSTileUserActionInteractor {
    private final ExtraDimDialogManager extraDimDialogManager;
    public final boolean isInUpgradeMode;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;
    private final ReduceBrightColorsController reduceBrightColorsController;
    private final Resources resources;

    public ReduceBrightColorsTileUserActionInteractor(Resources resources, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, ReduceBrightColorsController reduceBrightColorsController, ExtraDimDialogManager extraDimDialogManager) {
        this.resources = resources;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        this.reduceBrightColorsController = reduceBrightColorsController;
        this.extraDimDialogManager = extraDimDialogManager;
        ((ReduceBrightColorsControllerImpl) reduceBrightColorsController).getClass();
        this.isInUpgradeMode = resources.getBoolean(R.bool.config_lowPowerStandbyEnabledByDefault);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        boolean z = action instanceof QSTileUserAction.Click;
        boolean z2 = this.isInUpgradeMode;
        if (z) {
            if (z2) {
                this.extraDimDialogManager.dismissKeyguardIfNeededAndShowDialog(((QSTileUserAction.Click) qSTileInput.getAction()).getExpandable());
            } else {
                this.reduceBrightColorsController.setReduceBrightColorsActivated(!((ReduceBrightColorsTileModel) qSTileInput.getData()).isEnabled);
            }
        } else if (action instanceof QSTileUserAction.LongClick) {
            if (z2) {
                this.extraDimDialogManager.dismissKeyguardIfNeededAndShowDialog(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable());
            } else {
                this.qsTileIntentUserActionHandler.handle(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable(), new Intent("android.settings.REDUCE_BRIGHT_COLORS_SETTINGS"), false);
            }
        } else if (!(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
