package com.oplus.systemui.separate;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSFgs;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSeparateQSFgsManager$fgsNumberCallback$1$onNumberOfPackagesChanged$1 implements Runnable {
    public /* synthetic */ int $numPackages;
    public /* synthetic */ OplusSeparateQSFgsManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusSeparateQSPrivacyManager", ListPopupWindow$$ExternalSyntheticOutline0.m(this.$numPackages, "onNumberOfPackagesChanged numPackages "), null, 8);
        OplusSeparateQSFgsManager oplusSeparateQSFgsManager = this.this$0;
        oplusSeparateQSFgsManager.qsNumPackages = this.$numPackages;
        CopyOnWriteArrayList copyOnWriteArrayList = oplusSeparateQSFgsManager.qsFgsCallBacks;
        int i = this.$numPackages;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((QSFgs.CallBack) it.next()).onNumberOfPackagesChanged(i, false);
        }
    }
}
