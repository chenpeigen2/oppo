package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSThreeStageLayout$3$1 implements View.OnClickListener {
    public /* synthetic */ int $index;
    public /* synthetic */ FrameLayout $view;
    public /* synthetic */ OplusQSThreeStageLayout this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$index;
        if (i == 0) {
            this.this$0.setTag(2);
        } else if (i == 1) {
            this.this$0.setTag(1);
        } else if (i == 2) {
            this.this$0.setTag(0);
        }
        OplusQSThreeStageLayout oplusQSThreeStageLayout = this.this$0;
        int i2 = this.$index;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Object tag = oplusQSThreeStageLayout.getTag();
            int i3 = oplusQSThreeStageLayout.preSelectedIndex;
            int i4 = oplusQSThreeStageLayout.selectedIndex;
            StringBuilder sb = new StringBuilder("onClickListener: tag:");
            sb.append(tag);
            sb.append(" index:");
            sb.append(i2);
            sb.append(" preSelectedIndex:");
            Log.d("SystemUi--QuickSettings", NotificationPanelViewController$$ExternalSyntheticOutline0.m(i3, i4, " selectedIndex:", "OplusQSThreeStageLayout-->", sb));
        }
        OplusQSThreeStageLayout oplusQSThreeStageLayout2 = this.this$0;
        int i5 = oplusQSThreeStageLayout2.selectedIndex;
        int i6 = this.$index;
        if (i5 != i6) {
            oplusQSThreeStageLayout2.viewClick.invoke();
            this.this$0.selectSegmentAt(this.$index);
            View.OnClickListener onClickListener = this.this$0.onClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(this.this$0);
                return;
            }
            return;
        }
        FrameLayout frameLayout = this.$view;
        String string = i6 != 0 ? i6 != 1 ? oplusQSThreeStageLayout2.getContext().getString(R.string.oplus_qs_silent_title) : oplusQSThreeStageLayout2.getContext().getString(R.string.oplus_qs_vibrate_title) : oplusQSThreeStageLayout2.getContext().getString(R.string.oplus_qs_ring_title);
        string.getClass();
        OplusQSThreeStageLayout$announceCurrentMode$1 oplusQSThreeStageLayout$announceCurrentMode$1 = new OplusQSThreeStageLayout$announceCurrentMode$1();
        oplusQSThreeStageLayout$announceCurrentMode$1.$host = frameLayout;
        oplusQSThreeStageLayout$announceCurrentMode$1.$text = string;
        VarHandle.storeStoreFence();
        frameLayout.post(oplusQSThreeStageLayout$announceCurrentMode$1);
    }
}
