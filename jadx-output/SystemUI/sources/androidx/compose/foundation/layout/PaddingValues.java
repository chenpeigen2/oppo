package androidx.compose.foundation.layout;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PaddingValues {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Absolute implements PaddingValues {
        public float bottom;
        public float left;
        public float right;
        public float top;

        /* renamed from: getBottom-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m477getBottomD9Ej5fM$annotations() {
        }

        /* renamed from: getLeft-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m478getLeftD9Ej5fM$annotations() {
        }

        /* renamed from: getRight-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m479getRightD9Ej5fM$annotations() {
        }

        /* renamed from: getTop-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m480getTopD9Ej5fM$annotations() {
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateBottomPadding-D9Ej5fM */
        public final float mo428calculateBottomPaddingD9Ej5fM() {
            return this.bottom;
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateLeftPadding-u2uoSUM */
        public float mo429calculateLeftPaddingu2uoSUM(LayoutDirection layoutDirection) {
            return this.left;
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateRightPadding-u2uoSUM */
        public float mo430calculateRightPaddingu2uoSUM(LayoutDirection layoutDirection) {
            return this.right;
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateTopPadding-D9Ej5fM */
        public final float mo431calculateTopPaddingD9Ej5fM() {
            return this.top;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Absolute)) {
                return false;
            }
            Absolute absolute = (Absolute) obj;
            return Dp.m4515equalsimpl0(this.left, absolute.left) && Dp.m4515equalsimpl0(this.top, absolute.top) && Dp.m4515equalsimpl0(this.right, absolute.right) && Dp.m4515equalsimpl0(this.bottom, absolute.bottom);
        }

        public final int hashCode() {
            float f = this.left;
            Dp.Companion companion = Dp.Companion;
            return Float.hashCode(this.bottom) + ChangeSize$$ExternalSyntheticOutline0.m(this.right, ChangeSize$$ExternalSyntheticOutline0.m(this.top, Float.hashCode(f) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PaddingValues.Absolute(left=");
            ClickableElement$$ExternalSyntheticOutline0.m(this.left, ", top=", sb);
            ClickableElement$$ExternalSyntheticOutline0.m(this.top, ", right=", sb);
            ClickableElement$$ExternalSyntheticOutline0.m(this.right, ", bottom=", sb);
            sb.append((Object) Dp.m4516toStringimpl(this.bottom));
            sb.append(')');
            return sb.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final PaddingValues Zero;

        static {
            float fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
            float fM4514constructorimpl2 = Dp.m4514constructorimpl(0.0f);
            float fM4514constructorimpl3 = Dp.m4514constructorimpl(0.0f);
            float fM4514constructorimpl4 = Dp.m4514constructorimpl(0.0f);
            Absolute absolute = new Absolute();
            absolute.left = fM4514constructorimpl;
            absolute.top = fM4514constructorimpl2;
            absolute.right = fM4514constructorimpl3;
            absolute.bottom = fM4514constructorimpl4;
            if (!((fM4514constructorimpl >= 0.0f) & (fM4514constructorimpl2 >= 0.0f) & (fM4514constructorimpl3 >= 0.0f) & (fM4514constructorimpl4 >= 0.0f))) {
                InlineClassHelperKt.throwIllegalArgumentException("Padding must be non-negative");
            }
            VarHandle.storeStoreFence();
            Zero = absolute;
        }

        public static /* synthetic */ void getZero$annotations() {
        }

        public final PaddingValues getZero() {
            return Zero;
        }
    }

    /* renamed from: calculateBottomPadding-D9Ej5fM */
    float mo428calculateBottomPaddingD9Ej5fM();

    /* renamed from: calculateLeftPadding-u2uoSUM */
    float mo429calculateLeftPaddingu2uoSUM(LayoutDirection layoutDirection);

    /* renamed from: calculateRightPadding-u2uoSUM */
    float mo430calculateRightPaddingu2uoSUM(LayoutDirection layoutDirection);

    /* renamed from: calculateTopPadding-D9Ej5fM */
    float mo431calculateTopPaddingD9Ej5fM();
}
