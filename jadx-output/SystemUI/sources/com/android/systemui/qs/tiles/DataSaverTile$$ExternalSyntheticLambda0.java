package com.android.systemui.qs.tiles;

import android.R;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DataSaverTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DataSaverTile f$0;
    public /* synthetic */ Expandable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DataSaverTile dataSaverTile = this.f$0;
        Expandable expandable = this.f$1;
        SystemUIDialog systemUIDialogCreate = dataSaverTile.mSystemUIDialogFactory.create(dataSaverTile.mShadeDialogContextInteractor.getContext());
        systemUIDialogCreate.setTitle(R.string.ext_media_move_success_message);
        systemUIDialogCreate.setMessage(R.string.ext_media_move_failure_title);
        DataSaverTile$$ExternalSyntheticLambda1 dataSaverTile$$ExternalSyntheticLambda1 = new DataSaverTile$$ExternalSyntheticLambda1();
        dataSaverTile$$ExternalSyntheticLambda1.f$0 = dataSaverTile;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setPositiveButton(R.string.ext_media_move_specific_title, dataSaverTile$$ExternalSyntheticLambda1);
        systemUIDialogCreate.setNeutralButton(R.string.cancel, null, true);
        systemUIDialogCreate.setShowForAllUsers(true);
        if (expandable == null) {
            systemUIDialogCreate.show();
            return;
        }
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "start_data_saver"));
        if (controllerDialogTransitionController == null) {
            systemUIDialogCreate.show();
        } else {
            TransitionAnimator.Companion.getClass();
            dataSaverTile.mDialogTransitionAnimator.show(systemUIDialogCreate, controllerDialogTransitionController);
        }
    }
}
