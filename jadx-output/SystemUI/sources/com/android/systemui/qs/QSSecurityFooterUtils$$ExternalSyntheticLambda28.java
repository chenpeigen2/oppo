package com.android.systemui.qs;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.android.systemui.animation.Expandable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSSecurityFooterUtils$$ExternalSyntheticLambda28 implements Runnable {
    public /* synthetic */ QSSecurityFooterUtils f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ Expandable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        QSSecurityFooterUtils qSSecurityFooterUtils = this.f$0;
        Context context = this.f$1;
        Expandable expandable = this.f$2;
        String settingsButton = qSSecurityFooterUtils.getSettingsButton();
        View viewCreateDialogView = qSSecurityFooterUtils.createDialogView(context);
        Handler handler = qSSecurityFooterUtils.mMainHandler;
        QSSecurityFooterUtils$$ExternalSyntheticLambda30 qSSecurityFooterUtils$$ExternalSyntheticLambda30 = new QSSecurityFooterUtils$$ExternalSyntheticLambda30();
        qSSecurityFooterUtils$$ExternalSyntheticLambda30.f$0 = qSSecurityFooterUtils;
        qSSecurityFooterUtils$$ExternalSyntheticLambda30.f$1 = settingsButton;
        qSSecurityFooterUtils$$ExternalSyntheticLambda30.f$2 = viewCreateDialogView;
        qSSecurityFooterUtils$$ExternalSyntheticLambda30.f$3 = expandable;
        VarHandle.storeStoreFence();
        handler.post(qSSecurityFooterUtils$$ExternalSyntheticLambda30);
    }
}
