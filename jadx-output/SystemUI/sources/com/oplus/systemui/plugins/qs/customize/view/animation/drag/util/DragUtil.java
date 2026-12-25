package com.oplus.systemui.plugins.qs.customize.view.animation.drag.util;

import android.content.ClipData;
import android.view.View;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.LocationFixShadowBuilder;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.data.InputDragData;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DragUtil {
    public static final DragUtil INSTANCE = new DragUtil();
    private static final String TAG = "DragUtil";

    public static final <DATA> boolean startDrag(View view, ClipData clipData, DATA data, int i, int i2) {
        if (i < 0 || i2 < 0) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "startDrag init error fixInitialTouchX=", " fixInitialTouchY="), null, 8);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        return view.startDragAndDrop(clipData, new LocationFixShadowBuilder(i, i2, view, false), new InputDragData(data, i, i2), 512);
    }

    public static final void updateShadowBuilder(View view, boolean z, int i, int i2) {
        view.updateDragShadow(new LocationFixShadowBuilder(i, i2, view, z));
    }
}
