package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.spatial.RelativeLayoutBounds;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.SceneTransitionsBuilderImpl;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.qs.composefragment.ui.FromQuickQuickSettingsToQuickSettingsKt;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import com.android.systemui.scene.ui.composable.SceneContainerTransitions;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSFragmentCompose f$0;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = 1;
        QSFragmentCompose qSFragmentCompose = this.f$0;
        switch (i) {
            case 0:
                int i3 = QSFragmentCompose.$r8$clinit;
                long jPositionOnScreen = LayoutCoordinatesKt.positionOnScreen((LayoutCoordinates) obj);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jPositionOnScreen >> 32));
                float fMo3828getSizeYbymL2g = ((int) (r15.mo3828getSizeYbymL2g() >> 32)) + fIntBitsToFloat;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jPositionOnScreen & 4294967295L));
                float fMo3828getSizeYbymL2g2 = ((int) (r15.mo3828getSizeYbymL2g() & 4294967295L)) + fIntBitsToFloat2;
                QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
                (qSFragmentComposeViewModel != null ? qSFragmentComposeViewModel : null).applyNewQsScrollerBounds(fIntBitsToFloat, fIntBitsToFloat2, fMo3828getSizeYbymL2g, fMo3828getSizeYbymL2g2);
                return Unit.INSTANCE;
            case 1:
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
                int i4 = QSFragmentCompose.$r8$clinit;
                QSFragmentComposeViewModel qSFragmentComposeViewModel2 = qSFragmentCompose.viewModel;
                FromQuickQuickSettingsToQuickSettingsKt.quickQuickSettingsToQuickSettings(transitionBuilder, new QSFragmentCompose$CollapsableQuickSettingsSTL$sceneState$2$1$1$1(0, new QSFragmentCompose$CollapsableQuickSettingsSTL$sceneState$2$1$1$2(qSFragmentComposeViewModel2 == null ? null : qSFragmentComposeViewModel2, QSFragmentComposeViewModel.class, "animateTilesExpansion", "getAnimateTilesExpansion()Z", 0), KProperty0.class, "get", "get()Ljava/lang/Object;", 0));
                return Unit.INSTANCE;
            case 2:
                GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
                QSFragmentComposeViewModel qSFragmentComposeViewModel3 = qSFragmentCompose.viewModel;
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha((qSFragmentComposeViewModel3 != null ? qSFragmentComposeViewModel3 : null).getViewAlpha());
                return Unit.INSTANCE;
            case 3:
                SceneTransitionsBuilder sceneTransitionsBuilder = (SceneTransitionsBuilder) obj;
                int i5 = QSFragmentCompose.$r8$clinit;
                SceneKeys sceneKeys = SceneKeys.INSTANCE;
                SceneKey quickQuickSettings = sceneKeys.getQuickQuickSettings();
                SceneKey quickSettings = sceneKeys.getQuickSettings();
                QSFragmentCompose$$ExternalSyntheticLambda5 qSFragmentCompose$$ExternalSyntheticLambda5 = new QSFragmentCompose$$ExternalSyntheticLambda5(i2);
                qSFragmentCompose$$ExternalSyntheticLambda5.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, quickQuickSettings, quickSettings, null, null, null, null, qSFragmentCompose$$ExternalSyntheticLambda5, 124);
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKeys.getEditMode(), (62 & 2) != 0 ? null : null, (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new QSFragmentCompose$$ExternalSyntheticLambda34());
                return Unit.INSTANCE;
            case 4:
                SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
                int i6 = QSFragmentCompose.$r8$clinit;
                SceneKeys sceneKeys2 = SceneKeys.INSTANCE;
                SceneKey quickSettings2 = sceneKeys2.getQuickSettings();
                QSFragmentCompose$$ExternalSyntheticLambda2 qSFragmentCompose$$ExternalSyntheticLambda2 = new QSFragmentCompose$$ExternalSyntheticLambda2(i2);
                qSFragmentCompose$$ExternalSyntheticLambda2.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, quickSettings2, null, ComposableLambdaKt.composableLambdaInstance(1737675603, true, qSFragmentCompose$$ExternalSyntheticLambda2), 6);
                SceneKey quickQuickSettings2 = sceneKeys2.getQuickQuickSettings();
                QSFragmentCompose$$ExternalSyntheticLambda2 qSFragmentCompose$$ExternalSyntheticLambda22 = new QSFragmentCompose$$ExternalSyntheticLambda2(2);
                qSFragmentCompose$$ExternalSyntheticLambda22.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, quickQuickSettings2, null, ComposableLambdaKt.composableLambdaInstance(1306393226, true, qSFragmentCompose$$ExternalSyntheticLambda22), 6);
                SceneKey editMode = sceneKeys2.getEditMode();
                QSFragmentCompose$$ExternalSyntheticLambda2 qSFragmentCompose$$ExternalSyntheticLambda23 = new QSFragmentCompose$$ExternalSyntheticLambda2(4);
                qSFragmentCompose$$ExternalSyntheticLambda23.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, editMode, null, ComposableLambdaKt.composableLambdaInstance(-842007605, true, qSFragmentCompose$$ExternalSyntheticLambda23), 14);
                return Unit.INSTANCE;
            case 5:
                return QSFragmentCompose.$r8$lambda$iQFQjPqFibAQT7OoMT3BYdZmWAQ(qSFragmentCompose, (RelativeLayoutBounds) obj);
            case 6:
                QSFragmentComposeViewModel qSFragmentComposeViewModel4 = qSFragmentCompose.viewModel;
                return Integer.valueOf((qSFragmentComposeViewModel4 != null ? qSFragmentComposeViewModel4 : null).getQqsHeaderHeight());
            case 7:
                return QSFragmentCompose.m6403$r8$lambda$duYtCZ2Wu4UoJzHAtDGv5hgjsY(qSFragmentCompose);
            case 8:
                return Integer.valueOf(qSFragmentCompose.getBottomContentPadding());
            case 9:
                return IntOffset.m4547boximpl(Math.round((qSFragmentCompose.viewModel != null ? r14 : null).getQsScrollTranslationY()) & 4294967295L);
            default:
                IntSize intSize = (IntSize) obj;
                QSFragmentComposeViewModel qSFragmentComposeViewModel5 = qSFragmentCompose.viewModel;
                (qSFragmentComposeViewModel5 != null ? qSFragmentComposeViewModel5 : null).setQsScrollHeight((int) (intSize.packedValue & 4294967295L));
                return Unit.INSTANCE;
        }
    }
}
