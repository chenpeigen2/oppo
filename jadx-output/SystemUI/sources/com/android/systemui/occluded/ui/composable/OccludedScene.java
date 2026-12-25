package com.android.systemui.occluded.ui.composable;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.composable.Scene;
import com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OccludedScene extends ExclusiveActivatable implements Scene {
    private final Lazy actionsViewModel$delegate;
    private final SceneKey key = Scenes.Occluded;
    private final dagger.Lazy notificationStackScrollView;
    private final NotificationsPlaceholderViewModel.Factory notificationsPlaceholderViewModelFactory;
    private final Flow userActions;
    private final OccludedUserActionsViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.occluded.ui.composable.OccludedScene$onActivated$1, reason: invalid class name */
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
            return OccludedScene.this.onActivated(this);
        }
    }

    public OccludedScene(dagger.Lazy lazy, NotificationsPlaceholderViewModel.Factory factory, OccludedUserActionsViewModel.Factory factory2) {
        this.notificationStackScrollView = lazy;
        this.notificationsPlaceholderViewModelFactory = factory;
        this.viewModelFactory = factory2;
        OccludedScene$$ExternalSyntheticLambda0 occludedScene$$ExternalSyntheticLambda0 = new OccludedScene$$ExternalSyntheticLambda0(1);
        occludedScene$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.actionsViewModel$delegate = LazyKt__LazyJVMKt.lazy(occludedScene$$ExternalSyntheticLambda0);
        this.userActions = getActionsViewModel().getActions();
    }

    private final OccludedUserActionsViewModel getActionsViewModel() {
        return (OccludedUserActionsViewModel) this.actionsViewModel$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    @Override // com.android.systemui.scene.ui.composable.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.compose.animation.scene.ContentScope r11, androidx.compose.ui.Modifier r12, androidx.compose.runtime.Composer r13, int r14) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.occluded.ui.composable.OccludedScene.Content(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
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
            boolean r0 = r6 instanceof com.android.systemui.occluded.ui.composable.OccludedScene.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.occluded.ui.composable.OccludedScene$onActivated$1 r0 = (com.android.systemui.occluded.ui.composable.OccludedScene.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.occluded.ui.composable.OccludedScene$onActivated$1 r0 = new com.android.systemui.occluded.ui.composable.OccludedScene$onActivated$1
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
            com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel r5 = r5.getActionsViewModel()
            r0.label = r4
            java.lang.Object r5 = r5.activate(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.occluded.ui.composable.OccludedScene.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
