package com.oplus.systemui.qs.base.seek;

import android.view.View;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsToggleSliderTouchExt$internalToggleClickProxy$1 implements View.OnClickListener, Runnable {
    public /* synthetic */ OplusQsToggleSliderTouchExt this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.this$0.toggleClickListener;
        if (onClickListener == null) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQsToggleSliderTouchExt", "toggleClickListener onClick isPressed=" + (view != null ? Boolean.valueOf(view.isPressed()) : null), null, 8);
        this.this$0.layout.playSoundEffect(0);
        onClickListener.onClick(view);
    }

    @Override // java.lang.Runnable
    public final void run() {
        onClick(this.this$0.toggleView);
    }
}
