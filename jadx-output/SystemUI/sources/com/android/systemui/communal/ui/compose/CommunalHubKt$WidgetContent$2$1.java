package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$WidgetContent$2$1 implements PointerInputEventHandler {
    public /* synthetic */ boolean $isSelected;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget $model;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ boolean $isSelected;
        public /* synthetic */ CommunalContentModel.WidgetContent.Widget $model;
        public /* synthetic */ BaseCommunalViewModel $viewModel;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            long j = ((Offset) obj).packedValue;
            boolean z = this.$isSelected;
            BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
            if (z) {
                baseCommunalViewModel.setSelectedKey(null);
            } else {
                baseCommunalViewModel.setSelectedKey(this.$model.getKey());
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        boolean z = this.$isSelected;
        BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
        CommunalContentModel.WidgetContent.Widget widget = this.$model;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$isSelected = z;
        anonymousClass1.$viewModel = baseCommunalViewModel;
        anonymousClass1.$model = widget;
        VarHandle.storeStoreFence();
        Object objObserveTaps$default = PointerInputScopeExtKt.observeTaps$default(pointerInputScope, anonymousClass1, continuation, 3);
        return objObserveTaps$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objObserveTaps$default : Unit.INSTANCE;
    }
}
