package com.oplus.systemui.notification.row.menupanel.session;

import android.util.Log;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OverlayMenuSessionController$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OverlayMenuSessionController f$0;
    public /* synthetic */ OverlayMenuSessionRequest f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ OverlayMenuSessionController$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                OverlayMenuSessionController overlayMenuSessionController = this.f$0;
                OverlayMenuSessionRequest overlayMenuSessionRequest = this.f$1;
                int i = this.f$2;
                String strDenyReason = i == overlayMenuSessionController.showGeneration ? overlayMenuSessionController.denyReason(OverlayMenuSessionController.sessionContext(overlayMenuSessionRequest, OverlayMenuPhase.BEFORE_ADD_VIEW)) : "stale_generation";
                if (strDenyReason != null) {
                    OverlayMenuPhase overlayMenuPhase = OverlayMenuPhase.BEFORE_ADD_VIEW;
                    int i2 = overlayMenuSessionController.showGeneration;
                    StringBuilder sb = new StringBuilder("attachView denied phase=");
                    sb.append(overlayMenuPhase);
                    sb.append(" cause=");
                    sb.append(strDenyReason);
                    sb.append(" generation=");
                    LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OverlayMenuSession", Fragment$5$$ExternalSyntheticOutline0.m(sb, i, i2, " currentGeneration="), null, 8);
                }
                return Boolean.valueOf(strDenyReason == null);
            case 1:
                return OverlayMenuSessionController.m10340$r8$lambda$wFgiJNMwJsa4PTWCcPlNIDspo0(this.f$0, this.f$1, this.f$2);
            default:
                OverlayMenuSessionController overlayMenuSessionController2 = this.f$0;
                OverlayMenuSessionRequest overlayMenuSessionRequest2 = this.f$1;
                int i3 = this.f$2;
                if (i3 == overlayMenuSessionController2.showGeneration) {
                    LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OverlayMenuSession", KeyguardLogger$$ExternalSyntheticOutline0.m("view abandoned generation=", i3, " request=", OverlayMenuSessionController.requestSummary(overlayMenuSessionRequest2)), null, 8);
                    overlayMenuSessionController2.requestHide("show_abandoned", false, null);
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("view abandoned ignored generation=", i3, overlayMenuSessionController2.showGeneration, " currentGeneration=", "OverlayMenuSession-->"));
                }
                return Unit.INSTANCE;
        }
    }
}
