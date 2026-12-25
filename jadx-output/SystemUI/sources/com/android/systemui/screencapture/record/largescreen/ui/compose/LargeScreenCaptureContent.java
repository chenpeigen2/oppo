package com.android.systemui.screencapture.record.largescreen.ui.compose;

import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LargeScreenCaptureContent implements ScreenCaptureContent {
    private final PreCaptureViewModel.Factory preCaptureViewModelFactory;

    public LargeScreenCaptureContent(PreCaptureViewModel.Factory factory) {
        this.preCaptureViewModelFactory = factory;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    @Override // com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(androidx.compose.runtime.Composer r10, int r11) {
        /*
            r9 = this;
            r0 = 1530527634(0x5b39ff92, float:5.2353873E16)
            androidx.compose.runtime.Composer r5 = r10.startRestartGroup(r0)
            r10 = r11 & 6
            r1 = 2
            r2 = 4
            if (r10 != 0) goto L21
            r10 = r11 & 8
            if (r10 != 0) goto L16
            boolean r10 = r5.changed(r9)
            goto L1a
        L16:
            boolean r10 = r5.changedInstance(r9)
        L1a:
            if (r10 == 0) goto L1e
            r10 = r2
            goto L1f
        L1e:
            r10 = r1
        L1f:
            r10 = r10 | r11
            goto L22
        L21:
            r10 = r11
        L22:
            r3 = r10 & 3
            r8 = 0
            r4 = 1
            if (r3 == r1) goto L2a
            r1 = r4
            goto L2b
        L2a:
            r1 = r8
        L2b:
            r3 = r10 & 1
            boolean r1 = r5.shouldExecute(r1, r3)
            if (r1 == 0) goto Lc0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L3f
            r1 = -1
            java.lang.String r3 = "com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent.Content (LargeScreenCaptureContent.kt:33)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r1, r3)
        L3f:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            java.lang.Object r0 = r5.consume(r0)
            android.content.Context r0 = (android.content.Context) r0
            int r0 = r0.getDisplayId()
            r1 = r10 & 14
            if (r1 == r2) goto L5d
            r10 = r10 & 8
            if (r10 == 0) goto L5c
            boolean r10 = r5.changedInstance(r9)
            if (r10 == 0) goto L5c
            goto L5d
        L5c:
            r4 = r8
        L5d:
            boolean r10 = r5.changed(r0)
            r10 = r10 | r4
            java.lang.Object r1 = r5.rememberedValue()
            if (r10 != 0) goto L70
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r1 != r10) goto L7f
        L70:
            com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent$$ExternalSyntheticLambda0 r1 = new com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent$$ExternalSyntheticLambda0
            r1.<init>()
            r1.f$0 = r9
            r1.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r1)
        L7f:
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r6 = 6
            r7 = 6
            java.lang.String r1 = "PreCaptureViewModel"
            r2 = 0
            r3 = 0
            java.lang.Object r10 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6, r7)
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel r10 = (com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel) r10
            boolean r0 = r10.isShowingUi()
            if (r0 == 0) goto Lad
            java.lang.Object r0 = r10.getRecordingIsNotStarted()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Lad
            r0 = 1958254303(0x74b896df, float:1.1699739E32)
            r5.startReplaceGroup(r0)
            com.android.systemui.screencapture.record.largescreen.ui.compose.PreCaptureUIKt.PreCaptureUI(r10, r5, r8)
            r5.endReplaceGroup()
            goto Lb6
        Lad:
            r10 = 576405390(0x225b3f8e, float:2.971368E-18)
            r5.startReplaceGroup(r10)
            r5.endReplaceGroup()
        Lb6:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Lc3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lc3
        Lc0:
            r5.skipToGroupEnd()
        Lc3:
            androidx.compose.runtime.ScopeUpdateScope r10 = r5.endRestartGroup()
            if (r10 == 0) goto Ld8
            com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent$$ExternalSyntheticLambda1 r0 = new com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r9
            r0.f$1 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r0)
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent.Content(androidx.compose.runtime.Composer, int):void");
    }
}
