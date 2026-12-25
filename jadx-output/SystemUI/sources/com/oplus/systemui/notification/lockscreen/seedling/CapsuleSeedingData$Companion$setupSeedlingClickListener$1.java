package com.oplus.systemui.notification.lockscreen.seedling;

import android.view.View;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleSeedingData$Companion$setupSeedlingClickListener$1 implements View.OnClickListener {
    public /* synthetic */ String $key;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str = this.$key;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("SeedlingClicked-Icon:[", str, "]", "CapsuleSeedingData-->", "SystemUi--Notification");
        }
    }
}
