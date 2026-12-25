package androidx.compose.ui.platform;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ViewConfiguration {
    long getDoubleTapMinTimeMillis();

    long getDoubleTapTimeoutMillis();

    default float getHandwritingGestureLineMargin() {
        return 16.0f;
    }

    default float getHandwritingSlop() {
        return 2.0f;
    }

    long getLongPressTimeoutMillis();

    default float getMaximumFlingVelocity() {
        return Float.MAX_VALUE;
    }

    default float getMinimumFlingVelocity() {
        return 0.0f;
    }

    /* renamed from: getMinimumTouchTargetSize-MYxV2XQ */
    default long mo3929getMinimumTouchTargetSizeMYxV2XQ() {
        return DpKt.m4523DpSizeYgX7TsA(Dp.m4514constructorimpl(48.0f), Dp.m4514constructorimpl(48.0f));
    }

    float getTouchSlop();
}
