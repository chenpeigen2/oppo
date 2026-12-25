package androidx.window.layout;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WindowInfoController {
    public static final Companion Companion = new Companion(0);

    public static final WindowInfoController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public abstract void requestVisualState(Context context, VisualStateRequest visualStateRequest);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final WindowInfoController getInstance(Context context) {
            return new WindowInfoControllerImpl();
        }

        private Companion() {
        }
    }
}
