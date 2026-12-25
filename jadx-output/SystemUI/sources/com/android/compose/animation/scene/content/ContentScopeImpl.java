package com.android.compose.animation.scene.content;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Ancestor;
import com.android.compose.animation.scene.AnimateSharedAsStateKt;
import com.android.compose.animation.scene.AnimatedState;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.Element;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementKt;
import com.android.compose.animation.scene.ElementStateScope;
import com.android.compose.animation.scene.ElementStateScopeImpl;
import com.android.compose.animation.scene.InternalContentScope;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.compose.animation.scene.MovableElementKt;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import com.android.compose.animation.scene.NestedSceneTransitionLayoutState;
import com.android.compose.animation.scene.Scale;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl;
import com.android.compose.animation.scene.SceneTransitionLayoutKt;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import com.android.compose.animation.scene.SharedValueType;
import com.android.compose.animation.scene.SwipeDetector;
import com.android.compose.animation.scene.SwipeSourceDetector;
import com.android.compose.animation.scene.ValueKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.gesture.NestedScrollControlState;
import com.android.compose.gesture.NestedScrollControllerKt;
import com.android.compose.gesture.NestedScrollableBound;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContentScopeImpl implements InternalContentScope, ElementStateScope {
    public final /* synthetic */ ElementStateScopeImpl $$delegate_0;
    private final Content content;
    private final SceneTransitionLayoutImpl layoutImpl;
    private final SceneTransitionLayoutState layoutState;
    private final List<NestedScrollControlState> nestedScrollControlStates;

    public ContentScopeImpl(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Content content, List<NestedScrollControlState> list) {
        SceneTransitionLayoutState nestedSceneTransitionLayoutState;
        this.$$delegate_0 = sceneTransitionLayoutImpl.getElementStateScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.content = content;
        this.nestedScrollControlStates = list;
        if (sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().isEmpty()) {
            nestedSceneTransitionLayoutState = sceneTransitionLayoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        } else {
            List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
            ArrayList arrayList = new ArrayList(ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size());
            int size = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i).getLayoutImpl().getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
            }
            nestedSceneTransitionLayoutState = new NestedSceneTransitionLayoutState(arrayList, this.layoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        }
        this.layoutState = nestedSceneTransitionLayoutState;
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        ElementKey elementKey2;
        Modifier modifier2;
        Function3 function32;
        Composer composerStartRestartGroup = composer.startRestartGroup(-683388083);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(elementKey) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-683388083, i2, -1, "com.android.compose.animation.scene.content.ContentScopeImpl.Element (Content.kt:346)");
            }
            elementKey2 = elementKey;
            modifier2 = modifier;
            function32 = function3;
            MovableElementKt.Element(this.layoutImpl, this.content, elementKey2, modifier2, function32, composerStartRestartGroup, (i2 << 6) & 65408);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            elementKey2 = elementKey;
            modifier2 = modifier;
            function32 = function3;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContentScopeImpl$$ExternalSyntheticLambda0 contentScopeImpl$$ExternalSyntheticLambda0 = new ContentScopeImpl$$ExternalSyntheticLambda0(1);
            contentScopeImpl$$ExternalSyntheticLambda0.f$0 = this;
            contentScopeImpl$$ExternalSyntheticLambda0.f$1 = elementKey2;
            contentScopeImpl$$ExternalSyntheticLambda0.f$2 = modifier2;
            contentScopeImpl$$ExternalSyntheticLambda0.f$3 = function32;
            contentScopeImpl$$ExternalSyntheticLambda0.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contentScopeImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        ElementKey elementKey2;
        Modifier modifier2;
        Function3 function32;
        Composer composerStartRestartGroup = composer.startRestartGroup(1717342069);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(elementKey) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1717342069, i2, -1, "com.android.compose.animation.scene.content.ContentScopeImpl.ElementWithValues (Content.kt:355)");
            }
            elementKey2 = elementKey;
            modifier2 = modifier;
            function32 = function3;
            MovableElementKt.ElementWithValues(this.layoutImpl, this.content, elementKey2, modifier2, function32, composerStartRestartGroup, (i2 << 6) & 65408);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            elementKey2 = elementKey;
            modifier2 = modifier;
            function32 = function3;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContentScopeImpl$$ExternalSyntheticLambda0 contentScopeImpl$$ExternalSyntheticLambda0 = new ContentScopeImpl$$ExternalSyntheticLambda0(0);
            contentScopeImpl$$ExternalSyntheticLambda0.f$0 = this;
            contentScopeImpl$$ExternalSyntheticLambda0.f$1 = elementKey2;
            contentScopeImpl$$ExternalSyntheticLambda0.f$2 = modifier2;
            contentScopeImpl$$ExternalSyntheticLambda0.f$3 = function32;
            contentScopeImpl$$ExternalSyntheticLambda0.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contentScopeImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        MovableElementKey movableElementKey2;
        Modifier modifier2;
        Function3 function32;
        Composer composerStartRestartGroup = composer.startRestartGroup(329822117);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(movableElementKey) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(329822117, i2, -1, "com.android.compose.animation.scene.content.ContentScopeImpl.MovableElement (Content.kt:364)");
            }
            movableElementKey2 = movableElementKey;
            modifier2 = modifier;
            function32 = function3;
            MovableElementKt.MovableElement(this.layoutImpl, this.content, movableElementKey2, modifier2, function32, composerStartRestartGroup, (i2 << 6) & 65408);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            movableElementKey2 = movableElementKey;
            modifier2 = modifier;
            function32 = function3;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContentScopeImpl$$ExternalSyntheticLambda0 contentScopeImpl$$ExternalSyntheticLambda0 = new ContentScopeImpl$$ExternalSyntheticLambda0(2);
            contentScopeImpl$$ExternalSyntheticLambda0.f$0 = this;
            contentScopeImpl$$ExternalSyntheticLambda0.f$1 = movableElementKey2;
            contentScopeImpl$$ExternalSyntheticLambda0.f$2 = modifier2;
            contentScopeImpl$$ExternalSyntheticLambda0.f$3 = function32;
            contentScopeImpl$$ExternalSyntheticLambda0.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contentScopeImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope
    public void NestedSceneTransitionLayout(SceneTransitionLayoutState sceneTransitionLayoutState, String str, Modifier modifier, SwipeSourceDetector swipeSourceDetector, SwipeDetector swipeDetector, Function1 function1, Composer composer, int i) {
        composer.startReplaceGroup(1875605637);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1875605637, i, -1, "com.android.compose.animation.scene.content.ContentScopeImpl.NestedSceneTransitionLayout (Content.kt:398)");
        }
        int i2 = i << 3;
        InternalContentScope.ComposeDefaultImpls.NestedSceneTransitionLayoutForTesting$default(sceneTransitionLayoutState, modifier, null, str, swipeSourceDetector, swipeDetector, function1, this, composer, (i & 14) | 384 | ((i >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | ((i << 6) & 7168) | (57344 & i2) | (458752 & i2) | (3670016 & i2) | (i2 & 29360128), 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.InternalContentScope
    public void NestedSceneTransitionLayoutForTesting(SceneTransitionLayoutState sceneTransitionLayoutState, Modifier modifier, Function1 function1, String str, SwipeSourceDetector swipeSourceDetector, SwipeDetector swipeDetector, Function1 function12, Composer composer, int i) {
        composer.startReplaceGroup(113120325);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(113120325, i, -1, "com.android.compose.animation.scene.content.ContentScopeImpl.NestedSceneTransitionLayoutForTesting (Content.kt:419)");
        }
        boolean zChanged = composer.changed(this.layoutImpl) | composer.changed(getContentKey()) | composer.changed(this.layoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = CollectionsKt___CollectionsKt.plus((Collection<? extends Ancestor>) this.layoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), new Ancestor(this.layoutImpl, getContentKey()));
            composer.updateRememberedValue(objRememberedValue);
        }
        int i2 = i >> 3;
        SceneTransitionLayoutKt.SceneTransitionLayoutForTesting(sceneTransitionLayoutState, modifier, null, swipeSourceDetector, swipeDetector, 0.0f, function1, this.layoutImpl.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), (List) objRememberedValue, this.layoutImpl.getLookaheadScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), this.layoutImpl.getImplicitTestTags$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), str, function12, composer, (i & 126) | (i2 & 7168) | (i2 & 57344) | ((i << 12) & 3670016), ((i >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | ((i >> 12) & 896), 36);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope
    public <T> AnimatedState animateContentValueAsState(T t, ValueKey valueKey, SharedValueType sharedValueType, boolean z, Composer composer, int i) {
        composer.startReplaceGroup(470582687);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(470582687, i, -1, "com.android.compose.animation.scene.content.ContentScopeImpl.animateContentValueAsState (Content.kt:374)");
        }
        int i2 = i << 9;
        AnimatedState animatedStateAnimateSharedValueAsState = AnimateSharedAsStateKt.animateSharedValueAsState(this.layoutImpl, this.content.getKey(), null, valueKey, t, sharedValueType, z, composer, ((i << 6) & 7168) | 384 | ((i & 8) << 12) | ((i << 12) & 57344) | (458752 & i2) | (i2 & 3670016));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return animatedStateAnimateSharedValueAsState;
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public Float currentAlpha(ElementKey elementKey) {
        Element.State state;
        Element element = this.layoutImpl.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(elementKey);
        if (element == null || (state = (Element.State) element.getStateByContent().get(getContentKey())) == null) {
            return null;
        }
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.layoutImpl;
        TransitionState transitionStateElementState = ElementKt.elementState(sceneTransitionLayoutImpl, element, ElementKt.getAllNestedTransitionStates(sceneTransitionLayoutImpl));
        if (transitionStateElementState == null) {
            return null;
        }
        return Float.valueOf(ElementKt.elementAlpha(this.layoutImpl, element, transitionStateElementState instanceof TransitionState.Transition ? (TransitionState.Transition) transitionStateElementState : null, state));
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public Scale currentScale(ElementKey elementKey) {
        Element.State state;
        Element element = this.layoutImpl.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(elementKey);
        if (element == null || (state = (Element.State) element.getStateByContent().get(getContentKey())) == null) {
            return null;
        }
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.layoutImpl;
        TransitionState transitionStateElementState = ElementKt.elementState(sceneTransitionLayoutImpl, element, ElementKt.getAllNestedTransitionStates(sceneTransitionLayoutImpl));
        if (transitionStateElementState == null) {
            return null;
        }
        return ElementKt.getScale(this.layoutImpl, element, transitionStateElementState instanceof TransitionState.Transition ? (TransitionState.Transition) transitionStateElementState : null, state);
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public Modifier disableSwipesWhenScrolling(Modifier modifier, NestedScrollableBound nestedScrollableBound) {
        return NestedScrollControllerKt.nestedScrollController(modifier, this.nestedScrollControlStates, nestedScrollableBound);
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public Modifier element(Modifier modifier, ElementKey elementKey) {
        return ElementKt.element(modifier, this.layoutImpl, this.content, elementKey);
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public ContentKey getContentKey() {
        return this.content.getKey();
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope
    public OverscrollEffect getHorizontalOverscrollEffect() {
        return this.content.getHorizontalEffects().getOverscrollEffect();
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public SceneTransitionLayoutState getLayoutState() {
        return this.layoutState;
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public LookaheadScope getLookaheadScope() {
        return this.layoutImpl.getLookaheadScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope
    public OverscrollEffect getVerticalOverscrollEffect() {
        return this.content.getVerticalEffects().getOverscrollEffect();
    }

    @Override // com.android.compose.animation.scene.ContentScope
    public final boolean isAlwaysComposedContentVisible() {
        if (!isAlwaysComposedContentVisible(this.layoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), getContentKey())) {
            return false;
        }
        List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = this.layoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        if ((ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout instanceof Collection) && ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.isEmpty()) {
            return true;
        }
        for (Ancestor ancestor : ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout) {
            if (!isAlwaysComposedContentVisible(ancestor.getLayoutImpl().getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), ancestor.getInContent())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    @Deprecated
    public /* bridge */ /* synthetic */ Modifier noResizeDuringTransitions(Modifier modifier) {
        return super.noResizeDuringTransitions(modifier);
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetOffset-GcwITfU */
    public Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey) {
        return this.$$delegate_0.mo4860targetOffsetGcwITfU(elementKey, contentKey);
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-GG5KONw */
    public IntSize mo4861targetSizeGG5KONw(ContentKey contentKey) {
        return this.$$delegate_0.mo4861targetSizeGG5KONw(contentKey);
    }

    @Override // com.android.compose.animation.scene.InternalContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-MVAzaBE */
    public IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey) {
        return this.$$delegate_0.mo4862targetSizeMVAzaBE(elementKey, contentKey);
    }

    public static boolean isAlwaysComposedContentVisible(MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, ContentKey contentKey) {
        if (Intrinsics.areEqual(mutableSceneTransitionLayoutStateImpl.getCurrentScene(), contentKey) || CollectionsKt___CollectionsKt.contains(mutableSceneTransitionLayoutStateImpl.getCurrentOverlays(), contentKey)) {
            return true;
        }
        List<TransitionState.Transition> currentTransitions = mutableSceneTransitionLayoutStateImpl.getCurrentTransitions();
        int size = currentTransitions.size();
        for (int i = 0; i < size; i++) {
            TransitionState.Transition transition = currentTransitions.get(i);
            if (Intrinsics.areEqual(transition.getFromContent(), contentKey) || Intrinsics.areEqual(transition.getToContent(), contentKey)) {
                return true;
            }
        }
        return false;
    }
}
