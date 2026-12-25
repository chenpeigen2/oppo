package com.oplus.systemui.volume.view;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.volume.utils.VolumeLayoutUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusVolumeDialogView$initDialog$4$2 implements View.OnTouchListener {
    public /* synthetic */ RecyclerView $it;
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1 || VolumeLayoutUtil.isPointInAnyItem(this.$it, motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        this.this$0.getVolumeInteractor().dismiss(1);
        return false;
    }
}
