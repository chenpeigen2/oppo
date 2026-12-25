package com.oplus.keyguard.utils;

import android.os.Trace;
import android.util.Log;
import android.view.View;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardRapidUnlockUtils$Companion$talkToSurfaceFlingerForLayer$task$1 implements Runnable {
    public /* synthetic */ String $layerName;
    public /* synthetic */ String $reason;
    public /* synthetic */ View $view;
    public /* synthetic */ boolean $visible;

    @Override // java.lang.Runnable
    public final void run() {
        Trace.traceBegin(8L, "talkToSurfaceFlingerForLayer:" + this.$layerName);
        try {
            boolean z = this.$visible;
            String str = this.$layerName;
            String str2 = this.$reason;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardRapidUnlockUtils-->".concat("setVisibilityBySurfaceControl ,visible = " + z + ", layerName = " + str + ", reason " + str2));
            }
            KeyguardRapidUnlockUtils.Companion companion = KeyguardRapidUnlockUtils.Companion;
            View view = this.$view;
            boolean z2 = this.$visible;
            String str3 = this.$layerName;
            String str4 = this.$reason;
            companion.getClass();
            KeyguardRapidUnlockUtils.Companion.setVisibilityBySurfaceControl(view, z2, str3, str4);
        } catch (Exception e) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("setVisibilityBySurfaceControl failed ", e.getMessage(), "KeyguardRapidUnlockUtils");
        }
        Trace.traceEnd(8L);
    }
}
