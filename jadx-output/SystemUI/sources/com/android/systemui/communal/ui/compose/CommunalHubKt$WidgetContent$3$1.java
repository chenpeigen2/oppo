package com.android.systemui.communal.ui.compose;

import android.content.Context;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.R;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.compose.CommunalHubKt$Umo$1$1;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$WidgetContent$3$1 implements PointerInputEventHandler {
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget $model;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$3$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ Object $model;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $viewModel;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    long j = ((Offset) obj).packedValue;
                    BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) this.$viewModel;
                    CommunalContentModel.WidgetContent.Widget widget = (CommunalContentModel.WidgetContent.Widget) this.$model;
                    baseCommunalViewModel.onTapWidget(widget.getComponentName(), widget.getRank());
                    return Unit.INSTANCE;
                case 1:
                    SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                    SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, ((Context) this.$model).getString(R.string.accessibility_content_description_for_communal_hub));
                    String string = ((Context) this.$model).getString(R.string.accessibility_action_label_close_communal_hub);
                    BaseCommunalViewModel baseCommunalViewModel2 = (BaseCommunalViewModel) this.$viewModel;
                    CommunalHubKt$Umo$1$1.AnonymousClass1 anonymousClass1 = new CommunalHubKt$Umo$1$1.AnonymousClass1(1);
                    anonymousClass1.$viewModel = baseCommunalViewModel2;
                    VarHandle.storeStoreFence();
                    CustomAccessibilityAction customAccessibilityAction = new CustomAccessibilityAction(string, anonymousClass1);
                    String string2 = ((Context) this.$model).getString(R.string.accessibility_action_label_edit_widgets);
                    CommunalHubKt$Umo$1$1.AnonymousClass1 anonymousClass12 = new CommunalHubKt$Umo$1$1.AnonymousClass1(2);
                    anonymousClass12.$viewModel = baseCommunalViewModel2;
                    VarHandle.storeStoreFence();
                    SemanticsPropertiesKt.setCustomActions(semanticsPropertyReceiver, CollectionsKt__CollectionsKt.listOf((Object[]) new CustomAccessibilityAction[]{customAccessibilityAction, new CustomAccessibilityAction(string2, anonymousClass12)}));
                    return Unit.INSTANCE;
                default:
                    int iIntValue = ((Number) obj).intValue();
                    return ((CommunalHubKt$$ExternalSyntheticLambda59) this.$viewModel).invoke(Integer.valueOf(iIntValue), ((List) this.$model).get(iIntValue));
            }
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
        CommunalContentModel.WidgetContent.Widget widget = this.$model;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$viewModel = baseCommunalViewModel;
        anonymousClass1.$model = widget;
        VarHandle.storeStoreFence();
        Object objObserveTaps$default = PointerInputScopeExtKt.observeTaps$default(pointerInputScope, anonymousClass1, continuation, 3);
        return objObserveTaps$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objObserveTaps$default : Unit.INSTANCE;
    }
}
