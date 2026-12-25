package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.SceneTransitionsBuilderImpl;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.CommunalTransitionKeys;
import com.android.systemui.keyguard.domain.interactor.FromAodTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.FromGlanceableHubTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import com.android.systemui.scene.ui.composable.SceneContainerTransitions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CommunalContainerKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final int i = 1;
        int i2 = 6;
        final int i3 = 0;
        switch (this.$r8$classId) {
            case 0:
                SemanticsPropertiesKt.disabled((SemanticsPropertyReceiver) obj);
                break;
            case 1:
                SceneTransitionsBuilder sceneTransitionsBuilder = (SceneTransitionsBuilder) obj;
                SceneKey sceneKey = CommunalScenes.Communal;
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKey, (62 & 2) != 0 ? null : null, (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(3));
                CommunalTransitionKeys communalTransitionKeys = CommunalTransitionKeys.INSTANCE;
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKey, (62 & 2) != 0 ? null : communalTransitionKeys.getFromOccluded(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(4));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKey, (62 & 2) != 0 ? null : communalTransitionKeys.getFromAod(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(i2));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKey, (62 & 2) != 0 ? null : communalTransitionKeys.getSwipe(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(7));
                SceneKey sceneKey2 = CommunalScenes.Blank;
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKey2, (62 & 2) != 0 ? null : null, (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(8));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKey2, (62 & 2) != 0 ? null : communalTransitionKeys.getSwipeUp(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(9));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKey2, (62 & 2) != 0 ? null : communalTransitionKeys.getSwipeInLandscape(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(10));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKey2, (62 & 2) != 0 ? null : communalTransitionKeys.getSwipe(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(11));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKey2, (62 & 2) != 0 ? null : communalTransitionKeys.getToEditMode(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(12));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(sceneKey, (62 & 2) != 0 ? null : communalTransitionKeys.getFromEditMode(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(13));
                break;
            case 2:
                SceneTransitionsBuilder sceneTransitionsBuilder2 = (SceneTransitionsBuilder) obj;
                SceneKey sceneKey3 = CommunalScenes.Communal;
                CommunalTransitionKeys communalTransitionKeys2 = CommunalTransitionKeys.INSTANCE;
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).to(sceneKey3, (62 & 2) != 0 ? null : communalTransitionKeys2.getSimpleFade(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(14));
                SceneKey sceneKey4 = CommunalScenes.Blank;
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).to(sceneKey4, (62 & 2) != 0 ? null : communalTransitionKeys2.getSimpleFade(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(15));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).to(sceneKey3, (62 & 2) != 0 ? null : null, (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(16));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).to(sceneKey4, (62 & 2) != 0 ? null : null, (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(17));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).to(sceneKey4, (62 & 2) != 0 ? null : communalTransitionKeys2.getToEditMode(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(18));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).to(sceneKey3, (62 & 2) != 0 ? null : communalTransitionKeys2.getFromEditMode(), (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(19));
                break;
            case 3:
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
                transitionBuilder.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
                transitionBuilder.fade(AllElements.INSTANCE);
                break;
            case 4:
                TransitionBuilder transitionBuilder2 = (TransitionBuilder) obj;
                transitionBuilder2.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
                TransitionBuilder.timestampRange$default(transitionBuilder2, 250, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(26), 6);
                break;
            case 5:
                break;
            case 6:
                TransitionBuilder transitionBuilder3 = (TransitionBuilder) obj;
                transitionBuilder3.setSpec(AnimationSpecKt.tween$default(Duration.m11102toIntimpl(FromAodTransitionInteractor.Companion.m5968getTO_GLANCEABLE_HUB_DURATIONUwyO8pc(), DurationUnit.MILLISECONDS), 0, null, 6));
                TransitionBuilder.timestampRange$default(transitionBuilder3, 167, null, null, new Function1() { // from class: com.android.systemui.communal.ui.compose.CommunalContainerKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj2;
                        switch (i3) {
                            case 0:
                                propertyTransformationBuilder.fade(AllElements.INSTANCE);
                                break;
                            default:
                                propertyTransformationBuilder.fade(Communal$Elements.INSTANCE.getScrim());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 6);
                break;
            case 7:
                TransitionBuilder transitionBuilder4 = (TransitionBuilder) obj;
                transitionBuilder4.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
                transitionBuilder4.translate(Communal$Elements.INSTANCE.getGrid(), Edge.End, true);
                transitionBuilder4.setDistance(CommunalContainerKt$sceneTransitionsV2$1$4$1.INSTANCE);
                TransitionBuilder.timestampRange$default(transitionBuilder4, 167, 334, null, new CommunalContainerKt$$ExternalSyntheticLambda0(21), 4);
                break;
            case 8:
                TransitionBuilder transitionBuilder5 = (TransitionBuilder) obj;
                transitionBuilder5.setSpec(AnimationSpecKt.tween$default(Duration.m11102toIntimpl(FromPrimaryBouncerTransitionInteractor.Companion.m6013getTO_GONE_DURATIONUwyO8pc(), DurationUnit.MILLISECONDS), 0, null, 6));
                transitionBuilder5.fade(AllElements.INSTANCE);
                break;
            case 9:
                TransitionBuilder transitionBuilder6 = (TransitionBuilder) obj;
                transitionBuilder6.setSpec(AnimationSpecKt.tween$default(Duration.m11102toIntimpl(FromGlanceableHubTransitionInteractor.Companion.m5987getTO_LOCKSCREEN_DURATIONUwyO8pc(), DurationUnit.MILLISECONDS), 0, null, 6));
                transitionBuilder6.fade(AllElements.INSTANCE);
                break;
            case 10:
                TransitionBuilder transitionBuilder7 = (TransitionBuilder) obj;
                transitionBuilder7.setSpec(AnimationSpecKt.tween$default(Duration.m11102toIntimpl(FromGlanceableHubTransitionInteractor.Companion.m5987getTO_LOCKSCREEN_DURATIONUwyO8pc(), DurationUnit.MILLISECONDS), 0, null, 6));
                transitionBuilder7.translate(Communal$Elements.INSTANCE.getGrid(), Edge.End, true);
                TransitionBuilder.timestampRange$default(transitionBuilder7, null, 167, null, new CommunalContainerKt$$ExternalSyntheticLambda0(22), 5);
                TransitionBuilder.timestampRange$default(transitionBuilder7, 167, 500, null, new CommunalContainerKt$$ExternalSyntheticLambda0(23), 4);
                break;
            case 11:
                TransitionBuilder transitionBuilder8 = (TransitionBuilder) obj;
                transitionBuilder8.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
                transitionBuilder8.translate(Communal$Elements.INSTANCE.getGrid(), Edge.End, true);
                break;
            case 12:
                TransitionBuilder transitionBuilder9 = (TransitionBuilder) obj;
                transitionBuilder9.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
                transitionBuilder9.fade(AllElements.INSTANCE);
                break;
            case 13:
                TransitionBuilder transitionBuilder10 = (TransitionBuilder) obj;
                transitionBuilder10.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
                transitionBuilder10.fade(AllElements.INSTANCE);
                break;
            case 14:
                TransitionBuilder transitionBuilder11 = (TransitionBuilder) obj;
                transitionBuilder11.setSpec(AnimationSpecKt.tween$default(250, 0, null, 6));
                transitionBuilder11.fade(AllElements.INSTANCE);
                break;
            case 15:
                TransitionBuilder transitionBuilder12 = (TransitionBuilder) obj;
                transitionBuilder12.setSpec(AnimationSpecKt.tween$default(Duration.m11102toIntimpl(FromPrimaryBouncerTransitionInteractor.Companion.m6013getTO_GONE_DURATIONUwyO8pc(), DurationUnit.MILLISECONDS), 0, null, 6));
                transitionBuilder12.fade(AllElements.INSTANCE);
                break;
            case 16:
                TransitionBuilder transitionBuilder13 = (TransitionBuilder) obj;
                transitionBuilder13.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
                transitionBuilder13.translate(Communal$Elements.INSTANCE.getGrid(), Edge.End, true);
                TransitionBuilder.timestampRange$default(transitionBuilder13, 167, 334, null, new CommunalContainerKt$$ExternalSyntheticLambda0(20), 4);
                break;
            case 17:
                TransitionBuilder transitionBuilder14 = (TransitionBuilder) obj;
                transitionBuilder14.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
                transitionBuilder14.translate(Communal$Elements.INSTANCE.getGrid(), Edge.End, true);
                TransitionBuilder.timestampRange$default(transitionBuilder14, null, 167, null, new CommunalContainerKt$$ExternalSyntheticLambda0(28), 5);
                TransitionBuilder.timestampRange$default(transitionBuilder14, 167, 334, null, new Function1() { // from class: com.android.systemui.communal.ui.compose.CommunalContainerKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj2;
                        switch (i) {
                            case 0:
                                propertyTransformationBuilder.fade(AllElements.INSTANCE);
                                break;
                            default:
                                propertyTransformationBuilder.fade(Communal$Elements.INSTANCE.getScrim());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 4);
                break;
            case 18:
                TransitionBuilder transitionBuilder15 = (TransitionBuilder) obj;
                transitionBuilder15.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
                TransitionBuilder.timestampRange$default(transitionBuilder15, null, 250, null, new CommunalContainerKt$$ExternalSyntheticLambda0(27), 5);
                transitionBuilder15.fade(Communal$Elements.INSTANCE.getScrim());
                break;
            case 19:
                TransitionBuilder transitionBuilder16 = (TransitionBuilder) obj;
                transitionBuilder16.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
                PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder16, Communal$Elements.INSTANCE.getGrid(), 0.0f, Dimensions.Companion.m5633getSlideOffsetYD9Ej5fM(), 2);
                TransitionBuilder.timestampRange$default(transitionBuilder16, null, 167, null, new CommunalContainerKt$$ExternalSyntheticLambda0(24), 5);
                TransitionBuilder.timestampRange$default(transitionBuilder16, 167, 334, null, new CommunalContainerKt$$ExternalSyntheticLambda0(25), 4);
                break;
            case 20:
                ((PropertyTransformationBuilder) obj).fade(AllElements.INSTANCE);
                break;
            case 21:
                ((PropertyTransformationBuilder) obj).fade(Communal$Elements.INSTANCE.getStatusBar());
                break;
            case 22:
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                Communal$Elements communal$Elements = Communal$Elements.INSTANCE;
                propertyTransformationBuilder.fade(communal$Elements.getGrid());
                propertyTransformationBuilder.fade(communal$Elements.getIndicationArea());
                propertyTransformationBuilder.fade(communal$Elements.getLockIcon());
                propertyTransformationBuilder.fade(communal$Elements.getStatusBar());
                break;
            case 23:
                ((PropertyTransformationBuilder) obj).fade(Communal$Elements.INSTANCE.getScrim());
                break;
            case 24:
                PropertyTransformationBuilder propertyTransformationBuilder2 = (PropertyTransformationBuilder) obj;
                Communal$Elements communal$Elements2 = Communal$Elements.INSTANCE;
                propertyTransformationBuilder2.fade(communal$Elements2.getIndicationArea());
                propertyTransformationBuilder2.fade(communal$Elements2.getLockIcon());
                propertyTransformationBuilder2.fade(communal$Elements2.getScrim());
                break;
            case 25:
                ((PropertyTransformationBuilder) obj).fade(Communal$Elements.INSTANCE.getGrid());
                break;
            case 26:
                ((PropertyTransformationBuilder) obj).fade(AllElements.INSTANCE);
                break;
            case 27:
                PropertyTransformationBuilder propertyTransformationBuilder3 = (PropertyTransformationBuilder) obj;
                Communal$Elements communal$Elements3 = Communal$Elements.INSTANCE;
                propertyTransformationBuilder3.fade(communal$Elements3.getGrid());
                propertyTransformationBuilder3.fade(communal$Elements3.getIndicationArea());
                propertyTransformationBuilder3.fade(communal$Elements3.getLockIcon());
                break;
            default:
                PropertyTransformationBuilder propertyTransformationBuilder4 = (PropertyTransformationBuilder) obj;
                Communal$Elements communal$Elements4 = Communal$Elements.INSTANCE;
                propertyTransformationBuilder4.fade(communal$Elements4.getGrid());
                propertyTransformationBuilder4.fade(communal$Elements4.getIndicationArea());
                propertyTransformationBuilder4.fade(communal$Elements4.getLockIcon());
                break;
        }
        return Unit.INSTANCE;
    }
}
