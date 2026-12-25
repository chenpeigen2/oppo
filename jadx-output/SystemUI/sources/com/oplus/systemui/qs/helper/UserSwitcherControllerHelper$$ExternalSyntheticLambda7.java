package com.oplus.systemui.qs.helper;

import android.app.ActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda7 implements DialogInterface.OnClickListener {
    public /* synthetic */ UserSwitcherControllerHelper f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ Function0 f$2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
        Context context = this.f$1;
        Function0 function0 = this.f$2;
        userSwitcherControllerHelper.mAddUserDialog.dismiss();
        userSwitcherControllerHelper.addPostCollapseAction();
        ((PanelInteractorImpl) userSwitcherControllerHelper.mPanelInteractor).collapsePanels();
        if (ActivityManager.isUserAMonkey()) {
            return;
        }
        Handler handler = userSwitcherControllerHelper.mBgHandler;
        UserSwitcherControllerHelper$$ExternalSyntheticLambda9 userSwitcherControllerHelper$$ExternalSyntheticLambda9 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda9(0);
        userSwitcherControllerHelper$$ExternalSyntheticLambda9.f$0 = userSwitcherControllerHelper;
        userSwitcherControllerHelper$$ExternalSyntheticLambda9.f$1 = context;
        VarHandle.storeStoreFence();
        handler.post(userSwitcherControllerHelper$$ExternalSyntheticLambda9);
        function0.invoke();
    }
}
