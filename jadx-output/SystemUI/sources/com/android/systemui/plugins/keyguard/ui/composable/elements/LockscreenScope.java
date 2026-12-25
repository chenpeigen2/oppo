package com.android.systemui.plugins.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.BaseContentScope;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface LockscreenScope<TScope extends BaseContentScope> {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Element$lambda$6(Companion companion, LockscreenScope lockscreenScope, ElementKey elementKey, Function3 function3, int i, Composer composer, int i2) {
            companion.Element(lockscreenScope, elementKey, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit ElementWithValues$lambda$7(Companion companion, LockscreenScope lockscreenScope, ElementKey elementKey, Function3 function3, int i, Composer composer, int i2) {
            companion.ElementWithValues(lockscreenScope, elementKey, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit LockscreenElement$lambda$9(Companion companion, LockscreenScope lockscreenScope, Key key, int i, Composer composer, int i2) {
            companion.LockscreenElement(lockscreenScope, key, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit MovableElement$lambda$8(Companion companion, LockscreenScope lockscreenScope, MovableElementKey movableElementKey, Function3 function3, int i, Composer composer, int i2) {
            companion.MovableElement(lockscreenScope, movableElementKey, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit NestedScenes$lambda$1$lambda$0(Function1 function1, SceneTransitionsBuilder sceneTransitionsBuilder) {
            function1.invoke(sceneTransitionsBuilder);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit NestedScenes$lambda$4$lambda$3(Function1 function1, LockscreenScope lockscreenScope, SceneTransitionLayoutScope sceneTransitionLayoutScope) {
            function1.invoke(new NestedSceneScopeImpl(lockscreenScope, sceneTransitionLayoutScope));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit NestedScenes$lambda$5(Companion companion, LockscreenScope lockscreenScope, SceneKey sceneKey, Function1 function1, Modifier modifier, String str, Function1 function12, int i, int i2, Composer composer, int i3) {
            companion.NestedScenes(lockscreenScope, sceneKey, function1, modifier, str, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        public final void Element(LockscreenScope<?> lockscreenScope, ElementKey elementKey, Function3 function3, Composer composer, int i) {
            int i2;
            LockscreenScope<?> lockscreenScope2;
            ElementKey elementKey2;
            Function3 function32;
            Composer composerStartRestartGroup = composer.startRestartGroup(1113474757);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(elementKey) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
            }
            int i3 = 1;
            if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1113474757, i2, -1, "com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion.Element (LockscreenScope.kt:153)");
                }
                lockscreenScope2 = lockscreenScope;
                elementKey2 = elementKey;
                function32 = function3;
                lockscreenScope2.Element(elementKey2, Modifier.Companion, function32, composerStartRestartGroup, ((i2 >> 3) & 14) | 48 | (i2 & 896) | ((i2 << 9) & 7168));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                lockscreenScope2 = lockscreenScope;
                elementKey2 = elementKey;
                function32 = function3;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenScope$Companion$$ExternalSyntheticLambda1 lockscreenScope$Companion$$ExternalSyntheticLambda1 = new LockscreenScope$Companion$$ExternalSyntheticLambda1(i3);
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$0 = this;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$1 = lockscreenScope2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$2 = elementKey2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$3 = function32;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$4 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScope$Companion$$ExternalSyntheticLambda1);
            }
        }

        public final void ElementWithValues(LockscreenScope<?> lockscreenScope, ElementKey elementKey, Function3 function3, Composer composer, int i) {
            int i2;
            LockscreenScope<?> lockscreenScope2;
            ElementKey elementKey2;
            Function3 function32;
            Composer composerStartRestartGroup = composer.startRestartGroup(-316101539);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(elementKey) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
            }
            int i3 = 0;
            if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-316101539, i2, -1, "com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion.ElementWithValues (LockscreenScope.kt:161)");
                }
                lockscreenScope2 = lockscreenScope;
                elementKey2 = elementKey;
                function32 = function3;
                lockscreenScope2.ElementWithValues(elementKey2, Modifier.Companion, function32, composerStartRestartGroup, ((i2 >> 3) & 14) | 48 | (i2 & 896) | ((i2 << 9) & 7168));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                lockscreenScope2 = lockscreenScope;
                elementKey2 = elementKey;
                function32 = function3;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenScope$Companion$$ExternalSyntheticLambda1 lockscreenScope$Companion$$ExternalSyntheticLambda1 = new LockscreenScope$Companion$$ExternalSyntheticLambda1(i3);
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$0 = this;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$1 = lockscreenScope2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$2 = elementKey2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$3 = function32;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$4 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScope$Companion$$ExternalSyntheticLambda1);
            }
        }

        public final void LockscreenElement(LockscreenScope<?> lockscreenScope, Key key, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1260728748);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(key) ? 32 : 16;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1260728748, i2, -1, "com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion.LockscreenElement (LockscreenScope.kt:176)");
                }
                lockscreenScope.LockscreenElement(key, Modifier.Companion, composerStartRestartGroup, ((i2 << 6) & 896) | ((i2 >> 3) & 14) | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenScope$Companion$$ExternalSyntheticLambda0 lockscreenScope$Companion$$ExternalSyntheticLambda0 = new LockscreenScope$Companion$$ExternalSyntheticLambda0();
                lockscreenScope$Companion$$ExternalSyntheticLambda0.f$0 = this;
                lockscreenScope$Companion$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                lockscreenScope$Companion$$ExternalSyntheticLambda0.f$2 = key;
                lockscreenScope$Companion$$ExternalSyntheticLambda0.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScope$Companion$$ExternalSyntheticLambda0);
            }
        }

        public final void MovableElement(LockscreenScope<?> lockscreenScope, MovableElementKey movableElementKey, Function3 function3, Composer composer, int i) {
            int i2;
            LockscreenScope<?> lockscreenScope2;
            MovableElementKey movableElementKey2;
            Function3 function32;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1865153107);
            int i3 = 2;
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(movableElementKey) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1865153107, i2, -1, "com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion.MovableElement (LockscreenScope.kt:171)");
                }
                lockscreenScope2 = lockscreenScope;
                movableElementKey2 = movableElementKey;
                function32 = function3;
                lockscreenScope2.MovableElement(movableElementKey2, Modifier.Companion, function32, composerStartRestartGroup, ((i2 >> 3) & 14) | 48 | (i2 & 896) | ((i2 << 9) & 7168));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                lockscreenScope2 = lockscreenScope;
                movableElementKey2 = movableElementKey;
                function32 = function3;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenScope$Companion$$ExternalSyntheticLambda1 lockscreenScope$Companion$$ExternalSyntheticLambda1 = new LockscreenScope$Companion$$ExternalSyntheticLambda1(i3);
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$0 = this;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$1 = lockscreenScope2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$2 = movableElementKey2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$3 = function32;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$4 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScope$Companion$$ExternalSyntheticLambda1);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x01bc  */
        /* JADX WARN: Removed duplicated region for block: B:103:0x01c9  */
        /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x00df  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void NestedScenes(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ContentScope> r28, com.android.compose.animation.scene.SceneKey r29, kotlin.jvm.functions.Function1 r30, androidx.compose.ui.Modifier r31, java.lang.String r32, kotlin.jvm.functions.Function1 r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
            /*
                Method dump skipped, instructions count: 495
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion.NestedScenes(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, com.android.compose.animation.scene.SceneKey, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        @Deprecated
        public static <TScope extends BaseContentScope> Modifier burnInAware(LockscreenScope<? extends TScope> lockscreenScope, Modifier modifier, boolean z) {
            return LockscreenScope.super.burnInAware(modifier, z);
        }

        @Deprecated
        public static <TScope extends BaseContentScope> Modifier nonAuthUI(LockscreenScope<? extends TScope> lockscreenScope, Modifier modifier) {
            return LockscreenScope.super.nonAuthUI(modifier);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LockscreenScopeFactory {
        <T extends BaseContentScope> LockscreenScope<T> create(T t);

        <T extends BaseContentScope> LockscreenScope<T> create(T t, LockscreenElementContext lockscreenElementContext);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface NestedSceneScope {
        void scene(SceneKey sceneKey, Function3 function3);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NestedSceneScopeImpl implements NestedSceneScope {
        public static final int $stable = 0;
        private final LockscreenScope<?> parentScope;
        private final SceneTransitionLayoutScope transitionScope;

        public NestedSceneScopeImpl(LockscreenScope<?> lockscreenScope, SceneTransitionLayoutScope sceneTransitionLayoutScope) {
            this.parentScope = lockscreenScope;
            this.transitionScope = sceneTransitionLayoutScope;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit scene$lambda$0(Function3 function3, LockscreenScopeFactory lockscreenScopeFactory, ContentScope contentScope, Composer composer, int i) {
            if ((i & 6) == 0) {
                i |= composer.changed(contentScope) ? 4 : 2;
            }
            if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1291442253, i, -1, "com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.NestedSceneScopeImpl.scene.<anonymous> (LockscreenScope.kt:107)");
                }
                function3.invoke(lockscreenScopeFactory.create(contentScope), composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.NestedSceneScope
        public void scene(SceneKey sceneKey, Function3 function3) {
            LockscreenScopeFactory scopeFactory = this.parentScope.getScopeFactory();
            SceneTransitionLayoutScope sceneTransitionLayoutScope = this.transitionScope;
            LockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0 lockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0 = new LockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0();
            lockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0.f$0 = function3;
            lockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0.f$1 = scopeFactory;
            VarHandle.storeStoreFence();
            SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey, null, ComposableLambdaKt.composableLambdaInstance(1291442253, true, lockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0), 14);
        }
    }

    void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    void LockscreenElement(Key key, Modifier modifier, Composer composer, int i);

    void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    default Modifier burnInAware(Modifier modifier, boolean z) {
        LockscreenElementContext context = getContext();
        return modifier.then(z ? context.getBurnInAwareClock() : context.getBurnInAware());
    }

    TScope getContentScope();

    LockscreenElementContext getContext();

    LockscreenElementFactory getFactory();

    SceneTransitionLayoutState getSceneContainerLayoutState();

    LockscreenScopeFactory getScopeFactory();

    default Modifier nonAuthUI(Modifier modifier) {
        return modifier.then(getContext().getNonAuthUI());
    }
}
