package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.compose.CommunalHubKt$Umo$1$1;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel;
import com.android.systemui.communal.ui.viewmodel.ResizeHandle;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$WidgetContent$5$1 implements Function1 {
    public /* synthetic */ String $accessibilityLabel;
    public /* synthetic */ String $clickActionLabel;
    public /* synthetic */ ContentListState $contentListState;
    public /* synthetic */ CoroutineScope $coroutineScope;
    public /* synthetic */ String $expandWidgetLabel;
    public /* synthetic */ int $index;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget $model;
    public /* synthetic */ String $placeWidgetActionLabel;
    public /* synthetic */ String $removeWidgetActionLabel;
    public /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;
    public /* synthetic */ boolean $selected;
    public /* synthetic */ Integer $selectedIndex;
    public /* synthetic */ String $shrinkWidgetLabel;
    public /* synthetic */ String $unselectWidgetActionLabel;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$5$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ CoroutineScope $coroutineScope;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$5$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C01611 extends SuspendLambda implements Function2 {
            final /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01611(ResizeableItemFrameViewModel resizeableItemFrameViewModel, Continuation continuation) {
                super(2, continuation);
                this.$resizeableItemFrameViewModel = resizeableItemFrameViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01611(this.$resizeableItemFrameViewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01611) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.$resizeableItemFrameViewModel;
                resizeableItemFrameViewModel.getClass();
                ResizeHandle resizeHandle = ResizeHandle.TOP;
                if (resizeableItemFrameViewModel.canShrink(resizeHandle)) {
                    resizeableItemFrameViewModel.shrink(resizeHandle);
                } else {
                    ResizeHandle resizeHandle2 = ResizeHandle.BOTTOM;
                    if (resizeableItemFrameViewModel.canShrink(resizeHandle2)) {
                        resizeableItemFrameViewModel.shrink(resizeHandle2);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    BuildersKt.launch$default(this.$coroutineScope, null, null, new C01611(this.$resizeableItemFrameViewModel, null), 3);
                    break;
                default:
                    BuildersKt.launch$default(this.$coroutineScope, null, null, new CommunalHubKt$WidgetContent$5$1$2$1(this.$resizeableItemFrameViewModel, null), 3);
                    break;
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$5$1$3, reason: invalid class name */
    public final class AnonymousClass3 implements Function0 {
        public /* synthetic */ ContentListState $contentListState;
        public /* synthetic */ int $index;
        public /* synthetic */ Integer $selectedIndex;
        public /* synthetic */ BaseCommunalViewModel $viewModel;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ContentListState contentListState = this.$contentListState;
            Integer num = this.$selectedIndex;
            num.getClass();
            contentListState.onMove(num.intValue(), this.$index);
            contentListState.onSaveList(null, null, null);
            this.$viewModel.setSelectedKey(null);
            return Boolean.TRUE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$5$1$4, reason: invalid class name */
    public final class AnonymousClass4 implements Function0 {
        public /* synthetic */ CommunalContentModel $model;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BaseCommunalViewModel $viewModel;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    this.$viewModel.setSelectedKey(((CommunalContentModel.WidgetContent.Widget) this.$model).getKey());
                    return Boolean.TRUE;
                default:
                    CommunalContentModel communalContentModel = this.$model;
                    CommunalContentModel.WidgetContent.Widget widget = communalContentModel instanceof CommunalContentModel.WidgetContent.Widget ? (CommunalContentModel.WidgetContent.Widget) communalContentModel : null;
                    return ((CommunalEditModeViewModel) this.$viewModel).getResizeableItemFrameViewModelFactory().create(widget != null ? widget.getComponentName() : null);
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        Integer num = this.$selectedIndex;
        CoroutineScope coroutineScope = this.$coroutineScope;
        BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
        String str = this.$clickActionLabel;
        SemanticsPropertiesKt.onClick(semanticsPropertyReceiver, str, null);
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, this.$accessibilityLabel);
        String str2 = this.$removeWidgetActionLabel;
        ContentListState contentListState = this.$contentListState;
        int i = this.$index;
        int i2 = 0;
        CommunalHubKt$WidgetContent$5$1$deleteAction$1 communalHubKt$WidgetContent$5$1$deleteAction$1 = new CommunalHubKt$WidgetContent$5$1$deleteAction$1(0);
        communalHubKt$WidgetContent$5$1$deleteAction$1.$contentListState = contentListState;
        communalHubKt$WidgetContent$5$1$deleteAction$1.$index = i;
        VarHandle.storeStoreFence();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CustomAccessibilityAction(str2, communalHubKt$WidgetContent$5$1$deleteAction$1));
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.$resizeableItemFrameViewModel;
        if (resizeableItemFrameViewModel != null && (resizeableItemFrameViewModel.canShrink(ResizeHandle.TOP) || resizeableItemFrameViewModel.canShrink(ResizeHandle.BOTTOM))) {
            String str3 = this.$shrinkWidgetLabel;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
            anonymousClass1.$coroutineScope = coroutineScope;
            anonymousClass1.$resizeableItemFrameViewModel = resizeableItemFrameViewModel;
            VarHandle.storeStoreFence();
            listMutableListOf.add(new CustomAccessibilityAction(str3, anonymousClass1));
        }
        if (resizeableItemFrameViewModel != null && (resizeableItemFrameViewModel.canExpand(ResizeHandle.BOTTOM) || resizeableItemFrameViewModel.canExpand(ResizeHandle.TOP))) {
            String str4 = this.$expandWidgetLabel;
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.$coroutineScope = coroutineScope;
            anonymousClass12.$resizeableItemFrameViewModel = resizeableItemFrameViewModel;
            VarHandle.storeStoreFence();
            listMutableListOf.add(new CustomAccessibilityAction(str4, anonymousClass12));
        }
        if (num != null && num.intValue() != i) {
            String str5 = this.$placeWidgetActionLabel;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.$contentListState = contentListState;
            anonymousClass3.$selectedIndex = num;
            anonymousClass3.$index = i;
            anonymousClass3.$viewModel = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            listMutableListOf.add(new CustomAccessibilityAction(str5, anonymousClass3));
        }
        if (this.$selected) {
            String str6 = this.$unselectWidgetActionLabel;
            CommunalHubKt$Umo$1$1.AnonymousClass1 anonymousClass13 = new CommunalHubKt$Umo$1$1.AnonymousClass1(4);
            anonymousClass13.$viewModel = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            listMutableListOf.add(new CustomAccessibilityAction(str6, anonymousClass13));
        } else {
            CommunalContentModel.WidgetContent.Widget widget = this.$model;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(i2);
            anonymousClass4.$viewModel = baseCommunalViewModel;
            anonymousClass4.$model = widget;
            VarHandle.storeStoreFence();
            listMutableListOf.add(new CustomAccessibilityAction(str, anonymousClass4));
        }
        SemanticsPropertiesKt.setCustomActions(semanticsPropertyReceiver, listMutableListOf);
        return Unit.INSTANCE;
    }
}
