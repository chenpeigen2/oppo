package com.oplus.systemui.volume;

import android.view.MotionEvent;
import android.view.View;
import com.oplus.systemui.volume.touch.SingleAppVolumeButtonTouchHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSingleAppVolumeButtonViewController$init$imageButtonView$1$2 implements View.OnTouchListener {
    public /* synthetic */ OplusSingleAppVolumeButtonViewController this$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        SingleAppVolumeButtonTouchHandler singleAppVolumeButtonTouchHandler = this.this$0.touchHandler;
        if (singleAppVolumeButtonTouchHandler == null) {
            return false;
        }
        motionEvent.getClass();
        return singleAppVolumeButtonTouchHandler.onTouchEvent(motionEvent);
    }
}
