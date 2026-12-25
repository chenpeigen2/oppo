package com.android.compose.animation.scene;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MovableElementScopeImpl extends BaseElementScope {
    private final BaseContentScope baseContentScope;
    private final BoxScope boxScope;
    private final Content content;
    private final MovableElementScopeImpl$contentScope$1 contentScope;
    private final MovableElementKey element;
    private final SceneTransitionLayoutImpl layoutImpl;

    public static boolean $r8$lambda$2M1dVhpDnk3i5UcoBHdMvq1tMTw(MovableElementScopeImpl movableElementScopeImpl, ContentKey contentKey) {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = movableElementScopeImpl.layoutImpl;
        MovableElementKey movableElementKey = movableElementScopeImpl.element;
        TransitionState transitionStateMovableElementState = MovableElementKt.movableElementState(movableElementKey, ElementKt.getAllNestedTransitionStates(sceneTransitionLayoutImpl));
        if (transitionStateMovableElementState == null) {
            return Intrinsics.areEqual(MovableElementKt.movableElementContentWhenIdle(sceneTransitionLayoutImpl, movableElementKey, sceneTransitionLayoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getTransitionState()), contentKey);
        }
        if (transitionStateMovableElementState instanceof TransitionState.Idle) {
            return Intrinsics.areEqual(MovableElementKt.movableElementContentWhenIdle(sceneTransitionLayoutImpl, movableElementKey, transitionStateMovableElementState), contentKey);
        }
        if (transitionStateMovableElementState instanceof TransitionState.Transition) {
            TransitionState.Transition transition = (TransitionState.Transition) transitionStateMovableElementState;
            return Intrinsics.areEqual(movableElementKey.getContentPicker().contentDuringTransition(movableElementKey, transition, sceneTransitionLayoutImpl.content$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(transition.getFromContent()).getGlobalZIndex(), sceneTransitionLayoutImpl.content$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(transition.getToContent()).getGlobalZIndex()), contentKey);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    public static Unit $r8$lambda$YE1T7AFRULkNapUaOdN9YToH3h8(Function3 function3, MovableElementScopeImpl movableElementScopeImpl, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1704491357, i, -1, "com.android.compose.animation.scene.MovableElementScopeImpl.content.<anonymous> (MovableElement.kt:170)");
            }
            function3.invoke(movableElementScopeImpl.contentScope, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public MovableElementScopeImpl(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, MovableElementKey movableElementKey, Content content, BaseContentScope baseContentScope, BoxScope boxScope) {
        super(sceneTransitionLayoutImpl, movableElementKey, content);
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.element = movableElementKey;
        this.content = content;
        this.baseContentScope = baseContentScope;
        this.boxScope = boxScope;
        MovableElementScopeImpl$contentScope$1 movableElementScopeImpl$contentScope$1 = new MovableElementScopeImpl$contentScope$1();
        movableElementScopeImpl$contentScope$1.$$delegate_0 = baseContentScope;
        movableElementScopeImpl$contentScope$1.$$delegate_1 = boxScope;
        VarHandle.storeStoreFence();
        this.contentScope = movableElementScopeImpl$contentScope$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0105  */
    @Override // com.android.compose.animation.scene.ElementScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void content(kotlin.jvm.functions.Function3 r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.MovableElementScopeImpl.content(kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }
}
