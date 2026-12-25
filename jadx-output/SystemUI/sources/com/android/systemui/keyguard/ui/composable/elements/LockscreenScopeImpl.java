package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.AnimatedState;
import com.android.compose.animation.scene.BaseContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementScope;
import com.android.compose.animation.scene.Key;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import com.android.compose.animation.scene.SharedValueType;
import com.android.compose.animation.scene.ValueKey;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementFactory;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.wm.shell.transition.Transitions;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenScopeImpl implements LockscreenScope {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final BaseContentScope contentScope;
    private final LockscreenElementContext context;
    private final LockscreenElementFactory factory;
    private final SceneTransitionLayoutState sceneContainerLayoutState;
    private final Lazy scopeFactory$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ElementScopeImpl implements ElementScope {
        private final ElementScope<BaseContentScope> elementScope;

        public ElementScopeImpl(ElementScope<BaseContentScope> elementScope) {
            this.elementScope = elementScope;
        }

        @Override // com.android.compose.animation.scene.ElementScope
        public <T> AnimatedState animateElementValueAsState(T t, ValueKey valueKey, SharedValueType sharedValueType, boolean z, Composer composer, int i) {
            composer.startReplaceGroup(1087203248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1087203248, i, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl.ElementScopeImpl.animateElementValueAsState (LockscreenScopeImpl.kt:84)");
            }
            AnimatedState animatedStateAnimateElementValueAsState = this.elementScope.animateElementValueAsState(t, valueKey, sharedValueType, z, composer, i & 8190);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return animatedStateAnimateElementValueAsState;
        }

        @Override // com.android.compose.animation.scene.ElementScope
        public void content(Function3 function3, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(792446684);
            int i3 = 2;
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changedInstance(function3) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(this) ? 32 : 16;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(792446684, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl.ElementScopeImpl.content (LockscreenScopeImpl.kt:89)");
                }
                LockscreenScope.LockscreenScopeFactory scopeFactory = LockscreenScopeImpl.this.getScopeFactory();
                ElementScope<BaseContentScope> elementScope = this.elementScope;
                LockscreenScopeImpl$$ExternalSyntheticLambda0 lockscreenScopeImpl$$ExternalSyntheticLambda0 = new LockscreenScopeImpl$$ExternalSyntheticLambda0(i3);
                lockscreenScopeImpl$$ExternalSyntheticLambda0.f$0 = function3;
                lockscreenScopeImpl$$ExternalSyntheticLambda0.f$1 = scopeFactory;
                VarHandle.storeStoreFence();
                elementScope.content(ComposableLambdaKt.rememberComposableLambda(1865120978, true, lockscreenScopeImpl$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenScopeImpl$ElementScopeImpl$$ExternalSyntheticLambda1 lockscreenScopeImpl$ElementScopeImpl$$ExternalSyntheticLambda1 = new LockscreenScopeImpl$ElementScopeImpl$$ExternalSyntheticLambda1();
                lockscreenScopeImpl$ElementScopeImpl$$ExternalSyntheticLambda1.f$0 = this;
                lockscreenScopeImpl$ElementScopeImpl$$ExternalSyntheticLambda1.f$1 = function3;
                lockscreenScopeImpl$ElementScopeImpl$$ExternalSyntheticLambda1.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScopeImpl$ElementScopeImpl$$ExternalSyntheticLambda1);
            }
        }
    }

    public LockscreenScopeImpl(SceneTransitionLayoutState sceneTransitionLayoutState, BaseContentScope baseContentScope, LockscreenElementFactory lockscreenElementFactory, LockscreenElementContext lockscreenElementContext) {
        this.sceneContainerLayoutState = sceneTransitionLayoutState;
        this.contentScope = baseContentScope;
        this.factory = lockscreenElementFactory;
        this.context = lockscreenElementContext;
        LockscreenScopeImpl$$ExternalSyntheticLambda5 lockscreenScopeImpl$$ExternalSyntheticLambda5 = new LockscreenScopeImpl$$ExternalSyntheticLambda5();
        lockscreenScopeImpl$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.scopeFactory$delegate = LazyKt__LazyJVMKt.lazy(lockscreenScopeImpl$$ExternalSyntheticLambda5);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope
    public void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        ElementKey elementKey2;
        Modifier modifier2;
        Function3 function32;
        Composer composerStartRestartGroup = composer.startRestartGroup(1002979635);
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
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1002979635, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl.Element (LockscreenScopeImpl.kt:52)");
            }
            elementKey2 = elementKey;
            modifier2 = modifier;
            function32 = function3;
            getContentScope().Element(elementKey2, modifier2, function32, composerStartRestartGroup, i2 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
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
            LockscreenScopeImpl$$ExternalSyntheticLambda3 lockscreenScopeImpl$$ExternalSyntheticLambda3 = new LockscreenScopeImpl$$ExternalSyntheticLambda3(i3);
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$0 = this;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$1 = elementKey2;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$2 = modifier2;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$3 = function32;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScopeImpl$$ExternalSyntheticLambda3);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope
    public void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        ElementKey elementKey2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-59210405);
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
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-59210405, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl.ElementWithValues (LockscreenScopeImpl.kt:61)");
            }
            BaseContentScope contentScope = getContentScope();
            LockscreenScopeImpl$$ExternalSyntheticLambda0 lockscreenScopeImpl$$ExternalSyntheticLambda0 = new LockscreenScopeImpl$$ExternalSyntheticLambda0(i4);
            lockscreenScopeImpl$$ExternalSyntheticLambda0.f$0 = function3;
            lockscreenScopeImpl$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            elementKey2 = elementKey;
            modifier2 = modifier;
            contentScope.ElementWithValues(elementKey2, modifier2, ComposableLambdaKt.rememberComposableLambda(755103948, true, lockscreenScopeImpl$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 384 | (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            elementKey2 = elementKey;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LockscreenScopeImpl$$ExternalSyntheticLambda3 lockscreenScopeImpl$$ExternalSyntheticLambda3 = new LockscreenScopeImpl$$ExternalSyntheticLambda3(i3);
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$0 = this;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$1 = elementKey2;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$2 = modifier2;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$3 = function3;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScopeImpl$$ExternalSyntheticLambda3);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope
    public void LockscreenElement(Key key, Modifier modifier, Composer composer, int i) {
        int i2;
        LockscreenScopeImpl lockscreenScopeImpl;
        Key key2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-160428734);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(key) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-160428734, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl.LockscreenElement (LockscreenScopeImpl.kt:96)");
            }
            int i3 = (i2 >> 6) & 14;
            int i4 = i2 << 3;
            lockscreenScopeImpl = this;
            key2 = key;
            modifier2 = modifier;
            getFactory().LockscreenElement(lockscreenScopeImpl, key2, modifier2, composerStartRestartGroup, i3 | (i4 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i4 & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            lockscreenScopeImpl = this;
            key2 = key;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LockscreenScopeImpl$$ExternalSyntheticLambda6 lockscreenScopeImpl$$ExternalSyntheticLambda6 = new LockscreenScopeImpl$$ExternalSyntheticLambda6();
            lockscreenScopeImpl$$ExternalSyntheticLambda6.f$0 = lockscreenScopeImpl;
            lockscreenScopeImpl$$ExternalSyntheticLambda6.f$1 = key2;
            lockscreenScopeImpl$$ExternalSyntheticLambda6.f$2 = modifier2;
            lockscreenScopeImpl$$ExternalSyntheticLambda6.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScopeImpl$$ExternalSyntheticLambda6);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope
    public void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        MovableElementKey movableElementKey2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1483937163);
        int i3 = 2;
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
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1483937163, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl.MovableElement (LockscreenScopeImpl.kt:70)");
            }
            BaseContentScope contentScope = getContentScope();
            LockscreenScopeImpl$$ExternalSyntheticLambda0 lockscreenScopeImpl$$ExternalSyntheticLambda0 = new LockscreenScopeImpl$$ExternalSyntheticLambda0(i4);
            lockscreenScopeImpl$$ExternalSyntheticLambda0.f$0 = function3;
            lockscreenScopeImpl$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            movableElementKey2 = movableElementKey;
            modifier2 = modifier;
            contentScope.MovableElement(movableElementKey2, modifier2, ComposableLambdaKt.rememberComposableLambda(-2024247474, true, lockscreenScopeImpl$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 384 | (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            movableElementKey2 = movableElementKey;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LockscreenScopeImpl$$ExternalSyntheticLambda3 lockscreenScopeImpl$$ExternalSyntheticLambda3 = new LockscreenScopeImpl$$ExternalSyntheticLambda3(i3);
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$0 = this;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$1 = movableElementKey2;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$2 = modifier2;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$3 = function3;
            lockscreenScopeImpl$$ExternalSyntheticLambda3.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScopeImpl$$ExternalSyntheticLambda3);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope
    public BaseContentScope getContentScope() {
        return this.contentScope;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope
    public LockscreenElementContext getContext() {
        return this.context;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope
    public LockscreenElementFactory getFactory() {
        return this.factory;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope
    public SceneTransitionLayoutState getSceneContainerLayoutState() {
        return this.sceneContainerLayoutState;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope
    public LockscreenScope.LockscreenScopeFactory getScopeFactory() {
        return (LockscreenScope.LockscreenScopeFactory) this.scopeFactory$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LockscreenScopeFactoryImpl implements LockscreenScope.LockscreenScopeFactory {
        private final LockscreenElementContext context;
        private final LockscreenElementFactory factory;
        private final SceneTransitionLayoutState sceneContainerLayoutState;

        public LockscreenScopeFactoryImpl(SceneTransitionLayoutState sceneTransitionLayoutState, LockscreenElementFactory lockscreenElementFactory, LockscreenElementContext lockscreenElementContext) {
            this.sceneContainerLayoutState = sceneTransitionLayoutState;
            this.factory = lockscreenElementFactory;
            this.context = lockscreenElementContext;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.LockscreenScopeFactory
        public <T extends BaseContentScope> LockscreenScope<T> create(T t, LockscreenElementContext lockscreenElementContext) {
            return new LockscreenScopeImpl(this.sceneContainerLayoutState, t, this.factory, lockscreenElementContext);
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.LockscreenScopeFactory
        public <T extends BaseContentScope> LockscreenScope<T> create(T t) {
            return create(t, this.context);
        }
    }
}
