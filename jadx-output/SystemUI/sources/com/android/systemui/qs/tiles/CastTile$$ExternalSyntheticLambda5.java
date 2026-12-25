package com.android.systemui.qs.tiles;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import com.android.internal.app.MediaRouteDialogPresenter;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.CastTile;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CastTile$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CastTile f$0;
    public /* synthetic */ Expandable f$1;

    public /* synthetic */ CastTile$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                CastTile castTile = this.f$0;
                Expandable expandable = this.f$1;
                CastTile.DialogHolder dialogHolder = new CastTile.DialogHolder();
                CastTile.DialogCreator dialogCreator = castTile.mDialogCreator;
                Context context = castTile.mShadeDialogContextInteractor.getContext();
                CastTile$$ExternalSyntheticLambda6 castTile$$ExternalSyntheticLambda6 = new CastTile$$ExternalSyntheticLambda6();
                castTile$$ExternalSyntheticLambda6.f$0 = castTile;
                castTile$$ExternalSyntheticLambda6.f$1 = dialogHolder;
                VarHandle.storeStoreFence();
                dialogCreator.getClass();
                Dialog dialogCreateDialog = MediaRouteDialogPresenter.createDialog(context, 4, castTile$$ExternalSyntheticLambda6, R.style.Theme_SystemUI_Dialog_Cast, false);
                dialogHolder.mDialog = dialogCreateDialog;
                SystemUIDialog.setShowForAllUsers(dialogCreateDialog, true);
                SystemUIDialog.registerDismissListener(dialogCreateDialog, null);
                SystemUIDialog.setWindowOnTop(dialogCreateDialog, ((KeyguardStateControllerImpl) castTile.mKeyguard).mShowing);
                SystemUIDialog.setDialogSize(dialogCreateDialog);
                dialogCreateDialog.getWindow().setElevation(0.0f);
                Handler handler = castTile.mUiHandler;
                CastTile$$ExternalSyntheticLambda2 castTile$$ExternalSyntheticLambda2 = new CastTile$$ExternalSyntheticLambda2(1);
                castTile$$ExternalSyntheticLambda2.f$0 = castTile;
                castTile$$ExternalSyntheticLambda2.f$1 = expandable;
                castTile$$ExternalSyntheticLambda2.f$2 = dialogCreateDialog;
                VarHandle.storeStoreFence();
                handler.post(castTile$$ExternalSyntheticLambda2);
                break;
            case 1:
                CastTile castTile2 = this.f$0;
                Expandable expandable2 = this.f$1;
                if (!((KeyguardStateControllerImpl) castTile2.mKeyguard).mShowing) {
                    Handler handler2 = castTile2.mUiHandler;
                    CastTile$$ExternalSyntheticLambda5 castTile$$ExternalSyntheticLambda5 = new CastTile$$ExternalSyntheticLambda5(i);
                    castTile$$ExternalSyntheticLambda5.f$0 = castTile2;
                    castTile$$ExternalSyntheticLambda5.f$1 = expandable2;
                    VarHandle.storeStoreFence();
                    handler2.post(castTile$$ExternalSyntheticLambda5);
                    break;
                } else {
                    ActivityStarter activityStarter = castTile2.mActivityStarter;
                    CastTile$$ExternalSyntheticLambda5 castTile$$ExternalSyntheticLambda52 = new CastTile$$ExternalSyntheticLambda5(2);
                    castTile$$ExternalSyntheticLambda52.f$0 = castTile2;
                    castTile$$ExternalSyntheticLambda52.f$1 = expandable2;
                    VarHandle.storeStoreFence();
                    activityStarter.postQSRunnableDismissingKeyguard(castTile$$ExternalSyntheticLambda52);
                    break;
                }
            default:
                CastTile castTile3 = this.f$0;
                Expandable expandable3 = this.f$1;
                Handler handler3 = castTile3.mUiHandler;
                CastTile$$ExternalSyntheticLambda5 castTile$$ExternalSyntheticLambda53 = new CastTile$$ExternalSyntheticLambda5(i);
                castTile$$ExternalSyntheticLambda53.f$0 = castTile3;
                castTile$$ExternalSyntheticLambda53.f$1 = expandable3;
                VarHandle.storeStoreFence();
                handler3.post(castTile$$ExternalSyntheticLambda53);
                break;
        }
    }
}
