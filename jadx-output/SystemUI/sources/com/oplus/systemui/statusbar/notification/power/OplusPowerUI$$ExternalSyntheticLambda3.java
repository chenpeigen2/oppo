package com.oplus.systemui.statusbar.notification.power;

import android.telecom.TelecomManager;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusPowerUI$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPowerUI f$0;

    public /* synthetic */ OplusPowerUI$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int callState;
        int i = this.$r8$classId;
        OplusPowerUI oplusPowerUI = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(oplusPowerUI.mLastUiPlugged);
            default:
                oplusPowerUI.getClass();
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "Oplus_PowerUI", "ACTION_PHONE_STATE_CHANGED");
                }
                TelecomManager telecomManager = (TelecomManager) oplusPowerUI.mContext.getSystemService("telecom");
                if (telecomManager != null) {
                    callState = telecomManager.getCallState();
                    if (LogUtil.getNormalDebug()) {
                        MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(callState, "ACTION_PHONE_STATE_CHANGED: state = ", LogUtil.TAG_COMMON, "Oplus_PowerUI");
                    }
                } else {
                    callState = 0;
                }
                if (callState == 0) {
                    return Unit.INSTANCE;
                }
                ThreadManager threadManager = ThreadManager.getInstance();
                OplusPowerUI$$ExternalSyntheticLambda0 oplusPowerUI$$ExternalSyntheticLambda0 = new OplusPowerUI$$ExternalSyntheticLambda0(2);
                oplusPowerUI$$ExternalSyntheticLambda0.f$0 = oplusPowerUI;
                VarHandle.storeStoreFence();
                threadManager.postInMainThread(oplusPowerUI$$ExternalSyntheticLambda0);
                return Unit.INSTANCE;
        }
    }
}
