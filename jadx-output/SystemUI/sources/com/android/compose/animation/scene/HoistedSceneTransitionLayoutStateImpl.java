package com.android.compose.animation.scene;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HoistedSceneTransitionLayoutStateImpl implements HoistedSceneTransitionLayoutState {
    private final MutableState _uiDelegate$delegate;
    private final MutableSceneTransitionLayoutStateImpl mutableDelegate;

    /* renamed from: $r8$lambda$k7mvpri2fjiGR0gIPS-qUs1zRrw, reason: not valid java name */
    public static HoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$lambda$7$lambda$6$$inlined$onDispose$1 m4896$r8$lambda$k7mvpri2fjiGR0gIPSqUs1zRrw(HoistedSceneTransitionLayoutStateImpl hoistedSceneTransitionLayoutStateImpl, HoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1 hoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1) {
        if (hoistedSceneTransitionLayoutStateImpl.get_uiDelegate() != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("HoistedSceneTransitionLayoutState.rememberUiBoundState() can be called only once at a time. If you need to use HoistedSceneTransitionLayoutState with multiple different STLs, you need to call rememberUiBoundState() once yourself and pass the returned state to these STLs.");
            return null;
        }
        hoistedSceneTransitionLayoutStateImpl.set_uiDelegate(hoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1);
        HoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$lambda$7$lambda$6$$inlined$onDispose$1 hoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$lambda$7$lambda$6$$inlined$onDispose$1 = new HoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$lambda$7$lambda$6$$inlined$onDispose$1();
        hoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$lambda$7$lambda$6$$inlined$onDispose$1.this$0 = hoistedSceneTransitionLayoutStateImpl;
        VarHandle.storeStoreFence();
        return hoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$lambda$7$lambda$6$$inlined$onDispose$1;
    }

    public HoistedSceneTransitionLayoutStateImpl(SceneKey sceneKey, Set<OverlayKey> set, Function1 function1, Function1 function12, Function1 function13, Function2 function2, Function1 function14, Function1 function15, Function1 function16, boolean z) {
        HoistedSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda0 hoistedSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda0 = new HoistedSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda0();
        hoistedSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mutableDelegate = new MutableSceneTransitionLayoutStateImpl(sceneKey, set, function1, function12, function13, function2, function14, function15, function16, z, hoistedSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda0);
        this._uiDelegate$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableSceneTransitionLayoutStateImpl.UiDelegate getUiDelegate() {
        MutableSceneTransitionLayoutStateImpl.UiDelegate uiDelegate = get_uiDelegate();
        if (uiDelegate != null) {
            return uiDelegate;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("HoistedSceneTransitionLayoutState.uiDelegate was accessed before it was set. This means that the state was animated before it was bound to a UI.");
        return null;
    }

    private final MutableSceneTransitionLayoutStateImpl.UiDelegate get_uiDelegate() {
        return (MutableSceneTransitionLayoutStateImpl.UiDelegate) this._uiDelegate$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void set_uiDelegate(MutableSceneTransitionLayoutStateImpl.UiDelegate uiDelegate) {
        this._uiDelegate$delegate.setValue(uiDelegate);
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public Set<OverlayKey> getCurrentOverlays() {
        return this.mutableDelegate.getCurrentOverlays();
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public SceneKey getCurrentScene() {
        return this.mutableDelegate.getCurrentScene();
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public /* bridge */ /* synthetic */ TransitionState.Transition getCurrentTransition() {
        return super.getCurrentTransition();
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public List<TransitionState.Transition> getCurrentTransitions() {
        return this.mutableDelegate.getCurrentTransitions();
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public TransitionState getTransitionState() {
        return this.mutableDelegate.getTransitionState();
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState
    public MutableSceneTransitionLayoutState getUiBoundState() {
        if (get_uiDelegate() != null) {
            return this.mutableDelegate;
        }
        return null;
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isCurrentScene(SceneKey sceneKey) {
        return this.mutableDelegate.isCurrentScene(sceneKey);
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isIdle(ContentKey contentKey) {
        return this.mutableDelegate.isIdle(null);
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isInCurrentOverlays(OverlayKey overlayKey) {
        return this.mutableDelegate.isInCurrentOverlays(overlayKey);
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
        return SceneTransitionLayoutState.isTransitioning$default(this.mutableDelegate, null, 3);
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
        return this.mutableDelegate.isTransitioningBetween(contentKey, contentKey2);
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isTransitioningFromOrTo(ContentKey contentKey) {
        return this.mutableDelegate.isTransitioningFromOrTo(contentKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c0  */
    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl rememberUiBoundState(com.android.compose.animation.scene.SceneTransitions r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r7 = this;
            r0 = -807470874(0xffffffffcfdef8e6, float:-7.4817075E9)
            r9.startReplaceGroup(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.android.compose.animation.scene.HoistedSceneTransitionLayoutStateImpl.rememberUiBoundState (SceneTransitionLayoutState.kt:1042)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r1, r2)
        L12:
            androidx.compose.material3.MaterialTheme r0 = androidx.compose.material3.MaterialTheme.INSTANCE
            r1 = 0
            androidx.compose.material3.MotionScheme r0 = r0.getMotionScheme(r9, r1)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            java.lang.Object r2 = r9.consume(r2)
            android.view.View r2 = (android.view.View) r2
            java.lang.Object r3 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r4.getEmpty()
            if (r3 != r5) goto L38
            kotlin.coroutines.EmptyCoroutineContext r3 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlinx.coroutines.CoroutineScope r3 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r3, r9)
            r9.updateRememberedValue(r3)
        L38:
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            java.lang.Object r5 = r9.rememberedValue()
            java.lang.Object r6 = r4.getEmpty()
            if (r5 != r6) goto L5d
            com.android.compose.animation.scene.HoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1 r5 = new com.android.compose.animation.scene.HoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1
            r5.<init>()
            r5.coroutineScope = r3
            r5.transitions = r8
            r5.motionScheme = r0
            android.view.ViewRootImpl r3 = r2.getViewRootImpl()
            r5.viewRootImpl = r3
            r5.localView = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r5)
        L5d:
            com.android.compose.animation.scene.HoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1 r5 = (com.android.compose.animation.scene.HoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1) r5
            android.view.View r3 = r5.getLocalView()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto Le5
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r3 = r10 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r6 = 32
            if (r3 <= r6) goto L79
            boolean r3 = r9.changed(r7)
            if (r3 != 0) goto L7d
        L79:
            r10 = r10 & 48
            if (r10 != r6) goto L7f
        L7d:
            r10 = 1
            goto L80
        L7f:
            r10 = r1
        L80:
            boolean r3 = r9.changedInstance(r5)
            r10 = r10 | r3
            java.lang.Object r3 = r9.rememberedValue()
            if (r10 != 0) goto L91
            java.lang.Object r10 = r4.getEmpty()
            if (r3 != r10) goto La0
        L91:
            com.android.compose.animation.scene.HoistedSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda1 r3 = new com.android.compose.animation.scene.HoistedSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda1
            r3.<init>()
            r3.f$0 = r7
            r3.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r3)
        La0:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r10 = 6
            androidx.compose.runtime.EffectsKt.DisposableEffect(r2, r3, r9, r10)
            boolean r10 = r9.changedInstance(r5)
            boolean r2 = r9.changedInstance(r8)
            r10 = r10 | r2
            boolean r2 = r9.changed(r0)
            r10 = r10 | r2
            java.lang.Object r2 = r9.rememberedValue()
            if (r10 != 0) goto Lc0
            java.lang.Object r10 = r4.getEmpty()
            if (r2 != r10) goto Ld1
        Lc0:
            com.android.compose.animation.scene.HoistedSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda2 r2 = new com.android.compose.animation.scene.HoistedSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda2
            r2.<init>()
            r2.f$0 = r5
            r2.f$1 = r8
            r2.f$2 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r2)
        Ld1:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.EffectsKt.SideEffect(r2, r9, r1)
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r7 = r7.mutableDelegate
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Le1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Le1:
            r9.endReplaceGroup()
            return r7
        Le5:
            java.lang.String r7 = "The LocalView of a STL is not expected to change"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.HoistedSceneTransitionLayoutStateImpl.rememberUiBoundState(com.android.compose.animation.scene.SceneTransitions, androidx.compose.runtime.Composer, int):com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl");
    }

    @Override // com.android.compose.animation.scene.HoistedSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState
    public void snapTo(SceneKey sceneKey, Set<OverlayKey> set) {
        this.mutableDelegate.snapTo(sceneKey, set);
    }
}
