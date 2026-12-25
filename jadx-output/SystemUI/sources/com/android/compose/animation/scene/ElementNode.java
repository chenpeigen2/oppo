package com.android.compose.animation.scene;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.layout.ApproachIntrinsicMeasureScope;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.TraversableNode;
import com.android.compose.animation.scene.Element;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.debug.StlDebugConfig;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ElementNode extends Modifier.Node implements DrawModifierNode, ApproachLayoutModifierNode, TraversableNode {
    public static final Companion Companion = new Companion();
    private static final Object ElementTraverseKey = new Object();
    private Element _element;
    private Content content;
    private List<? extends List<? extends TransitionState>> currentTransitionStates;
    private ElementKey key;
    private SceneTransitionLayoutImpl layoutImpl;
    private final Object traverseKey = ElementTraverseKey;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final void access$maybePruneMaps(Companion companion, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Element element, Element.State state) {
            companion.getClass();
            List<ContentKey> contents = state.getContents();
            int size = contents.size();
            for (int i = 0; i < size; i++) {
                ContentKey contentKey = contents.get(i);
                if (state.getNodes().isEmpty() && Intrinsics.areEqual(element.getStateByContent().get(contentKey), state)) {
                    element.getStateByContent().remove(contentKey);
                    if (element.getStateByContent().isEmpty() && Intrinsics.areEqual(sceneTransitionLayoutImpl.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(element.getKey()), element)) {
                        sceneTransitionLayoutImpl.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().remove(element.getKey());
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:223:0x047f, code lost:
    
        if (r4 != false) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0619 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0138 A[PHI: r13 r20 r21
  0x0138: PHI (r13v6 androidx.compose.ui.geometry.Offset) = 
  (r13v3 androidx.compose.ui.geometry.Offset)
  (r13v3 androidx.compose.ui.geometry.Offset)
  (r13v5 androidx.compose.ui.geometry.Offset)
  (r13v7 androidx.compose.ui.geometry.Offset)
  (r13v7 androidx.compose.ui.geometry.Offset)
 binds: [B:119:0x02ac, B:147:0x0324, B:74:0x01c4, B:41:0x0136, B:71:0x01b8] A[DONT_GENERATE, DONT_INLINE]
  0x0138: PHI (r20v5 androidx.compose.ui.geometry.Offset$Companion) = 
  (r20v0 androidx.compose.ui.geometry.Offset$Companion)
  (r20v0 androidx.compose.ui.geometry.Offset$Companion)
  (r20v2 androidx.compose.ui.geometry.Offset$Companion)
  (r20v6 androidx.compose.ui.geometry.Offset$Companion)
  (r20v6 androidx.compose.ui.geometry.Offset$Companion)
 binds: [B:119:0x02ac, B:147:0x0324, B:74:0x01c4, B:41:0x0136, B:71:0x01b8] A[DONT_GENERATE, DONT_INLINE]
  0x0138: PHI (r21v5 long) = (r21v0 long), (r21v0 long), (r21v2 long), (r21v6 long), (r21v6 long) binds: [B:119:0x02ac, B:147:0x0324, B:74:0x01c4, B:41:0x0136, B:71:0x01b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0150 A[PHI: r10 r12 r20 r21
  0x0150: PHI (r10v11 com.android.compose.animation.scene.content.state.TransitionState$Transition) = 
  (r10v8 com.android.compose.animation.scene.content.state.TransitionState$Transition)
  (r10v8 com.android.compose.animation.scene.content.state.TransitionState$Transition)
  (r10v1 com.android.compose.animation.scene.content.state.TransitionState$Transition)
  (r10v1 com.android.compose.animation.scene.content.state.TransitionState$Transition)
  (r10v1 com.android.compose.animation.scene.content.state.TransitionState$Transition)
  (r10v1 com.android.compose.animation.scene.content.state.TransitionState$Transition)
 binds: [B:223:0x047f, B:218:0x0472, B:122:0x02b8, B:127:0x02c3, B:44:0x0143, B:49:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r12v22 androidx.compose.ui.geometry.Offset) = 
  (r12v35 androidx.compose.ui.geometry.Offset)
  (r12v36 androidx.compose.ui.geometry.Offset)
  (r12v37 androidx.compose.ui.geometry.Offset)
  (r12v38 androidx.compose.ui.geometry.Offset)
  (r12v39 androidx.compose.ui.geometry.Offset)
  (r12v40 androidx.compose.ui.geometry.Offset)
 binds: [B:223:0x047f, B:218:0x0472, B:122:0x02b8, B:127:0x02c3, B:44:0x0143, B:49:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r20v1 androidx.compose.ui.geometry.Offset$Companion) = 
  (r20v0 androidx.compose.ui.geometry.Offset$Companion)
  (r20v0 androidx.compose.ui.geometry.Offset$Companion)
  (r20v0 androidx.compose.ui.geometry.Offset$Companion)
  (r20v0 androidx.compose.ui.geometry.Offset$Companion)
  (r20v6 androidx.compose.ui.geometry.Offset$Companion)
  (r20v6 androidx.compose.ui.geometry.Offset$Companion)
 binds: [B:223:0x047f, B:218:0x0472, B:122:0x02b8, B:127:0x02c3, B:44:0x0143, B:49:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r21v1 long) = (r21v0 long), (r21v0 long), (r21v0 long), (r21v0 long), (r21v6 long), (r21v6 long) binds: [B:223:0x047f, B:218:0x0472, B:122:0x02b8, B:127:0x02c3, B:44:0x0143, B:49:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    /* renamed from: $r8$lambda$G1zFhgqERjLdZyQcTwsoZ-yg0W4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m4893$r8$lambda$G1zFhgqERjLdZyQcTwsoZyg0W4(com.android.compose.animation.scene.ElementNode r23, com.android.compose.animation.scene.content.state.TransitionState r24, androidx.compose.ui.layout.Placeable r25, androidx.compose.ui.layout.Placeable.PlacementScope r26) {
        /*
            Method dump skipped, instructions count: 1879
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.ElementNode.m4893$r8$lambda$G1zFhgqERjLdZyQcTwsoZyg0W4(com.android.compose.animation.scene.ElementNode, com.android.compose.animation.scene.content.state.TransitionState, androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.Placeable$PlacementScope):kotlin.Unit");
    }

    public static Unit $r8$lambda$NSKdvf2eod_oOufySaJdyJoOBZc(ElementNode elementNode, GraphicsLayerScope graphicsLayerScope) {
        if (elementNode._element == null) {
            StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
            return Unit.INSTANCE;
        }
        TransitionState transitionStateElementState = ElementKt.elementState(elementNode.layoutImpl, elementNode.getElement(), elementNode.currentTransitionStates);
        if (transitionStateElementState == null || !ElementKt.shouldPlaceElement(elementNode.layoutImpl, elementNode.content.getKey(), elementNode.getElement(), transitionStateElementState)) {
            StlDebugConfig stlDebugConfig2 = StlDebugConfig.INSTANCE;
            return Unit.INSTANCE;
        }
        TransitionState.Transition transition = transitionStateElementState instanceof TransitionState.Transition ? (TransitionState.Transition) transitionStateElementState : null;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
        reusableGraphicsLayerScope.setAlpha(ElementKt.elementAlpha(elementNode.layoutImpl, elementNode.getElement(), transition, elementNode.getStateInContent()));
        reusableGraphicsLayerScope.mo3075setCompositingStrategyaDBOjCE(CompositingStrategy.Companion.m3052getModulateAlphaNrFUSI());
        Scale scale = ElementKt.getScale(elementNode.layoutImpl, elementNode.getElement(), transition, elementNode.getStateInContent());
        reusableGraphicsLayerScope.setScaleX(scale.getScaleX());
        reusableGraphicsLayerScope.setScaleY(scale.getScaleY());
        reusableGraphicsLayerScope.mo3077setTransformOrigin__ExYCQ(Offset.m2831equalsimpl0(scale.m4902getPivotF1C5BW0(), Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? TransformOrigin.Companion.m3184getCenterSzJe1aQ() : TransformOriginKt.TransformOrigin(Float.intBitsToFloat((int) (scale.m4902getPivotF1C5BW0() >> 32)), Float.intBitsToFloat((int) (scale.m4902getPivotF1C5BW0() & 4294967295L))));
        StlDebugConfig stlDebugConfig3 = StlDebugConfig.INSTANCE;
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$QmWEXqXA8iYnleH6wQkShOUTaFw(ElementNode elementNode, Placeable placeable, Placeable.PlacementScope placementScope) {
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        if (coordinates != null) {
            elementNode.getStateInContent().m4884setLastOffsetk4lQ0M(elementNode.layoutImpl.getLookaheadScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getLookaheadScopeCoordinates(placementScope).mo3829localPositionOfR5De75A(coordinates, Offset.Companion.m2843getZeroF1C5BW0()));
        }
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
        placementScope.place(placeable, 0, 0, 0.0f);
        return Unit.INSTANCE;
    }

    public static void $r8$lambda$SE0KAj8mmJRbiTpqq4D5klPgT_Y(TraversableNode traversableNode) {
        ElementNode elementNode = (ElementNode) traversableNode;
        if (elementNode._element != null) {
            Element.State stateInContent = elementNode.getStateInContent();
            stateInContent.m4884setLastOffsetk4lQ0M(Offset.Companion.m2842getUnspecifiedF1C5BW0());
            stateInContent.setLastScale(Scale.Companion.getUnspecified());
            stateInContent.setLastAlpha(Element.Companion.getAlphaUnspecified());
            elementNode.content.getKey();
            StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
        }
        TraversableNode.Companion.TraverseDescendantsAction traverseDescendantsAction = TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
    }

    /* renamed from: $r8$lambda$nEUW64clualU-aB43m_OyOOFtHM, reason: not valid java name */
    public static Unit m4894$r8$lambda$nEUW64clualUaB43m_OyOOFtHM(ElementNode elementNode, Placeable placeable, Placeable.PlacementScope placementScope) {
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        if (coordinates != null) {
            LookaheadScope lookaheadScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = elementNode.layoutImpl.getLookaheadScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
            elementNode.getStateInContent().m4890setTargetOffsetk4lQ0M(lookaheadScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.mo69localLookaheadPositionOfauaQtc(lookaheadScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.getLookaheadScopeCoordinates(placementScope), coordinates, Offset.Companion.m2843getZeroF1C5BW0(), true));
        }
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
        placementScope.place(placeable, 0, 0, 0.0f);
        return Unit.INSTANCE;
    }

    public ElementNode(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, List<? extends List<? extends TransitionState>> list, Content content, ElementKey elementKey) {
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.currentTransitionStates = list;
        this.content = content;
        this.key = elementKey;
    }

    private final Element getElement() {
        Element element = this._element;
        element.getClass();
        return element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Element.State getStateInContent() {
        return (Element.State) MapsKt__MapsKt.getValue(getElement().getStateByContent(), this.content.getKey());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0766  */
    /* JADX WARN: Type inference failed for: r2v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v52, types: [com.android.compose.animation.scene.OverlayKey] */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r5v23, types: [com.android.compose.animation.scene.SceneTransitionLayoutImpl] */
    /* JADX WARN: Type inference failed for: r5v27, types: [com.android.compose.animation.scene.content.state.TransitionState] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v36, types: [com.android.compose.animation.scene.content.state.TransitionState$Transition] */
    /* JADX WARN: Type inference failed for: r5v38 */
    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: approachMeasure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.ui.layout.MeasureResult mo67approachMeasure3p2s80s(androidx.compose.ui.layout.ApproachMeasureScope r25, androidx.compose.ui.layout.Measurable r26, long r27) {
        /*
            Method dump skipped, instructions count: 2107
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.ElementNode.mo67approachMeasure3p2s80s(androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, long):androidx.compose.ui.layout.MeasureResult");
    }

    public final void assignState(ContentKey contentKey, ContentKey contentKey2) {
        Element.State state = (Element.State) getElement().getStateByContent().get(contentKey2);
        if (state != null) {
            getElement().getStateByContent().put(contentKey, state);
        } else {
            getElement().getStateByContent().remove(contentKey);
        }
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        getElement().setWasDrawnInAnyContent(true);
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    public final boolean isAnyStateTransitioning() {
        if (SceneTransitionLayoutState.isTransitioning$default(this.layoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), null, 3)) {
            return true;
        }
        List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = this.layoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        int size = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
        for (int i = 0; i < size; i++) {
            if (SceneTransitionLayoutState.isTransitioning$default(ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i).getLayoutImpl().getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), null, 3)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public final boolean mo68isMeasurementApproachInProgressozmzZPI(long j) {
        boolean zIsAnyStateTransitioning = isAnyStateTransitioning();
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
        return zIsAnyStateTransitioning;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public boolean isPlacementApproachInProgress(Placeable.PlacementScope placementScope, LayoutCoordinates layoutCoordinates) {
        boolean zIsAnyStateTransitioning = isAnyStateTransitioning();
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
        return zIsAnyStateTransitioning;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int maxApproachIntrinsicHeight(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxApproachIntrinsicHeight(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int maxApproachIntrinsicWidth(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxApproachIntrinsicWidth(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        if (!measureScope.isLookingAhead()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        getStateInContent().m4891setTargetSizeozmzZPI(ElementKt.size(placeableMo3825measureBRTryo0));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        ElementNode$$ExternalSyntheticLambda0 elementNode$$ExternalSyntheticLambda0 = new ElementNode$$ExternalSyntheticLambda0(0);
        elementNode$$ExternalSyntheticLambda0.f$0 = this;
        elementNode$$ExternalSyntheticLambda0.f$1 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, elementNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int minApproachIntrinsicHeight(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minApproachIntrinsicHeight(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int minApproachIntrinsicWidth(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minApproachIntrinsicWidth(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        updateElementAndContentValues();
        getStateInContent().getNodes().add(this);
        BuildersKt.launch$default(getCoroutineScope(), null, null, new ElementNode$addNodeToContentState$1(this, null), 3);
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
        getStateInContent().getNodes().remove(this);
        Companion.access$maybePruneMaps(Companion, this.layoutImpl, getElement(), getStateInContent());
        this._element = null;
    }

    public final void update(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, List<? extends List<? extends TransitionState>> list, Content content, ElementKey elementKey) {
        if (!Intrinsics.areEqual(sceneTransitionLayoutImpl, this.layoutImpl) || !Intrinsics.areEqual(content, this.content)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        }
        this.currentTransitionStates = list;
        getStateInContent().getNodes().remove(this);
        Element element = getElement();
        Element.State stateInContent = getStateInContent();
        this.key = elementKey;
        updateElementAndContentValues();
        getStateInContent().getNodes().add(this);
        BuildersKt.launch$default(getCoroutineScope(), null, null, new ElementNode$addNodeToContentState$1(this, null), 3);
        Companion.access$maybePruneMaps(Companion, sceneTransitionLayoutImpl, element, stateInContent);
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
    }

    public final void updateElementAndContentValues() {
        Element element = this.layoutImpl.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(this.key);
        if (element == null) {
            element = new Element(this.key);
            this.layoutImpl.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().put(this.key, element);
        }
        this._element = element;
        if (element.getStateByContent().containsKey(this.content.getKey())) {
            return;
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = this.layoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        int size = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
        for (int i = 0; i < size; i++) {
            listCreateListBuilder.add(ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i).getInContent());
        }
        listCreateListBuilder.add(this.content.getKey());
        Element.State state = new Element.State(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
        element.getStateByContent().put(this.content.getKey(), state);
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
        List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout2 = this.layoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        int size2 = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            element.getStateByContent().putIfAbsent(ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout2.get(i2).getInContent(), state);
            StlDebugConfig stlDebugConfig2 = StlDebugConfig.INSTANCE;
        }
    }
}
