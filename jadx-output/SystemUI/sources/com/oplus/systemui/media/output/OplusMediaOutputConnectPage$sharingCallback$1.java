package com.oplus.systemui.media.output;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputConnectPage$sharingCallback$1 implements Consumer {
    public /* synthetic */ OplusMediaOutputConnectPage this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        OplusMediaOutputPage oplusMediaOutputPage = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onSharingCallback: sharing result: ", "OplusMediaOutputConnectPage-->", "SystemUi--QuickSettings", zBooleanValue);
        }
        if (zBooleanValue) {
            oplusMediaOutputPage.getPageManager().removePage(oplusMediaOutputPage);
        } else {
            oplusMediaOutputPage.getPageManager().switchPage(new OplusMediaOutputShareResultPage(oplusMediaOutputPage.getContext(), oplusMediaOutputPage.getPageManager(), oplusMediaOutputPage.getAudioSharingInteractor()));
        }
    }
}
