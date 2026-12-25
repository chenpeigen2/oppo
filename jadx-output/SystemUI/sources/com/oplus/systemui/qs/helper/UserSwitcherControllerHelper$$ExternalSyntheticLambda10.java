package com.oplus.systemui.qs.helper;

import android.content.Context;
import android.content.DialogInterface;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.shade.ShadeController;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda10 implements DialogInterface.OnClickListener {
    public /* synthetic */ UserSwitcherControllerHelper f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Context f$3;
    public /* synthetic */ Function0 f$4;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
        int i2 = this.f$1;
        int i3 = this.f$2;
        Context context = this.f$3;
        Function0 function0 = this.f$4;
        userSwitcherControllerHelper.getClass();
        UserSwitcherControllerHelper$$ExternalSyntheticLambda25 userSwitcherControllerHelper$$ExternalSyntheticLambda25 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda25();
        userSwitcherControllerHelper$$ExternalSyntheticLambda25.f$0 = userSwitcherControllerHelper;
        userSwitcherControllerHelper$$ExternalSyntheticLambda25.f$1 = i2;
        userSwitcherControllerHelper$$ExternalSyntheticLambda25.f$2 = i3;
        VarHandle.storeStoreFence();
        userSwitcherControllerHelper.mEndClosingListener = userSwitcherControllerHelper$$ExternalSyntheticLambda25;
        if (((ShadeController) userSwitcherControllerHelper.mShadeController.get()).isShadeFullyOpen()) {
            userSwitcherControllerHelper.addPostCollapseAction();
            ((PanelInteractorImpl) userSwitcherControllerHelper.mPanelInteractor).collapsePanels();
        } else {
            Runnable runnable = userSwitcherControllerHelper.mEndClosingListener;
            if (runnable != null) {
                runnable.run();
                userSwitcherControllerHelper.mEndClosingListener = null;
            }
        }
        userSwitcherControllerHelper.mExitGuestDialog.dismiss();
        QsStatisticUtil.collectSwitchUserTimesEvent(context, QsStatisticUtil.EVENT_REMOVE_GUEST_USER);
        function0.invoke();
    }
}
