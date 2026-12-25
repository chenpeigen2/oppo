package com.android.systemui.keyguard.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenUserActionsViewModel;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.composable.Scene;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenScene extends ExclusiveActivatable implements Scene {
    private final Lazy actionsViewModel$delegate;
    private final SceneKey key = Scenes.Lockscreen;
    private final dagger.Lazy lockscreenContent;
    private final Flow userActions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.composable.LockscreenScene$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LockscreenScene.this.onActivated(this);
        }
    }

    public LockscreenScene(LockscreenUserActionsViewModel.Factory factory, dagger.Lazy lazy) {
        this.lockscreenContent = lazy;
        LockscreenScene$$ExternalSyntheticLambda1 lockscreenScene$$ExternalSyntheticLambda1 = new LockscreenScene$$ExternalSyntheticLambda1();
        lockscreenScene$$ExternalSyntheticLambda1.f$0 = factory;
        VarHandle.storeStoreFence();
        this.actionsViewModel$delegate = LazyKt__LazyJVMKt.lazy(lockscreenScene$$ExternalSyntheticLambda1);
        this.userActions = getActionsViewModel().getActions();
    }

    private final LockscreenUserActionsViewModel getActionsViewModel() {
        return (LockscreenUserActionsViewModel) this.actionsViewModel$delegate.getValue();
    }

    @Override // com.android.systemui.scene.ui.composable.Scene
    public void Content(ContentScope contentScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1616413595);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1616413595, i2, -1, "com.android.systemui.keyguard.ui.composable.LockscreenScene.Content (LockscreenScene.kt:60)");
            }
            LockscreenSceneKt.LockscreenScene(contentScope, this.lockscreenContent, TestTagKt.testTag(modifier, getKey().getRootElementKey().getTestTag()), composerStartRestartGroup, i2 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LockscreenScene$$ExternalSyntheticLambda0 lockscreenScene$$ExternalSyntheticLambda0 = new LockscreenScene$$ExternalSyntheticLambda0();
            lockscreenScene$$ExternalSyntheticLambda0.f$0 = this;
            lockscreenScene$$ExternalSyntheticLambda0.f$1 = contentScope;
            lockscreenScene$$ExternalSyntheticLambda0.f$2 = modifier;
            lockscreenScene$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScene$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.scene.ui.composable.Scene
    public boolean getAlwaysCompose() {
        return false;
    }

    @Override // com.android.systemui.scene.ui.composable.Scene
    public SceneKey getKey() {
        return this.key;
    }

    @Override // com.android.systemui.scene.ui.composable.Scene, com.android.systemui.scene.ui.composable.ActionableContent
    public Flow getUserActions() {
        return this.userActions;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.ui.composable.LockscreenScene.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.ui.composable.LockscreenScene$onActivated$1 r0 = (com.android.systemui.keyguard.ui.composable.LockscreenScene.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.ui.composable.LockscreenScene$onActivated$1 r0 = new com.android.systemui.keyguard.ui.composable.LockscreenScene$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyguard.ui.viewmodel.LockscreenUserActionsViewModel r5 = r5.getActionsViewModel()
            r0.label = r4
            java.lang.Object r5 = r5.activate(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.LockscreenScene.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
