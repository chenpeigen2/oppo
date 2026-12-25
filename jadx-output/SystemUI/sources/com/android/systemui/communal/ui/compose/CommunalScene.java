package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalUserActionsViewModel;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColors;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.composable.Scene;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalScene extends ExclusiveActivatable implements Scene {
    private final CommunalUserActionsViewModel actionsViewModel;
    private final AmbientStatusBarSection ambientStatusBarSection;
    private final CommunalColors communalColors;
    private final CommunalContent communalContent;
    private final CommunalViewModel contentViewModel;
    private final SceneKey key = Scenes.Communal;
    private final Flow userActions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalScene$onActivated$1, reason: invalid class name */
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
            return CommunalScene.this.onActivated(this);
        }
    }

    public CommunalScene(CommunalViewModel communalViewModel, CommunalUserActionsViewModel.Factory factory, CommunalColors communalColors, CommunalContent communalContent, AmbientStatusBarSection ambientStatusBarSection) {
        this.contentViewModel = communalViewModel;
        this.communalColors = communalColors;
        this.communalContent = communalContent;
        this.ambientStatusBarSection = ambientStatusBarSection;
        CommunalUserActionsViewModel communalUserActionsViewModelCreate = factory.create();
        this.actionsViewModel = communalUserActionsViewModelCreate;
        this.userActions = communalUserActionsViewModelCreate.getActions();
    }

    @Override // com.android.systemui.scene.ui.composable.Scene
    public void Content(ContentScope contentScope, Modifier modifier, Composer composer, int i) {
        int i2;
        ContentScope contentScope2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1373200630);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 131) != 130, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1373200630, i2, -1, "com.android.systemui.communal.ui.compose.CommunalScene.Content (CommunalScene.kt:61)");
            }
            contentScope2 = contentScope;
            CommunalContainerKt.CommunalScene(contentScope2, (CommunalBackgroundType) FlowExtKt.collectAsStateWithLifecycle(this.contentViewModel.getCommunalBackground(), CommunalBackgroundType.ANIMATED, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 48, 14).getValue(), this.communalColors, this.communalContent, this.ambientStatusBarSection, this.contentViewModel, null, composerStartRestartGroup, i2 & 14, 32);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScope2 = contentScope;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalScene$$ExternalSyntheticLambda0 communalScene$$ExternalSyntheticLambda0 = new CommunalScene$$ExternalSyntheticLambda0();
            communalScene$$ExternalSyntheticLambda0.f$0 = this;
            communalScene$$ExternalSyntheticLambda0.f$1 = contentScope2;
            communalScene$$ExternalSyntheticLambda0.f$2 = modifier;
            communalScene$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalScene$$ExternalSyntheticLambda0);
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
            boolean r0 = r6 instanceof com.android.systemui.communal.ui.compose.CommunalScene.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.communal.ui.compose.CommunalScene$onActivated$1 r0 = (com.android.systemui.communal.ui.compose.CommunalScene.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.ui.compose.CommunalScene$onActivated$1 r0 = new com.android.systemui.communal.ui.compose.CommunalScene$onActivated$1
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
            goto L3e
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.communal.ui.viewmodel.CommunalUserActionsViewModel r5 = r5.actionsViewModel
            r0.label = r4
            java.lang.Object r5 = r5.activate(r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalScene.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
