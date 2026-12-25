package com.oplus.systemui.plugins.qs.customize.component;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSTilesComponent$removeAnimateEnd$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSTilesComponent this$0;

    public /* synthetic */ OplusQSTilesComponent$removeAnimateEnd$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchMethodException, SecurityException {
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusQSTilesComponent-->[removeAnimateEnd] start ");
                }
                OplusQSTilesComponent.refreshEmptyCell$default(this.this$0);
                break;
            default:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusQSTilesComponent-->[onEnterAddingMode] onAddingTransitionEnd");
                }
                OplusQSTilesComponent oplusQSTilesComponent = this.this$0;
                oplusQSTilesComponent.pageIndexBeforeEnterAdding = oplusQSTilesComponent.getCurrentPage();
                OplusQSTilesComponent.refreshEmptyCell$default(this.this$0);
                this.this$0.recyclerView.smoothScrollToPosition(this.this$0.getCustomLayoutManager().getLayoutConfig().getSpecifyLoc().size());
                this.this$0.onAddingTransitionEnd = null;
                break;
        }
    }
}
