package com.oplus.systemui.media.model;

import com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaDataModelImpl$innerOplusMediaDataCallBack$1 implements OplusMediaDataManagerEx.OplusMediaDataCallBack {
    public /* synthetic */ OplusMediaDataModelImpl this$0;

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx.OplusMediaDataCallBack
    public final void onPlayerInfoChange(List list) {
        Iterator it = this.this$0.mediaCallbackList.iterator();
        while (it.hasNext()) {
            ((OplusMediaDataManagerEx.OplusMediaDataCallBack) it.next()).onPlayerInfoChange(list);
        }
    }
}
