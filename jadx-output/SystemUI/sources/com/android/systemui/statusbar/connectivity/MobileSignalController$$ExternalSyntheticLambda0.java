package com.android.systemui.statusbar.connectivity;

import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MobileSignalController$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileSignalController f$0;

    public /* synthetic */ MobileSignalController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        MobileSignalController mobileSignalController = this.f$0;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) obj;
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_STATUSBAR, mobileSignalController.mTag, "dataEnabled: " + bool);
                }
                mobileSignalController.updateTelephony();
                break;
            default:
                Integer num = (Integer) obj;
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_STATUSBAR, mobileSignalController.mTag, "carrierId: " + num);
                }
                mobileSignalController.updateTelephony();
                break;
        }
    }
}
