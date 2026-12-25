package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$CommunalHub$nestedScrollConnection$1$1 implements NestedScrollConnection {
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public /* bridge */ /* synthetic */ Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        return super.mo314onPostFlingRZ2iAVY(j, j2, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        return super.mo316onPreFlingQWom1Mo(j, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo605onPreScrollOzD1aCk(int i, long j) {
        this.$viewModel.onNestedScrolling();
        return Offset.Companion.m2843getZeroF1C5BW0();
    }
}
