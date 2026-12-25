package com.android.systemui.qs.composefragment;

import android.os.Trace;
import androidx.compose.runtime.State;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                String str = (String) this.f$0;
                Runnable runnable = (Runnable) this.f$1;
                int i = QSFragmentCompose.$r8$clinit;
                QSFragmentCompose$$ExternalSyntheticLambda11 qSFragmentCompose$$ExternalSyntheticLambda11 = new QSFragmentCompose$$ExternalSyntheticLambda11(2);
                qSFragmentCompose$$ExternalSyntheticLambda11.f$0 = runnable;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.setCustomActions((SemanticsPropertyReceiver) obj, CollectionsKt__CollectionsJVMKt.listOf(new CustomAccessibilityAction(str, qSFragmentCompose$$ExternalSyntheticLambda11)));
                return Unit.INSTANCE;
            case 1:
                QSFragmentCompose$CollapsableQuickSettingsSTL$nextCookie$1$1 qSFragmentCompose$CollapsableQuickSettingsSTL$nextCookie$1$1 = (QSFragmentCompose$CollapsableQuickSettingsSTL$nextCookie$1$1) this.f$0;
                Map map = (Map) this.f$1;
                TransitionState.Transition transition = (TransitionState.Transition) obj;
                int i2 = QSFragmentCompose.$r8$clinit;
                int value = qSFragmentCompose$CollapsableQuickSettingsSTL$nextCookie$1$1.getValue();
                qSFragmentCompose$CollapsableQuickSettingsSTL$nextCookie$1$1.setValue(value + 1);
                map.put(transition, Integer.valueOf(value));
                Trace.beginAsyncSection("CollapsableQuickSettingsSTL " + SceneKeys.INSTANCE.getDebugName(transition), value);
                return Unit.INSTANCE;
            case 2:
                QSFragmentCompose qSFragmentCompose = (QSFragmentCompose) this.f$0;
                Placeable placeable = (Placeable) this.f$1;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
                if (qSFragmentComposeViewModel == null) {
                    qSFragmentComposeViewModel = null;
                }
                if (qSFragmentComposeViewModel.isQsVisibleAndAnyShadeExpanded()) {
                    placementScope.place(placeable, 0, 0, 0.0f);
                }
                return Unit.INSTANCE;
            default:
                return QSFragmentCompose.$r8$lambda$pZZqPU13urIYtn7BCyGqS3oYpYs((QSFragmentCompose) this.f$0, (State) this.f$1, (LayoutCoordinates) obj);
        }
    }
}
