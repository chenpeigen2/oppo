package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import com.android.systemui.qs.panels.ui.viewmodel.PaginatedGridViewModel;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PaginatedGridLayout$TileGrid$3$nestedScrollConnection$1$1 implements NestedScrollConnection {
    public /* synthetic */ PaginatedGridViewModel $viewModel;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public /* bridge */ /* synthetic */ Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        return super.mo314onPostFlingRZ2iAVY(j, j2, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public final Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        this.$viewModel.registerSideSwipeGesture();
        return Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M());
    }
}
