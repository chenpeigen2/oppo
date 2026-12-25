package com.android.compose.animation.scene.content;

import android.annotation.SuppressLint;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.OverscrollFactory;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotMutableLongStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Ancestor;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.Element;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import com.android.compose.gesture.NestedScrollControlState;
import com.android.compose.ui.graphics.ContainerState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Content {
    public static final Companion Companion = new Companion();
    public final boolean alwaysCompose;
    private final ContainerState containerState;
    private final MutableState content$delegate;
    private final MutableLongState globalZIndex$delegate;
    private final MutableState horizontalEffects$delegate;
    private final ContentKey key;
    private final MutableState lastFactory$delegate;
    private final SceneTransitionLayoutImpl layoutImpl;
    private final NestedScrollControlState nestedScrollControlState = new NestedScrollControlState();
    private final ContentScopeImpl scope;
    private final MutableState targetSize$delegate;
    private final MutableState userActions$delegate;
    private final MutableState verticalEffects$delegate;
    private final MutableFloatState zIndex$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static long calculateGlobalZIndex(int i, int i2, long j) {
            if (i2 < 0 || i2 >= 6) {
                Path$$ExternalSyntheticBUOutline0.m("NestingDepth of STLs can be at most 5.");
                return 0L;
            }
            if (1 <= i && i < 1000) {
                return (((long) Math.pow(10.0d, (5 - i2) * 3)) * i) + j;
            }
            Path$$ExternalSyntheticBUOutline0.m("A scene can have at most 999 contents.");
            return 0L;
        }
    }

    public static Unit $r8$lambda$CFRfvVao23Tnq2tsb6kZcy9QmfI(Modifier modifier, Content content, boolean z, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1061839624, i, -1, "com.android.compose.animation.scene.content.Content.Content.<anonymous> (Content.kt:201)");
            }
            Modifier modifierThen = modifier.then(new ContentElement(content, z));
            if (content.layoutImpl.getImplicitTestTags$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()) {
                modifierThen = modifierThen.then(TestTagKt.testTag(Modifier.Companion, content.getKey().getTestTag()));
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierThen);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            ProvidedValue providedValueProvides = OverscrollKt.getLocalOverscrollFactory().provides(content.getLastFactory());
            Content$$ExternalSyntheticLambda5 content$$ExternalSyntheticLambda5 = new Content$$ExternalSyntheticLambda5();
            content$$ExternalSyntheticLambda5.f$0 = content;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1974043954, true, content$$ExternalSyntheticLambda5, composer, 54), composer, 56);
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$IYP974UtV31t04-iZlx68NDDowg, reason: not valid java name */
    public static Unit m4925$r8$lambda$IYP974UtV31t04iZlx68NDDowg(Content content, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1974043954, i, -1, "com.android.compose.animation.scene.content.Content.Content.<anonymous>.<anonymous>.<anonymous> (Content.kt:209)");
            }
            content.getContent().invoke(content.scope, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public Content(ContentKey contentKey, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Function3 function3, Map map, float f, long j, OverscrollFactory overscrollFactory, boolean z) {
        this.key = contentKey;
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.alwaysCompose = z;
        List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        ArrayList arrayList = new ArrayList(ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size());
        int size = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
        for (int i = 0; i < size; i++) {
            Ancestor ancestor = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i);
            arrayList.add(ancestor.getLayoutImpl().content$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ancestor.getInContent()).nestedScrollControlState);
        }
        this.scope = new ContentScopeImpl(sceneTransitionLayoutImpl, this, CollectionsKt___CollectionsKt.plus((Collection<? extends NestedScrollControlState>) arrayList, this.nestedScrollControlState));
        this.containerState = new ContainerState();
        this.content$delegate = SnapshotStateKt.mutableStateOf(function3, SnapshotStateKt.structuralEqualityPolicy());
        this.targetSize$delegate = SnapshotStateKt.mutableStateOf(IntSize.m4573boximpl(Element.Companion.m4875getSizeUnspecifiedYbymL2g()), SnapshotStateKt.structuralEqualityPolicy());
        this.userActions$delegate = SnapshotStateKt.mutableStateOf(map, SnapshotStateKt.structuralEqualityPolicy());
        this.zIndex$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
        this.globalZIndex$delegate = SnapshotLongStateKt.mutableLongStateOf(j);
        this.lastFactory$delegate = SnapshotStateKt.mutableStateOf(overscrollFactory, SnapshotStateKt.structuralEqualityPolicy());
        this.verticalEffects$delegate = SnapshotStateKt.mutableStateOf(new ContentEffects(overscrollFactory), SnapshotStateKt.structuralEqualityPolicy());
        this.horizontalEffects$delegate = SnapshotStateKt.mutableStateOf(new ContentEffects(overscrollFactory), SnapshotStateKt.structuralEqualityPolicy());
    }

    private final OverscrollFactory getLastFactory() {
        return (OverscrollFactory) this.lastFactory$delegate.getValue();
    }

    private final void setHorizontalEffects(ContentEffects contentEffects) {
        this.horizontalEffects$delegate.setValue(contentEffects);
    }

    private final void setLastFactory(OverscrollFactory overscrollFactory) {
        this.lastFactory$delegate.setValue(overscrollFactory);
    }

    private final void setVerticalEffects(ContentEffects contentEffects) {
        this.verticalEffects$delegate.setValue(contentEffects);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AlwaysComposedContent(boolean r7, kotlin.jvm.functions.Function2 r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.content.Content.AlwaysComposedContent(boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    @SuppressLint({"NotConstructor"})
    public final void Content(Modifier modifier, boolean z, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-46060985);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(this) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (i5 != 0) {
                z = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-46060985, i3, -1, "com.android.compose.animation.scene.content.Content.Content (Content.kt:193)");
            }
            boolean zIsElevationPossible$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = this.layoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().isElevationPossible$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(getKey(), null);
            Content$$ExternalSyntheticLambda0 content$$ExternalSyntheticLambda0 = new Content$$ExternalSyntheticLambda0();
            content$$ExternalSyntheticLambda0.f$0 = modifier;
            content$$ExternalSyntheticLambda0.f$1 = this;
            content$$ExternalSyntheticLambda0.f$2 = zIsElevationPossible$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1061839624, true, content$$ExternalSyntheticLambda0, composerStartRestartGroup, 54);
            if (this.alwaysCompose) {
                composerStartRestartGroup.startReplaceGroup(-2107291240);
                AlwaysComposedContent(z, composableLambdaRememberComposableLambda, composerStartRestartGroup, ((i3 >> 3) & 14) | 48 | (i3 & 896));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2107219878);
                composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Content$$ExternalSyntheticLambda1 content$$ExternalSyntheticLambda1 = new Content$$ExternalSyntheticLambda1();
            content$$ExternalSyntheticLambda1.f$0 = this;
            content$$ExternalSyntheticLambda1.f$1 = modifier;
            content$$ExternalSyntheticLambda1.f$2 = z;
            content$$ExternalSyntheticLambda1.f$3 = i;
            content$$ExternalSyntheticLambda1.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(content$$ExternalSyntheticLambda1);
        }
    }

    public final boolean areNestedSwipesAllowed() {
        return this.nestedScrollControlState.isOuterScrollAllowed();
    }

    public final boolean getAlwaysCompose() {
        return this.alwaysCompose;
    }

    public final ContainerState getContainerState() {
        return this.containerState;
    }

    public final Function3 getContent() {
        return (Function3) this.content$delegate.getValue();
    }

    public final long getGlobalZIndex() {
        return ((SnapshotMutableLongStateImpl) this.globalZIndex$delegate).getLongValue();
    }

    public final ContentEffects getHorizontalEffects() {
        return (ContentEffects) this.horizontalEffects$delegate.getValue();
    }

    public ContentKey getKey() {
        return this.key;
    }

    public final SceneTransitionLayoutImpl getLayoutImpl() {
        return this.layoutImpl;
    }

    public final ContentScopeImpl getScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.scope;
    }

    /* renamed from: getTargetSize-YbymL2g, reason: not valid java name */
    public final long m4926getTargetSizeYbymL2g() {
        return ((IntSize) this.targetSize$delegate.getValue()).packedValue;
    }

    public final Map<UserAction.Resolved, UserActionResult> getUserActions() {
        return (Map) this.userActions$delegate.getValue();
    }

    public final ContentEffects getVerticalEffects() {
        return (ContentEffects) this.verticalEffects$delegate.getValue();
    }

    public final float getZIndex() {
        return this.zIndex$delegate.getFloatValue();
    }

    public final void maybeUpdateEffects(OverscrollFactory overscrollFactory) {
        if (Intrinsics.areEqual(overscrollFactory, getLastFactory())) {
            return;
        }
        setLastFactory(overscrollFactory);
        setVerticalEffects(new ContentEffects(overscrollFactory));
        setHorizontalEffects(new ContentEffects(overscrollFactory));
    }

    public final void setContent(Function3 function3) {
        this.content$delegate.setValue(function3);
    }

    public final void setGlobalZIndex(long j) {
        ((SnapshotMutableLongStateImpl) this.globalZIndex$delegate).setLongValue(j);
    }

    /* renamed from: setTargetSize-ozmzZPI, reason: not valid java name */
    public final void m4927setTargetSizeozmzZPI(long j) {
        this.targetSize$delegate.setValue(IntSize.m4573boximpl(j));
    }

    public final void setUserActions(Map<UserAction.Resolved, ? extends UserActionResult> map) {
        this.userActions$delegate.setValue(map);
    }

    public final void setZIndex(float f) {
        ((SnapshotMutableFloatStateImpl) this.zIndex$delegate).setFloatValue(f);
    }
}
