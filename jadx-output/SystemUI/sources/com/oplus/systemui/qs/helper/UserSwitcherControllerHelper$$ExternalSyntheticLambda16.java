package com.oplus.systemui.qs.helper;

import android.content.DialogInterface;
import com.oplusos.systemui.qs.util.QsStatisticUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda16 implements DialogInterface.OnClickListener {
    public /* synthetic */ UserSwitcherControllerHelper f$0;
    public /* synthetic */ int f$1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
        userSwitcherControllerHelper.mUserInteractor.switchUser(this.f$1);
        QsStatisticUtil.collectSwitchUserTypeEvent(userSwitcherControllerHelper.mContext, "3", "1");
        userSwitcherControllerHelper.mNewSessionDialog.dismiss();
    }
}
