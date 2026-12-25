package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.communal.ui.compose.extensions.LazyGridStateExtKt;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$CommunalHub$4$1 implements PointerInputEventHandler {
    public /* synthetic */ ContentListState $contentListState;
    public /* synthetic */ MutableState $contentOffset$delegate;
    public /* synthetic */ LazyGridState $gridState;
    public /* synthetic */ LayoutDirection $layoutDirection;
    public /* synthetic */ int $screenWidth;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$CommunalHub$4$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ ContentListState $contentListState;
        public /* synthetic */ MutableState $contentOffset$delegate;
        public /* synthetic */ LazyGridState $gridState;
        public /* synthetic */ LayoutDirection $layoutDirection;
        public /* synthetic */ int $screenWidth;
        public /* synthetic */ BaseCommunalViewModel $viewModel;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            long j = ((Offset) obj).packedValue;
            LazyGridItemInfo lazyGridItemInfoM5664firstItemAtOffsetUv8p0NA = LazyGridStateExtKt.m5664firstItemAtOffsetUv8p0NA(this.$gridState.getLayoutInfo().getVisibleItemsInfo(), Offset.m2834minusMKHz9U((Float.floatToRawIntBits(this.$layoutDirection == LayoutDirection.Rtl ? this.$screenWidth - Float.intBitsToFloat((int) (j >> 32)) : Float.intBitsToFloat((int) (j >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L), ((Offset) this.$contentOffset$delegate.getValue()).packedValue));
            Integer numValueOf = lazyGridItemInfoM5664firstItemAtOffsetUv8p0NA != null ? Integer.valueOf(((LazyGridMeasuredItem) lazyGridItemInfoM5664firstItemAtOffsetUv8p0NA).getIndex()) : null;
            if ((numValueOf != null ? CommunalHubKt.access$keyAtIndexIfEditable(numValueOf.intValue(), this.$contentListState.getList()) : null) == null) {
                this.$viewModel.setSelectedKey(null);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        PointerEventPass pointerEventPass = PointerEventPass.Initial;
        LayoutDirection layoutDirection = this.$layoutDirection;
        int i = this.$screenWidth;
        LazyGridState lazyGridState = this.$gridState;
        BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
        MutableState mutableState = this.$contentOffset$delegate;
        ContentListState contentListState = this.$contentListState;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$layoutDirection = layoutDirection;
        anonymousClass1.$screenWidth = i;
        anonymousClass1.$gridState = lazyGridState;
        anonymousClass1.$viewModel = baseCommunalViewModel;
        anonymousClass1.$contentOffset$delegate = mutableState;
        anonymousClass1.$contentListState = contentListState;
        VarHandle.storeStoreFence();
        Object objObserveTaps$default = PointerInputScopeExtKt.observeTaps$default(pointerInputScope, anonymousClass1, continuation, 2);
        return objObserveTaps$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objObserveTaps$default : Unit.INSTANCE;
    }
}
