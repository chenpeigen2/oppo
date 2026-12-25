package androidx.compose.ui.graphics.layer;

import android.view.View;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OutlineUtils {
    public static final OutlineUtils INSTANCE = new OutlineUtils();
    private static Method rebuildOutlineMethod;

    public final boolean rebuildOutline(View view) {
        view.invalidateOutline();
        return true;
    }
}
