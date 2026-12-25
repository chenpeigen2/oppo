package com.oplus.systemui.qs;

import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AutoBrightnessController$mSetModeRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AutoBrightnessController this$0;

    public /* synthetic */ AutoBrightnessController$mSetModeRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                QsSettingsValueProxy.Companion.setBrightnessMode(this.this$0.mContext, this.this$0.mAutomaticToSet);
                break;
            default:
                boolean z = QsSettingsValueProxy.Companion.getBrightnessMode(this.this$0.mContext) != 0;
                AutoBrightnessController autoBrightnessController = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("mUpdateModeRunnable mAutomatic: ", ", automatic: ", "AutoBrightnessController-->", autoBrightnessController.mAutomatic, z));
                }
                AutoBrightnessController autoBrightnessController2 = this.this$0;
                if (autoBrightnessController2.mAutomatic != z) {
                    autoBrightnessController2.mAutomatic = z;
                    AutoBrightnessController.access$notifyChanged(autoBrightnessController2);
                    break;
                }
                break;
        }
    }
}
