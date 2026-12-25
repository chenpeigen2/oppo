package com.android.systemui.qs.tiles.impl.flashlight.domain.interactor;

import android.app.ActivityManager;
import com.android.systemui.flashlight.domain.interactor.FlashlightInteractor;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.statusbar.policy.FlashlightController;
import dagger.Lazy;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashlightTileUserActionInteractor implements QSTileUserActionInteractor {
    private final FlashlightController flashlightController;
    private final Lazy flashlightDialogDelegate;
    private final Lazy flashlightInteractor;

    public FlashlightTileUserActionInteractor(FlashlightController flashlightController, Lazy lazy, Lazy lazy2) {
        this.flashlightController = flashlightController;
        this.flashlightInteractor = lazy;
        this.flashlightDialogDelegate = lazy2;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            if (!ActivityManager.isUserAMonkey() && (qSTileInput.getData() instanceof FlashlightModel.Available.Level)) {
                ((FlashlightInteractor) this.flashlightInteractor.get()).setEnabled(true);
                Object objShowDialog = ((FlashlightDialogDelegate) this.flashlightDialogDelegate.get()).showDialog(qSTileInput.getAction().getExpandable(), continuation);
                if (objShowDialog == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objShowDialog;
                }
            }
        } else if (action instanceof QSTileUserAction.ToggleClick) {
            if (!ActivityManager.isUserAMonkey() && (qSTileInput.getData() instanceof FlashlightModel.Available)) {
                ((FlashlightInteractor) this.flashlightInteractor.get()).setEnabled(!((FlashlightModel.Available) qSTileInput.getData()).getEnabled());
            }
        } else if (!(action instanceof QSTileUserAction.LongClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
