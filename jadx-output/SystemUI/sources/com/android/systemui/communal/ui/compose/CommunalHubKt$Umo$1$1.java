package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$Umo$1$1 implements Function1 {
    public /* synthetic */ String $showNextActionLabel;
    public /* synthetic */ String $showPreviousActionLabel;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$Umo$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BaseCommunalViewModel $viewModel;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    this.$viewModel.onShowNextMedia();
                    break;
                case 1:
                    BaseCommunalViewModel.changeScene$default(this.$viewModel, CommunalScenes.Blank, "closed by accessibility", null, 12);
                    break;
                case 2:
                    BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
                    baseCommunalViewModel.setSelectedKey(null);
                    baseCommunalViewModel.onOpenWidgetEditor(false);
                    break;
                case 3:
                    this.$viewModel.onShowPreviousMedia();
                    break;
                default:
                    this.$viewModel.setSelectedKey(null);
                    break;
            }
            return Boolean.TRUE;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.$showNextActionLabel;
        BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$viewModel = baseCommunalViewModel;
        VarHandle.storeStoreFence();
        CustomAccessibilityAction customAccessibilityAction = new CustomAccessibilityAction(str, anonymousClass1);
        String str2 = this.$showPreviousActionLabel;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(3);
        anonymousClass12.$viewModel = baseCommunalViewModel;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setCustomActions((SemanticsPropertyReceiver) obj, CollectionsKt__CollectionsKt.listOf((Object[]) new CustomAccessibilityAction[]{customAccessibilityAction, new CustomAccessibilityAction(str2, anonymousClass12)}));
        return Unit.INSTANCE;
    }
}
