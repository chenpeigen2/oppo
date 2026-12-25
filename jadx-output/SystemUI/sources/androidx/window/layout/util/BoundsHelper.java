package androidx.window.layout.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface BoundsHelper {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "BoundsHelper";

        private Companion() {
        }

        public final BoundsHelper getInstance() {
            return BoundsHelperApi30Impl.INSTANCE;
        }

        public final String getTAG() {
            return TAG;
        }
    }

    Rect currentWindowBounds(Activity activity);

    Rect maximumWindowBounds(Context context);
}
