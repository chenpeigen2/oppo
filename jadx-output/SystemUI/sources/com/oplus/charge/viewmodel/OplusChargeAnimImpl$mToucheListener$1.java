package com.oplus.charge.viewmodel;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.charge.util.ChargeLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusChargeAnimImpl$mToucheListener$1 implements View.OnTouchListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusChargeAnimImpl this$0;

    public /* synthetic */ OplusChargeAnimImpl$mToucheListener$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                int actionMasked = motionEvent.getActionMasked();
                int pointerCount = motionEvent.getPointerCount();
                if (actionMasked == 1 || (actionMasked == 3 && pointerCount == 1 && this.this$0.chargeAnimState != 4)) {
                    ChargeLogUtil.i(OplusChargeAnimImpl.TAG, "OnTouchListener CHARGE_STATE_CANCEL");
                    this.this$0.updateChargeAnimState(4, "touch screen");
                }
                return true;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                int pointerCount2 = motionEvent.getPointerCount();
                if (actionMasked2 == 1 || actionMasked2 == 3) {
                    OplusChargeAnimImpl oplusChargeAnimImpl = this.this$0;
                    if (oplusChargeAnimImpl.longClickTriggered) {
                        oplusChargeAnimImpl.longClickTriggered = false;
                    } else if (pointerCount2 == 1 && oplusChargeAnimImpl.chargeAnimState != 4) {
                        ChargeLogUtil.i(OplusChargeAnimImpl.TAG, "mCircleToucheListener CHARGE_STATE_CANCEL");
                        this.this$0.updateChargeAnimState(4, "touch screen");
                    }
                }
                return false;
        }
    }
}
