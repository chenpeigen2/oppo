package androidx.compose.ui.graphics;

import android.annotation.SuppressLint;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CanvasUtils {
    public static final CanvasUtils INSTANCE = new CanvasUtils();
    private static Method inorderBarrierMethod;
    private static Method reorderBarrierMethod;

    @SuppressLint({"SoonBlockedPrivateApi"})
    public final void enableZ(android.graphics.Canvas canvas, boolean z) {
        CanvasZHelper.INSTANCE.enableZ(canvas, z);
    }
}
