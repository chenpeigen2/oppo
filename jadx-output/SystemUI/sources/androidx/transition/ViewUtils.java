package androidx.transition;

import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ViewUtils {
    public static final ViewUtilsApi29 IMPL = null;
    public static final AnonymousClass1 TRANSITION_ALPHA;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.transition.ViewUtils$1] */
    static {
        final int i = 0;
        TRANSITION_ALPHA = new Property(Float.class, "translationAlpha") { // from class: androidx.transition.ViewUtils.1
            @Override // android.util.Property
            public final Object get(Object obj) {
                switch (i) {
                    case 0:
                        return Float.valueOf(((View) obj).getTransitionAlpha());
                    default:
                        return ((View) obj).getClipBounds();
                }
            }

            @Override // android.util.Property
            public final void set(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((View) obj).setTransitionAlpha(((Float) obj2).floatValue());
                        break;
                    default:
                        ((View) obj).setClipBounds((Rect) obj2);
                        break;
                }
            }
        };
        final int i2 = 1;
        new Property(Rect.class, "clipBounds") { // from class: androidx.transition.ViewUtils.1
            @Override // android.util.Property
            public final Object get(Object obj) {
                switch (i2) {
                    case 0:
                        return Float.valueOf(((View) obj).getTransitionAlpha());
                    default:
                        return ((View) obj).getClipBounds();
                }
            }

            @Override // android.util.Property
            public final void set(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((View) obj).setTransitionAlpha(((Float) obj2).floatValue());
                        break;
                    default:
                        ((View) obj).setClipBounds((Rect) obj2);
                        break;
                }
            }
        };
    }
}
