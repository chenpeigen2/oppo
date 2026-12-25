package com.oplus.posteffect.util;

import android.content.Context;
import android.graphics.RenderNode;
import android.os.Handler;
import android.util.SparseArray;
import android.view.SurfaceControl;
import com.oplus.wrapper.graphics.RenderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OsdkUtilsKt {
    public static final void addPositionUpdateListenerByOSDK(RenderNode renderNode, RenderNode.PositionUpdateListener positionUpdateListener) {
        new com.oplus.wrapper.graphics.RenderNode(renderNode).addPositionUpdateListener(positionUpdateListener);
    }

    public static final int getHeightByOSDK(SurfaceControl surfaceControl) {
        return new com.oplus.wrapper.view.SurfaceControl(surfaceControl).getHeight();
    }

    public static final Handler getMainThreadHandlerByOSDK(Context context) {
        return new com.oplus.wrapper.content.Context(context).getMainThreadHandler();
    }

    public static final int getWidthOSDK(SurfaceControl surfaceControl) {
        return new com.oplus.wrapper.view.SurfaceControl(surfaceControl).getWidth();
    }

    public static final <E> E removeReturnOldByOSDK(SparseArray<E> sparseArray, int i) {
        return (E) new com.oplus.wrapper.util.SparseArray(sparseArray).removeReturnOld(i);
    }
}
