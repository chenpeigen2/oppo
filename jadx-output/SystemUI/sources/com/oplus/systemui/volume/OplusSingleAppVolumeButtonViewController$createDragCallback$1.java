package com.oplus.systemui.volume;

import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.volume.touch.SingleAppVolumeButtonTouchHandler;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSingleAppVolumeButtonViewController$createDragCallback$1 implements SingleAppVolumeButtonTouchHandler.DragCallback {
    public /* synthetic */ OplusSingleAppVolumeButtonViewController this$0;

    public final void onDragEnd(float f, float f2) {
        OplusSingleAppVolumeButtonViewController oplusSingleAppVolumeButtonViewController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->".concat(ListPopupWindow$$ExternalSyntheticOutline0.m("onDragEnd velocity=(", f, ", ", f2, ")")));
        }
        OplusSingleAppVolumeButtonViewController.access$performSnapToEdge(oplusSingleAppVolumeButtonViewController, f, f2);
    }

    public final void onUp() {
        this.this$0.setStatusBarExpandable(true);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->onUp");
        }
    }
}
