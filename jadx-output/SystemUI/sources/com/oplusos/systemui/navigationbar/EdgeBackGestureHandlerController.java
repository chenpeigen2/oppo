package com.oplusos.systemui.navigationbar;

import android.util.Log;
import android.util.SparseArray;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EdgeBackGestureHandlerController {
    public static final EdgeBackGestureHandlerController INSTANCE = new EdgeBackGestureHandlerController();
    private static SparseArray<EdgeBackGestureHandler> mEdgeBackController = new SparseArray<>();

    public static final EdgeBackGestureHandler getEdgeBackController(int i) {
        Log.i("EdgeBackGestureHandlerController", "getEdgeBackController, mConfigurations: " + mEdgeBackController + ", displayId: " + i);
        if (mEdgeBackController.contains(i)) {
            return mEdgeBackController.get(i);
        }
        return null;
    }

    public static final SparseArray<EdgeBackGestureHandler> getEdgeBackHandlerArrs() {
        return mEdgeBackController;
    }

    public static final void putEdgeBackController(int i, EdgeBackGestureHandler edgeBackGestureHandler) {
        if (!mEdgeBackController.contains(i)) {
            mEdgeBackController.put(i, edgeBackGestureHandler);
        }
        Log.i("EdgeBackGestureHandlerController", "putEdgeBackController, mConfigurations: " + mEdgeBackController + ", displayId: " + i);
    }
}
