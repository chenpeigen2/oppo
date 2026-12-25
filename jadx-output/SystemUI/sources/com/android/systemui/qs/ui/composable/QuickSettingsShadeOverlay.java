package com.android.systemui.qs.ui.composable;

import com.android.compose.animation.scene.OverlayKey;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.ui.composable.Overlay;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsShadeOverlay implements Overlay {
    private final Lazy actionsViewModel$delegate;
    private final QuickSettingsShadeOverlayActionsViewModel.Factory actionsViewModelFactory;
    private final QuickSettingsShadeOverlayContentViewModel.Factory contentViewModelFactory;
    private final OverlayKey key = Overlays.QuickSettingsShade;
    private final dagger.Lazy notificationStackScrollView;
    private final NotificationsPlaceholderViewModel.Factory notificationsPlaceholderViewModelFactory;
    private final QuickSettingsContainerViewModel.Factory quickSettingsContainerViewModelFactory;
    private final Flow userActions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlay$activate$1, reason: invalid class name */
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
            return QuickSettingsShadeOverlay.this.activate(this);
        }
    }

    public QuickSettingsShadeOverlay(QuickSettingsShadeOverlayActionsViewModel.Factory factory, QuickSettingsShadeOverlayContentViewModel.Factory factory2, QuickSettingsContainerViewModel.Factory factory3, dagger.Lazy lazy, NotificationsPlaceholderViewModel.Factory factory4) {
        this.actionsViewModelFactory = factory;
        this.contentViewModelFactory = factory2;
        this.quickSettingsContainerViewModelFactory = factory3;
        this.notificationStackScrollView = lazy;
        this.notificationsPlaceholderViewModelFactory = factory4;
        QuickSettingsShadeOverlay$$ExternalSyntheticLambda2 quickSettingsShadeOverlay$$ExternalSyntheticLambda2 = new QuickSettingsShadeOverlay$$ExternalSyntheticLambda2(1);
        quickSettingsShadeOverlay$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.actionsViewModel$delegate = LazyKt__LazyJVMKt.lazy(quickSettingsShadeOverlay$$ExternalSyntheticLambda2);
        this.userActions = getActionsViewModel().getActions();
    }

    private final QuickSettingsShadeOverlayActionsViewModel getActionsViewModel() {
        return (QuickSettingsShadeOverlayActionsViewModel) this.actionsViewModel$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d7  */
    @Override // com.android.systemui.scene.ui.composable.Overlay
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.compose.animation.scene.ContentScope r27, androidx.compose.ui.Modifier r28, androidx.compose.runtime.Composer r29, int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlay.Content(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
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
            boolean r0 = r6 instanceof com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlay.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlay$activate$1 r0 = (com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlay.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlay$activate$1 r0 = new com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlay$activate$1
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
            com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel r5 = r5.getActionsViewModel()
            r0.label = r4
            java.lang.Object r5 = r5.activate(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlay.activate(kotlin.coroutines.Continuation):java.lang.Object");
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
