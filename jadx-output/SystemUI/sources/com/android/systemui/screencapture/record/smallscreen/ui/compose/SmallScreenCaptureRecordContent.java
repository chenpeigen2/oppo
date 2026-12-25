package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.view.Window;
import androidx.compose.animation.core.Transition;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel;
import com.oplus.transition.OplusAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmallScreenCaptureRecordContent implements ScreenCaptureContent {
    private final SmallScreenCaptureRecordViewModel.Factory viewModelFactory;
    private final Transition visibilityTransition;
    private final Window window;

    /* renamed from: $r8$lambda$hDi0MfBFU6ZJkl-InZE3HcU-B2k, reason: not valid java name */
    public static SmallScreenCaptureRecordContent$SetupWindow$lambda$53$lambda$52$$inlined$onDispose$1 m6614$r8$lambda$hDi0MfBFU6ZJklInZE3HcUB2k(SmallScreenCaptureRecordContent smallScreenCaptureRecordContent, String str) {
        Window window = smallScreenCaptureRecordContent.window;
        if (window != null) {
            window.addFlags(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION);
            smallScreenCaptureRecordContent.window.setTitle(str);
        }
        return new SmallScreenCaptureRecordContent$SetupWindow$lambda$53$lambda$52$$inlined$onDispose$1();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$qmgg3kO2jcIfoZ1j7mWAFfgXpsM(com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel r17, android.graphics.Region r18, android.view.ViewTreeObserver r19, com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent r20, android.graphics.Region r21, androidx.compose.runtime.Composer r22, int r23) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent.$r8$lambda$qmgg3kO2jcIfoZ1j7mWAFfgXpsM(com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel, android.graphics.Region, android.view.ViewTreeObserver, com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent, android.graphics.Region, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public SmallScreenCaptureRecordContent(Window window, Transition transition, SmallScreenCaptureRecordViewModel.Factory factory) {
        this.window = window;
        this.visibilityTransition = transition;
        this.viewModelFactory = factory;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02c7  */
    @Override // com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(androidx.compose.runtime.Composer r35, int r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent.Content(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void SetupWindow(java.lang.Integer r6, androidx.compose.runtime.Composer r7, int r8) {
        /*
            r5 = this;
            r0 = -873850983(0xffffffffcbea1799, float:-3.068293E7)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            r1 = r8 & 6
            if (r1 != 0) goto L16
            boolean r1 = r7.changed(r6)
            if (r1 == 0) goto L13
            r1 = 4
            goto L14
        L13:
            r1 = 2
        L14:
            r1 = r1 | r8
            goto L17
        L16:
            r1 = r8
        L17:
            r2 = r8 & 48
            if (r2 != 0) goto L27
            boolean r2 = r7.changedInstance(r5)
            if (r2 == 0) goto L24
            r2 = 32
            goto L26
        L24:
            r2 = 16
        L26:
            r1 = r1 | r2
        L27:
            r2 = r1 & 19
            r3 = 18
            r4 = 0
            if (r2 == r3) goto L30
            r2 = 1
            goto L31
        L30:
            r2 = r4
        L31:
            r3 = r1 & 1
            boolean r2 = r7.shouldExecute(r2, r3)
            if (r2 == 0) goto Lb6
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L45
            r2 = -1
            java.lang.String r3 = "com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent.SetupWindow (SmallScreenCaptureRecordContent.kt:396)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L45:
            r0 = 2131956147(0x7f1311b3, float:1.9548841E38)
            java.lang.String r0 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r0, r7, r4)
            if (r6 != 0) goto L58
            r1 = -1097635100(0xffffffffbe936ae4, float:-0.2879249)
            r7.startReplaceGroup(r1)
            r7.endReplaceGroup()
            goto L7f
        L58:
            r2 = -1097591049(0xffffffffbe9416f7, float:-0.2892377)
            r7.startReplaceGroup(r2)
            int r2 = r6.intValue()
            r1 = r1 & 14
            java.lang.String r1 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r2, r7, r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = ". "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            r7.endReplaceGroup()
        L7f:
            android.view.Window r1 = r5.window
            boolean r2 = r7.changedInstance(r5)
            boolean r3 = r7.changed(r0)
            r2 = r2 | r3
            java.lang.Object r3 = r7.rememberedValue()
            if (r2 != 0) goto L98
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto La7
        L98:
            com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent$$ExternalSyntheticLambda9 r3 = new com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent$$ExternalSyntheticLambda9
            r3.<init>()
            r3.f$0 = r5
            r3.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r3)
        La7:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.EffectsKt.DisposableEffect(r1, r0, r3, r7, r4)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb9
        Lb6:
            r7.skipToGroupEnd()
        Lb9:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto Ld0
            com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent$$ExternalSyntheticLambda10 r0 = new com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent$$ExternalSyntheticLambda10
            r0.<init>()
            r0.f$0 = r5
            r0.f$1 = r6
            r0.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateScope(r0)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent.SetupWindow(java.lang.Integer, androidx.compose.runtime.Composer, int):void");
    }
}
