package com.android.systemui.notifications.ui.composable;

import com.android.compose.animation.scene.OverlayKey;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenElements;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel;
import com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel;
import com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.ui.composable.Overlay;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationsShadeOverlay implements Overlay {
    private final Lazy actionsViewModel$delegate;
    private final NotificationsShadeOverlayActionsViewModel.Factory actionsViewModelFactory;
    private final NotificationsShadeOverlayContentViewModel.Factory contentViewModelFactory;
    private final InteractionJankMonitor jankMonitor;
    private final OverlayKey key = Overlays.NotificationsShade;
    private final LockscreenElements lockscreenElements;
    private final NotificationRulesParentViewModel.Factory notificationRulesParentViewModelFactory;
    private final SaveableSession shadeSession;
    private final dagger.Lazy stackScrollView;
    private final Flow userActions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay$activate$1, reason: invalid class name */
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
            return NotificationsShadeOverlay.this.activate(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01c9  */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$YREzuf2OSIcldhHDyZkLq9La518(boolean r24, float r25, com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay r26, com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel r27, com.android.compose.animation.scene.ContentScope r28, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r29, androidx.compose.runtime.Composer r30, int r31) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay.$r8$lambda$YREzuf2OSIcldhHDyZkLq9La518(boolean, float, com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay, com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel, com.android.compose.animation.scene.ContentScope, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public NotificationsShadeOverlay(NotificationsShadeOverlayActionsViewModel.Factory factory, NotificationsShadeOverlayContentViewModel.Factory factory2, NotificationRulesParentViewModel.Factory factory3, LockscreenElements lockscreenElements, SaveableSession saveableSession, dagger.Lazy lazy, InteractionJankMonitor interactionJankMonitor) {
        this.actionsViewModelFactory = factory;
        this.contentViewModelFactory = factory2;
        this.notificationRulesParentViewModelFactory = factory3;
        this.lockscreenElements = lockscreenElements;
        this.shadeSession = saveableSession;
        this.stackScrollView = lazy;
        this.jankMonitor = interactionJankMonitor;
        NotificationsShadeOverlay$$ExternalSyntheticLambda0 notificationsShadeOverlay$$ExternalSyntheticLambda0 = new NotificationsShadeOverlay$$ExternalSyntheticLambda0(1);
        notificationsShadeOverlay$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.actionsViewModel$delegate = LazyKt__LazyJVMKt.lazy(notificationsShadeOverlay$$ExternalSyntheticLambda0);
        this.userActions = getActionsViewModel().getActions();
    }

    private final NotificationsShadeOverlayActionsViewModel getActionsViewModel() {
        return (NotificationsShadeOverlayActionsViewModel) this.actionsViewModel$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d8  */
    @Override // com.android.systemui.scene.ui.composable.Overlay
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.compose.animation.scene.ContentScope r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay.Content(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.scene.ui.composable.Overlay, com.android.systemui.lifecycle.Activatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object activate(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay$activate$1 r0 = (com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay$activate$1 r0 = new com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay$activate$1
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
            com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel r5 = r5.getActionsViewModel()
            r0.label = r4
            java.lang.Object r5 = r5.activate(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay.activate(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.scene.ui.composable.Overlay
    public boolean getAlwaysCompose() {
        return false;
    }

    @Override // com.android.systemui.scene.ui.composable.Overlay
    public OverlayKey getKey() {
        return this.key;
    }

    @Override // com.android.systemui.scene.ui.composable.Overlay, com.android.systemui.scene.ui.composable.ActionableContent
    public Flow getUserActions() {
        return this.userActions;
    }
}
