package com.android.systemui.qs.tiles;

import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.qs.tiles.CastTile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CastTile$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public /* synthetic */ CastTile f$0;
    public /* synthetic */ CastTile.DialogHolder f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CastTile castTile = this.f$0;
        CastTile.DialogHolder dialogHolder = this.f$1;
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = castTile.mDialogTransitionAnimator.createActivityTransitionController(view);
        if (controllerCreateActivityTransitionController == null) {
            dialogHolder.mDialog.dismiss();
        }
        castTile.mActivityStarter.postStartActivityDismissingKeyguard(castTile.getLongClickIntent(), 0, controllerCreateActivityTransitionController);
    }
}
