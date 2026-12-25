package com.android.systemui.bouncer.ui.composable;

import com.android.compose.animation.scene.OverlayKey;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import com.android.systemui.bouncer.ui.viewmodel.BouncerUserActionsViewModel;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.ui.composable.Overlay;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerOverlay implements Overlay {
    private final Lazy actionsViewModel$delegate;
    private final BouncerUserActionsViewModel.Factory actionsViewModelFactory;
    private final BouncerOverlayContentViewModel.Factory contentViewModelFactory;
    private final SystemUIDialog.Factory dialogFactory;
    private final OverlayKey key = Overlays.Bouncer;
    private final Flow userActions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.composable.BouncerOverlay$activate$1, reason: invalid class name */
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
            return BouncerOverlay.this.activate(this);
        }
    }

    public BouncerOverlay(BouncerUserActionsViewModel.Factory factory, BouncerOverlayContentViewModel.Factory factory2, SystemUIDialog.Factory factory3) {
        this.actionsViewModelFactory = factory;
        this.contentViewModelFactory = factory2;
        this.dialogFactory = factory3;
        BouncerOverlay$$ExternalSyntheticLambda0 bouncerOverlay$$ExternalSyntheticLambda0 = new BouncerOverlay$$ExternalSyntheticLambda0(0);
        bouncerOverlay$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.actionsViewModel$delegate = LazyKt__LazyJVMKt.lazy(bouncerOverlay$$ExternalSyntheticLambda0);
        this.userActions = getActionsViewModel().getActions();
    }

    private final BouncerUserActionsViewModel getActionsViewModel() {
        return (BouncerUserActionsViewModel) this.actionsViewModel$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    @Override // com.android.systemui.scene.ui.composable.Overlay
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.compose.animation.scene.ContentScope r9, androidx.compose.ui.Modifier r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            r8 = this;
            r0 = -1825539677(0xffffffff933079a3, float:-2.2274295E-27)
            androidx.compose.runtime.Composer r5 = r11.startRestartGroup(r0)
            r11 = r12 & 6
            if (r11 != 0) goto L16
            boolean r11 = r5.changed(r9)
            if (r11 == 0) goto L13
            r11 = 4
            goto L14
        L13:
            r11 = 2
        L14:
            r11 = r11 | r12
            goto L17
        L16:
            r11 = r12
        L17:
            r1 = r12 & 48
            if (r1 != 0) goto L27
            boolean r1 = r5.changed(r10)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r11 = r11 | r1
        L27:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L37
            boolean r1 = r5.changedInstance(r8)
            if (r1 == 0) goto L34
            r1 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r1 = 128(0x80, float:1.8E-43)
        L36:
            r11 = r11 | r1
        L37:
            r1 = r11 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            r3 = 1
            if (r1 == r2) goto L40
            r1 = r3
            goto L41
        L40:
            r1 = 0
        L41:
            r2 = r11 & 1
            boolean r1 = r5.shouldExecute(r1, r2)
            if (r1 == 0) goto La0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L55
            r1 = -1
            java.lang.String r2 = "com.android.systemui.bouncer.ui.composable.BouncerOverlay.Content (BouncerOverlay.kt:93)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r1, r2)
        L55:
            boolean r0 = r5.changedInstance(r8)
            java.lang.Object r1 = r5.rememberedValue()
            if (r0 != 0) goto L67
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L74
        L67:
            com.android.systemui.bouncer.ui.composable.BouncerOverlay$$ExternalSyntheticLambda0 r1 = new com.android.systemui.bouncer.ui.composable.BouncerOverlay$$ExternalSyntheticLambda0
            r1.<init>(r3)
            r1.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r1)
        L74:
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r6 = 6
            r7 = 6
            java.lang.String r1 = "BouncerOverlay"
            r2 = 0
            r3 = 0
            java.lang.Object r0 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6, r7)
            r2 = r0
            com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r2 = (com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel) r2
            com.android.systemui.statusbar.phone.SystemUIDialog$Factory r3 = r8.dialogFactory
            com.android.systemui.bouncer.ui.composable.Bouncer$Elements r0 = com.android.systemui.bouncer.ui.composable.Bouncer$Elements.INSTANCE
            com.android.compose.animation.scene.ElementKey r0 = r0.getRoot()
            androidx.compose.ui.Modifier r4 = r9.element(r10, r0)
            r6 = r11 & 14
            r1 = r9
            com.android.systemui.bouncer.ui.composable.BouncerOverlayKt.BouncerOverlay(r1, r2, r3, r4, r5, r6)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto La4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La4
        La0:
            r1 = r9
            r5.skipToGroupEnd()
        La4:
            androidx.compose.runtime.ScopeUpdateScope r9 = r5.endRestartGroup()
            if (r9 == 0) goto Lbd
            com.android.systemui.bouncer.ui.composable.BouncerOverlay$$ExternalSyntheticLambda2 r11 = new com.android.systemui.bouncer.ui.composable.BouncerOverlay$$ExternalSyntheticLambda2
            r11.<init>()
            r11.f$0 = r8
            r11.f$1 = r1
            r11.f$2 = r10
            r11.f$3 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r11)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerOverlay.Content(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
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
            boolean r0 = r6 instanceof com.android.systemui.bouncer.ui.composable.BouncerOverlay.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.bouncer.ui.composable.BouncerOverlay$activate$1 r0 = (com.android.systemui.bouncer.ui.composable.BouncerOverlay.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bouncer.ui.composable.BouncerOverlay$activate$1 r0 = new com.android.systemui.bouncer.ui.composable.BouncerOverlay$activate$1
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
            com.android.systemui.bouncer.ui.viewmodel.BouncerUserActionsViewModel r5 = r5.getActionsViewModel()
            r0.label = r4
            java.lang.Object r5 = r5.activate(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerOverlay.activate(kotlin.coroutines.Continuation):java.lang.Object");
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
