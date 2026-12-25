package com.android.systemui.statusbar.notification.helper;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplus.confinemode.OplusConfineModeManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StudyCenterHelper$confineModeObserver$1 implements OplusConfineModeManager.ConfineModeObserver {
    public /* synthetic */ StudyCenterHelper this$0;

    public final void onChange(int i, int i2, int i3) {
        if (i2 == 16) {
            this.this$0.isStudyCenterMode = true;
        } else if (i2 == 0 && i == 16) {
            this.this$0.isStudyCenterMode = false;
        }
        StudyCenterHelper studyCenterHelper = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("StudyCenterHelper-->", "SystemUi--Notification", FloatList$$ExternalSyntheticOutline0.m("onChange: oldMode = ", i, i2, ", newMode = ", ", isStudyCenterMode = "), studyCenterHelper.isStudyCenterMode);
        }
    }
}
