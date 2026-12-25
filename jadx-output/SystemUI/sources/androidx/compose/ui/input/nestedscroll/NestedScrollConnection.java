package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface NestedScrollConnection {
    /* renamed from: onPostFling-RZ2iAVY */
    default Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        return Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M());
    }

    /* renamed from: onPostScroll-DzOQY0M */
    default long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        return Offset.Companion.m2843getZeroF1C5BW0();
    }

    /* renamed from: onPreFling-QWom1Mo */
    default Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        return Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M());
    }

    /* renamed from: onPreScroll-OzD1aCk */
    default long mo605onPreScrollOzD1aCk(int i, long j) {
        return Offset.Companion.m2843getZeroF1C5BW0();
    }
}
