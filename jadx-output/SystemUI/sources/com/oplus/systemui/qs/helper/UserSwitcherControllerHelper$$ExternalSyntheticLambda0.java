package com.oplus.systemui.qs.helper;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSwitcherControllerHelper f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ UserSwitcherControllerHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
                int i2 = this.f$1;
                Function0 function0 = (Function0) this.f$2;
                userSwitcherControllerHelper.mConfirmSwitchToNewUserDialog.dismiss();
                userSwitcherControllerHelper.addPostCollapseAction();
                ((PanelInteractorImpl) userSwitcherControllerHelper.mPanelInteractor).collapsePanels();
                UserSwitcherControllerHelper$$ExternalSyntheticLambda13 userSwitcherControllerHelper$$ExternalSyntheticLambda13 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda13(0);
                userSwitcherControllerHelper$$ExternalSyntheticLambda13.f$0 = userSwitcherControllerHelper;
                userSwitcherControllerHelper$$ExternalSyntheticLambda13.f$1 = i2;
                VarHandle.storeStoreFence();
                userSwitcherControllerHelper.mEndClosingListener = userSwitcherControllerHelper$$ExternalSyntheticLambda13;
                function0.invoke();
                break;
            case 1:
                UserSwitcherControllerHelper userSwitcherControllerHelper2 = this.f$0;
                int i3 = this.f$1;
                userSwitcherControllerHelper2.mNewSessionDialog.dismiss();
                Handler handler = userSwitcherControllerHelper2.mBgHandler;
                UserSwitcherControllerHelper$$ExternalSyntheticLambda13 userSwitcherControllerHelper$$ExternalSyntheticLambda132 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda13(1);
                userSwitcherControllerHelper$$ExternalSyntheticLambda132.f$0 = userSwitcherControllerHelper2;
                userSwitcherControllerHelper$$ExternalSyntheticLambda132.f$1 = i3;
                VarHandle.storeStoreFence();
                handler.post(userSwitcherControllerHelper$$ExternalSyntheticLambda132);
                break;
            default:
                UserSwitcherControllerHelper userSwitcherControllerHelper3 = this.f$0;
                int i4 = this.f$1;
                Context context = (Context) this.f$2;
                userSwitcherControllerHelper3.mSetUpUserDialog.dismiss();
                userSwitcherControllerHelper3.mUserInteractor.switchUser(i4);
                QsStatisticUtil.collectSwitchUserTypeEvent(context, "2", "-1");
                break;
        }
    }
}
