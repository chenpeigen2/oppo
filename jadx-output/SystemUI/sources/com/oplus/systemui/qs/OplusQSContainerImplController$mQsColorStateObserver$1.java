package com.oplus.systemui.qs;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQsColorManagerEx;
import com.android.systemui.qs.QSNode;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSContainerImplController$mQsColorStateObserver$1 implements OplusQsColorManagerEx.QsColorStateObserver {
    public /* synthetic */ OplusQSContainerImplController this$0;

    @Override // com.android.systemui.qs.OplusQsColorManagerEx.QsColorStateObserver
    public final void onQsColorStateChanged(int i) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSContainerImplController", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onQsColorStateChanged updateTextColor qsColorState: "), null, 8);
        Iterator it = this.this$0.mNodes.iterator();
        while (it.hasNext()) {
            ((QSNode) it.next()).onQsColorStateChanged(i);
        }
    }
}
