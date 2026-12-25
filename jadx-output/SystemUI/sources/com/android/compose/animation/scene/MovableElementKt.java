package com.android.compose.animation.scene;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.animation.scene.content.ContentScopeImpl;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MovableElementKt {
    public static final void Element(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Content content, ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1271445982);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(sceneTransitionLayoutImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(content) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(elementKey) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1271445982, i2, -1, "com.android.compose.animation.scene.Element (MovableElement.kt:38)");
            }
            Modifier modifierElement = ElementKt.element(modifier, sceneTransitionLayoutImpl, content, elementKey);
            int i4 = ((i2 >> 3) & 7168) | 384;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierElement);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            function3.invoke(BoxScopeInstance.INSTANCE, composerStartRestartGroup, Integer.valueOf(((i4 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6));
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MovableElementKt$$ExternalSyntheticLambda0 movableElementKt$$ExternalSyntheticLambda0 = new MovableElementKt$$ExternalSyntheticLambda0(i3);
            movableElementKt$$ExternalSyntheticLambda0.f$0 = sceneTransitionLayoutImpl;
            movableElementKt$$ExternalSyntheticLambda0.f$1 = content;
            movableElementKt$$ExternalSyntheticLambda0.f$2 = elementKey;
            movableElementKt$$ExternalSyntheticLambda0.f$3 = modifier;
            movableElementKt$$ExternalSyntheticLambda0.f$4 = function3;
            movableElementKt$$ExternalSyntheticLambda0.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(movableElementKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void ElementWithValues(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Content content, ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(586182730);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(sceneTransitionLayoutImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(content) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(elementKey) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(586182730, i3, -1, "com.android.compose.animation.scene.ElementWithValues (MovableElement.kt:53)");
            }
            Modifier modifierElement = ElementKt.element(modifier, sceneTransitionLayoutImpl, content, elementKey);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierElement);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ContentScopeImpl scope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = content.getScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
            boolean zChanged = ((i3 & 14) == 4) | ((i3 & 896) == 256) | ((i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32) | composerStartRestartGroup.changed(scope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                ElementScopeImpl elementScopeImpl = new ElementScopeImpl(sceneTransitionLayoutImpl, elementKey, content, scope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, boxScopeInstance);
                composerStartRestartGroup.updateRememberedValue(elementScopeImpl);
                objRememberedValue = elementScopeImpl;
            }
            function3.invoke((ElementScopeImpl) objRememberedValue, composerStartRestartGroup, Integer.valueOf((i3 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MovableElementKt$$ExternalSyntheticLambda0 movableElementKt$$ExternalSyntheticLambda0 = new MovableElementKt$$ExternalSyntheticLambda0(0);
            movableElementKt$$ExternalSyntheticLambda0.f$0 = sceneTransitionLayoutImpl;
            movableElementKt$$ExternalSyntheticLambda0.f$1 = content;
            movableElementKt$$ExternalSyntheticLambda0.f$2 = elementKey;
            movableElementKt$$ExternalSyntheticLambda0.f$3 = modifier;
            movableElementKt$$ExternalSyntheticLambda0.f$4 = function3;
            movableElementKt$$ExternalSyntheticLambda0.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(movableElementKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void MovableElement(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Content content, MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1218497314);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(sceneTransitionLayoutImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(content) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(movableElementKey) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1218497314, i3, -1, "com.android.compose.animation.scene.MovableElement (MovableElement.kt:73)");
            }
            if (!movableElementKey.getContentPicker().getContents().contains(content.getKey())) {
                String debugName = movableElementKey.getDebugName();
                String debugName2 = content.getKey().getDebugName();
                Path$$ExternalSyntheticBUOutline0.m((Object) Fragment$5$$ExternalSyntheticOutline0.m(debugName, ").contentPicker.contents does not contain ", debugName2, ExifInterface$$ExternalSyntheticOutline1.m("MovableElement ", debugName, " was composed in content ", debugName2, " but the MovableElementKey(")));
                return;
            }
            Modifier modifierElement = ElementKt.element(modifier, sceneTransitionLayoutImpl, content, movableElementKey);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierElement);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ContentScopeImpl scope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = content.getScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
            boolean zChanged = ((i3 & 14) == 4) | ((i3 & 896) == 256) | ((i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32) | composerStartRestartGroup.changed(scope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                MovableElementScopeImpl movableElementScopeImpl = new MovableElementScopeImpl(sceneTransitionLayoutImpl, movableElementKey, content, scope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, boxScopeInstance);
                composerStartRestartGroup.updateRememberedValue(movableElementScopeImpl);
                objRememberedValue = movableElementScopeImpl;
            }
            function3.invoke((MovableElementScopeImpl) objRememberedValue, composerStartRestartGroup, Integer.valueOf((i3 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MovableElementKt$$ExternalSyntheticLambda0 movableElementKt$$ExternalSyntheticLambda0 = new MovableElementKt$$ExternalSyntheticLambda0(2);
            movableElementKt$$ExternalSyntheticLambda0.f$0 = sceneTransitionLayoutImpl;
            movableElementKt$$ExternalSyntheticLambda0.f$1 = content;
            movableElementKt$$ExternalSyntheticLambda0.f$2 = movableElementKey;
            movableElementKt$$ExternalSyntheticLambda0.f$3 = modifier;
            movableElementKt$$ExternalSyntheticLambda0.f$4 = function3;
            movableElementKt$$ExternalSyntheticLambda0.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(movableElementKt$$ExternalSyntheticLambda0);
        }
    }

    public static final ContentKey movableElementContentWhenIdle(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, MovableElementKey movableElementKey, TransitionState transitionState) {
        Set<ContentKey> contents = movableElementKey.getContentPicker().getContents();
        SceneKey currentScene = transitionState.getCurrentScene();
        Set<OverlayKey> currentOverlays = transitionState.getCurrentOverlays();
        if (!currentOverlays.isEmpty()) {
            OverlayKey overlayKey = null;
            for (OverlayKey overlayKey2 : currentOverlays) {
                if (contents.contains(overlayKey2) && (overlayKey == null || sceneTransitionLayoutImpl.overlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(overlayKey2).getZIndex() > sceneTransitionLayoutImpl.overlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(overlayKey).getZIndex())) {
                    overlayKey = overlayKey2;
                }
            }
            if (overlayKey != null) {
                return overlayKey;
            }
        }
        return currentScene;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00eb, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b A[EDGE_INSN: B:30:0x009b->B:61:0x00a0 BREAK  A[LOOP:1: B:9:0x002c->B:32:0x009e]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.compose.animation.scene.content.state.TransitionState movableElementState(com.android.compose.animation.scene.MovableElementKey r9, java.util.List r10) {
        /*
            com.android.compose.animation.scene.StaticElementContentPicker r0 = r9.getContentPicker()
            java.util.Set r0 = r0.getContents()
            r1 = r10
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
        L10:
            r3 = 0
            if (r2 >= r1) goto Leb
            java.lang.Object r4 = r10.get(r2)
            java.util.List r4 = (java.util.List) r4
            int r5 = r10.size()
            r6 = 1
            int r5 = r5 - r6
            if (r2 >= r5) goto La4
            r3 = r4
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            int r3 = r3 + (-1)
            if (r3 < 0) goto La0
        L2c:
            int r5 = r3 + (-1)
            java.lang.Object r3 = r4.get(r3)
            com.android.compose.animation.scene.content.state.TransitionState r3 = (com.android.compose.animation.scene.content.state.TransitionState) r3
            boolean r6 = r3 instanceof com.android.compose.animation.scene.content.state.TransitionState.Transition
            if (r6 == 0) goto L9b
            r6 = r3
            com.android.compose.animation.scene.content.state.TransitionState$Transition r6 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r6
            com.android.compose.animation.scene.ContentKey r7 = r6.getFromContent()
            boolean r7 = r0.contains(r7)
            if (r7 == 0) goto L50
            com.android.compose.animation.scene.ContentKey r6 = r6.getToContent()
            boolean r6 = r0.contains(r6)
            if (r6 == 0) goto L50
            return r3
        L50:
            r6 = r3
            com.android.compose.animation.scene.content.state.TransitionState$Transition r6 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r6
            com.android.compose.animation.scene.TransformationSpecImpl r7 = r6.getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            com.android.compose.animation.scene.ContentKey r8 = r6.getFromContent()
            boolean r7 = r7.hasTransformation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(r9, r8)
            if (r7 == 0) goto L6b
            com.android.compose.animation.scene.ContentKey r7 = r6.getFromContent()
            boolean r7 = r0.contains(r7)
            if (r7 != 0) goto L83
        L6b:
            com.android.compose.animation.scene.TransformationSpecImpl r7 = r6.getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            com.android.compose.animation.scene.ContentKey r8 = r6.getToContent()
            boolean r7 = r7.hasTransformation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(r9, r8)
            if (r7 == 0) goto L84
            com.android.compose.animation.scene.ContentKey r6 = r6.getToContent()
            boolean r6 = r0.contains(r6)
            if (r6 == 0) goto L84
        L83:
            return r3
        L84:
            com.android.compose.animation.scene.content.state.TransitionState$Transition r3 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r3
            com.android.compose.animation.scene.ContentKey r6 = r3.getFromContent()
            boolean r6 = r0.contains(r6)
            if (r6 != 0) goto La0
            com.android.compose.animation.scene.ContentKey r3 = r3.getToContent()
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L9b
            goto La0
        L9b:
            if (r5 >= 0) goto L9e
            goto La0
        L9e:
            r3 = r5
            goto L2c
        La0:
            int r2 = r2 + 1
            goto L10
        La4:
            java.lang.Object r9 = kotlin.collections.CollectionsKt___CollectionsKt.last(r4)
            com.android.compose.animation.scene.content.state.TransitionState r9 = (com.android.compose.animation.scene.content.state.TransitionState) r9
            boolean r10 = r9 instanceof com.android.compose.animation.scene.content.state.TransitionState.Idle
            if (r10 == 0) goto Lbb
            int r10 = r4.size()
            if (r10 != r6) goto Lb5
            return r9
        Lb5:
            java.lang.String r9 = "Check failed."
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        Lbb:
            r9 = r4
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            int r9 = r9 + (-1)
            if (r9 < 0) goto Leb
        Lc6:
            int r10 = r9 + (-1)
            java.lang.Object r9 = r4.get(r9)
            com.android.compose.animation.scene.content.state.TransitionState r9 = (com.android.compose.animation.scene.content.state.TransitionState) r9
            com.android.compose.animation.scene.content.state.TransitionState$Transition r9 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r9
            com.android.compose.animation.scene.ContentKey r1 = r9.getFromContent()
            boolean r1 = r0.contains(r1)
            if (r1 != 0) goto Lea
            com.android.compose.animation.scene.ContentKey r1 = r9.getToContent()
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto Le5
            goto Lea
        Le5:
            if (r10 >= 0) goto Le8
            goto Leb
        Le8:
            r9 = r10
            goto Lc6
        Lea:
            return r9
        Leb:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.MovableElementKt.movableElementState(com.android.compose.animation.scene.MovableElementKey, java.util.List):com.android.compose.animation.scene.content.state.TransitionState");
    }
}
