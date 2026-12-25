package com.android.systemui.statusbar.quickactions.ui.compose;

import com.android.compose.animation.scene.OverlayKey;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.ui.composable.Overlay;
import com.android.systemui.statusbar.quickactions.ui.viewmodel.QuickActionOverlayViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class QuickActionsOverlay implements Overlay {
    private final OverlayKey key = Overlays.QuickActions;
    private final QuickActionOverlayViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.ui.compose.QuickActionsOverlay$activate$1, reason: invalid class name */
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
            return QuickActionsOverlay.this.activate(this);
        }
    }

    public QuickActionsOverlay(QuickActionOverlayViewModel.Factory factory) {
        this.viewModelFactory = factory;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016d  */
    @Override // com.android.systemui.scene.ui.composable.Overlay
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.compose.animation.scene.ContentScope r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.ui.compose.QuickActionsOverlay.Content(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.scene.ui.composable.Overlay, com.android.systemui.lifecycle.Activatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object activate(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.statusbar.quickactions.ui.compose.QuickActionsOverlay.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.statusbar.quickactions.ui.compose.QuickActionsOverlay$activate$1 r0 = (com.android.systemui.statusbar.quickactions.ui.compose.QuickActionsOverlay.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.quickactions.ui.compose.QuickActionsOverlay$activate$1 r0 = new com.android.systemui.statusbar.quickactions.ui.compose.QuickActionsOverlay$activate$1
            r0.<init>(r5)
        L18:
            java.lang.Object r4 = r0.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 == r3) goto L2c
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r2
        L2c:
            kotlin.ResultKt.throwOnFailure(r4)
            goto L3c
        L30:
            kotlin.ResultKt.throwOnFailure(r4)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            if (r4 != r5) goto L3c
            return r5
        L3c:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.ui.compose.QuickActionsOverlay.activate(kotlin.coroutines.Continuation):java.lang.Object");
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
    public /* bridge */ /* synthetic */ Flow getUserActions() {
        return super.getUserActions();
    }
}
