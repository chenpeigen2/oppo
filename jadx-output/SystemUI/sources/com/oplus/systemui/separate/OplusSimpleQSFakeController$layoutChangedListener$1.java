package com.oplus.systemui.separate;

import android.util.Log;
import android.view.View;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSimpleQSFakeController$layoutChangedListener$1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusSimpleQSFakeController this$0;

    public /* synthetic */ OplusSimpleQSFakeController$layoutChangedListener$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.$r8$classId) {
            case 0:
                if (i != i5) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "OplusSimpleQSFakeController-->layoutChangedListener,updateFakeElementLoc");
                    }
                    this.this$0.updateFakeElementLoc();
                    break;
                }
                break;
            default:
                View statusIcons = this.this$0.getStatusIcons();
                if (statusIcons != null) {
                    statusIcons.setPivotX(statusIcons.isLayoutRtl() ? 0.0f : statusIcons.getWidth());
                    statusIcons.setPivotY(statusIcons.getHeight() / 2.0f);
                    break;
                }
                break;
        }
    }
}
