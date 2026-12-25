package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$CommunalHub$6$1 implements PointerInputEventHandler {
    public /* synthetic */ State $communalContent$delegate;
    public /* synthetic */ MutableState $contentOffset$delegate;
    public /* synthetic */ MutableState $gridCoordinates$delegate;
    public /* synthetic */ LazyGridState $gridState;
    public /* synthetic */ LayoutDirection $layoutDirection;
    public /* synthetic */ int $screenWidth;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$CommunalHub$6$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ State $communalContent$delegate;
        public /* synthetic */ MutableState $contentOffset$delegate;
        public /* synthetic */ MutableState $gridCoordinates$delegate;
        public /* synthetic */ LazyGridState $gridState;
        public /* synthetic */ LayoutDirection $layoutDirection;
        public /* synthetic */ int $screenWidth;
        public /* synthetic */ BaseCommunalViewModel $viewModel;

        /* JADX WARN: Removed duplicated region for block: B:14:0x0081  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invoke(java.lang.Object r12) {
            /*
                r11 = this;
                androidx.compose.ui.geometry.Offset r12 = (androidx.compose.ui.geometry.Offset) r12
                long r0 = r12.packedValue
                com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r12 = r11.$viewModel
                androidx.compose.runtime.MutableState r2 = r11.$gridCoordinates$delegate
                java.lang.Object r2 = r2.getValue()
                androidx.compose.ui.layout.LayoutCoordinates r2 = (androidx.compose.ui.layout.LayoutCoordinates) r2
                r3 = 0
                if (r2 == 0) goto L5f
                androidx.compose.ui.unit.LayoutDirection r4 = r11.$layoutDirection
                int r5 = r11.$screenWidth
                androidx.compose.runtime.MutableState r6 = r11.$contentOffset$delegate
                androidx.compose.ui.unit.LayoutDirection r7 = androidx.compose.ui.unit.LayoutDirection.Rtl
                r8 = 32
                if (r4 != r7) goto L27
                float r4 = (float) r5
                long r9 = r0 >> r8
                int r5 = (int) r9
                float r5 = java.lang.Float.intBitsToFloat(r5)
                float r4 = r4 - r5
                goto L2e
            L27:
                long r4 = r0 >> r8
                int r4 = (int) r4
                float r4 = java.lang.Float.intBitsToFloat(r4)
            L2e:
                r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r9
                int r0 = (int) r0
                float r0 = java.lang.Float.intBitsToFloat(r0)
                int r1 = java.lang.Float.floatToRawIntBits(r4)
                long r4 = (long) r1
                int r0 = java.lang.Float.floatToRawIntBits(r0)
                long r0 = (long) r0
                long r4 = r4 << r8
                long r0 = r0 & r9
                long r0 = r0 | r4
                long r4 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInWindow(r2)
                long r0 = androidx.compose.ui.geometry.Offset.m2834minusMKHz9U(r0, r4)
                java.lang.Object r2 = r6.getValue()
                androidx.compose.ui.geometry.Offset r2 = (androidx.compose.ui.geometry.Offset) r2
                long r4 = r2.packedValue
                long r0 = androidx.compose.ui.geometry.Offset.m2834minusMKHz9U(r0, r4)
                androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m2828boximpl(r0)
                goto L60
            L5f:
                r0 = r3
            L60:
                if (r0 == 0) goto L81
                androidx.compose.foundation.lazy.grid.LazyGridState r1 = r11.$gridState
                long r4 = r0.packedValue
                androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r0 = r1.getLayoutInfo()
                java.util.List r0 = r0.getVisibleItemsInfo()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                androidx.compose.foundation.lazy.grid.LazyGridItemInfo r0 = com.android.systemui.communal.ui.compose.extensions.LazyGridStateExtKt.m5664firstItemAtOffsetUv8p0NA(r0, r4)
                if (r0 == 0) goto L81
                androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r0 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r0
                int r0 = r0.getIndex()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L82
            L81:
                r0 = r3
            L82:
                if (r0 == 0) goto L94
                androidx.compose.runtime.State r11 = r11.$communalContent$delegate
                java.lang.Object r11 = r11.getValue()
                java.util.List r11 = (java.util.List) r11
                int r0 = r0.intValue()
                java.lang.String r3 = com.android.systemui.communal.ui.compose.CommunalHubKt.access$keyAtIndexIfEditable(r0, r11)
            L94:
                if (r3 == 0) goto L9c
                r12.onLongClick()
                r12.setSelectedKey(r3)
            L9c:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$CommunalHub$6$1.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
        MutableState mutableState = this.$gridCoordinates$delegate;
        LayoutDirection layoutDirection = this.$layoutDirection;
        int i = this.$screenWidth;
        MutableState mutableState2 = this.$contentOffset$delegate;
        LazyGridState lazyGridState = this.$gridState;
        State state = this.$communalContent$delegate;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$viewModel = baseCommunalViewModel;
        anonymousClass1.$gridCoordinates$delegate = mutableState;
        anonymousClass1.$layoutDirection = layoutDirection;
        anonymousClass1.$screenWidth = i;
        anonymousClass1.$contentOffset$delegate = mutableState2;
        anonymousClass1.$gridState = lazyGridState;
        anonymousClass1.$communalContent$delegate = state;
        VarHandle.storeStoreFence();
        Object objDetectLongPressGesture = PointerInputScopeExtKt.detectLongPressGesture(pointerInputScope, PointerEventPass.Initial, anonymousClass1, continuation);
        return objDetectLongPressGesture == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectLongPressGesture : Unit.INSTANCE;
    }
}
