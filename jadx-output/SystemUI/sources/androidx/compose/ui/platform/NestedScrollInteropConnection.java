package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewCompat;
import java.util.WeakHashMap;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NestedScrollInteropConnection implements NestedScrollConnection {
    private final int[] consumedScrollCache;
    private final NestedScrollingChildHelper nestedScrollChildHelper;
    private final View view;

    public NestedScrollInteropConnection(View view, float f) {
        this.view = view;
        NestedScrollingChildHelper nestedScrollingChildHelper = new NestedScrollingChildHelper(view);
        nestedScrollingChildHelper.setNestedScrollingEnabled(true);
        this.nestedScrollChildHelper = nestedScrollingChildHelper;
        this.consumedScrollCache = new int[2];
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        view.setNestedScrollingEnabled(true);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        if (this.nestedScrollChildHelper.hasNestedScrollingParent(0)) {
            this.nestedScrollChildHelper.stopNestedScroll(0);
        }
        if (this.nestedScrollChildHelper.hasNestedScrollingParent(1)) {
            this.nestedScrollChildHelper.stopNestedScroll(1);
        }
        return Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M());
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        if (!this.nestedScrollChildHelper.startNestedScroll(NestedScrollInteropConnectionKt.m4062access$getScrollAxesk4lQ0M(j2), NestedScrollInteropConnectionKt.m4064access$toViewTypeGyEprt8(i))) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        int[] iArr = this.consumedScrollCache;
        ArraysKt___ArraysJvmKt.fill(iArr, 0, 0, iArr.length);
        int iComposeToViewOffset = NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (j2 >> 32)));
        int iComposeToViewOffset2 = NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (j2 & 4294967295L)));
        this.nestedScrollChildHelper.dispatchNestedScrollInternal(NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (j >> 32))), NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (j & 4294967295L))), iComposeToViewOffset, iComposeToViewOffset2, null, NestedScrollInteropConnectionKt.m4064access$toViewTypeGyEprt8(i), this.consumedScrollCache);
        return NestedScrollInteropConnectionKt.m4063access$toOffsetmoWRBKg(j2, iComposeToViewOffset, iComposeToViewOffset2, this.consumedScrollCache);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        if (!this.nestedScrollChildHelper.dispatchNestedPreFling(Velocity.m4602getXimpl(j) * (-1.0f), Velocity.m4603getYimpl(j) * (-1.0f)) && !this.nestedScrollChildHelper.dispatchNestedFling(Velocity.m4602getXimpl(j) * (-1.0f), Velocity.m4603getYimpl(j) * (-1.0f), true)) {
            j = Velocity.Companion.m4609getZero9UxMQ8M();
        }
        return Velocity.m4600boximpl(j);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo605onPreScrollOzD1aCk(int i, long j) {
        if (!this.nestedScrollChildHelper.startNestedScroll(NestedScrollInteropConnectionKt.m4062access$getScrollAxesk4lQ0M(j), NestedScrollInteropConnectionKt.m4064access$toViewTypeGyEprt8(i))) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        int[] iArr = this.consumedScrollCache;
        ArraysKt___ArraysJvmKt.fill(iArr, 0, 0, iArr.length);
        int iComposeToViewOffset = NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (j >> 32)));
        int iComposeToViewOffset2 = NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (4294967295L & j)));
        this.nestedScrollChildHelper.dispatchNestedPreScroll(iComposeToViewOffset, iComposeToViewOffset2, this.consumedScrollCache, null, NestedScrollInteropConnectionKt.m4064access$toViewTypeGyEprt8(i));
        return NestedScrollInteropConnectionKt.m4063access$toOffsetmoWRBKg(j, iComposeToViewOffset, iComposeToViewOffset2, this.consumedScrollCache);
    }
}
