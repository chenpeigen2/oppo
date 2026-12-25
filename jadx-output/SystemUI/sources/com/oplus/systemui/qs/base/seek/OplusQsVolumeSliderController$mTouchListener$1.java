package com.oplus.systemui.qs.base.seek;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQsVolumeSliderController$mTouchListener$1 implements View.OnTouchListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQsVolumeSliderController this$0;

    public /* synthetic */ OplusQsVolumeSliderController$mTouchListener$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$r8$classId) {
            case 0:
                if (!((OplusQsBaseToggleSliderLayout) this.this$0.mView).isEditable() && motionEvent.getAction() == 0) {
                    this.this$0.getVolumeController().updateHint();
                    break;
                }
                break;
            default:
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.this$0.isTrackingTouch = true;
                    break;
                } else if (action == 1 || action == 3) {
                    this.this$0.isTrackingTouch = false;
                    break;
                }
                break;
        }
        return false;
    }
}
