package com.oplus.systemui.keyguard;

import android.util.Log;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardBottomAreaController$emptyKeyguardBottomAreaHeightListener$1 implements OplusKeyguardBottomAreaControllerEx.BottomAreaHeightListener {
    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx.BottomAreaHeightListener
    public final void onKeyguardBottomAreaHeightChange() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardBottomAreaController-->onKeyguardBottomAreaHeightChange");
        }
    }
}
