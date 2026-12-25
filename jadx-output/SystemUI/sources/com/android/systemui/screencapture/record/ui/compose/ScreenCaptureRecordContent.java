package com.android.systemui.screencapture.record.ui.compose;

import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordViewModel;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureRecordContent implements ScreenCaptureContent {
    private final Lazy largeScreenCaptureContent;
    private final ScreenCaptureRecordViewModel.Factory screenCaptureRecordViewModelFactory;
    private final Lazy smallScreenCaptureRecordContent;

    public ScreenCaptureRecordContent(ScreenCaptureRecordViewModel.Factory factory, Lazy lazy, Lazy lazy2) {
        this.screenCaptureRecordViewModelFactory = factory;
        this.largeScreenCaptureContent = lazy;
        this.smallScreenCaptureRecordContent = lazy2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    @Override // com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(androidx.compose.runtime.Composer r10, int r11) {
        /*
            r9 = this;
            r0 = 1513138999(0x5a30ab37, float:1.2431962E16)
            androidx.compose.runtime.Composer r5 = r10.startRestartGroup(r0)
            r10 = r11 & 6
            r1 = 2
            if (r10 != 0) goto L20
            r10 = r11 & 8
            if (r10 != 0) goto L15
            boolean r10 = r5.changed(r9)
            goto L19
        L15:
            boolean r10 = r5.changedInstance(r9)
        L19:
            if (r10 == 0) goto L1d
            r10 = 4
            goto L1e
        L1d:
            r10 = r1
        L1e:
            r10 = r10 | r11
            goto L21
        L20:
            r10 = r11
        L21:
            r2 = r10 & 3
            r8 = 0
            if (r2 == r1) goto L28
            r1 = 1
            goto L29
        L28:
            r1 = r8
        L29:
            r2 = r10 & 1
            boolean r1 = r5.shouldExecute(r1, r2)
            if (r1 == 0) goto Lb2
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L3d
            r1 = -1
            java.lang.String r2 = "com.android.systemui.screencapture.record.ui.compose.ScreenCaptureRecordContent.Content (ScreenCaptureRecordContent.kt:40)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r1, r2)
        L3d:
            boolean r10 = r5.changedInstance(r9)
            java.lang.Object r0 = r5.rememberedValue()
            if (r10 != 0) goto L4f
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L5c
        L4f:
            com.android.systemui.screencapture.record.ui.compose.ScreenCaptureRecordContent$$ExternalSyntheticLambda0 r0 = new com.android.systemui.screencapture.record.ui.compose.ScreenCaptureRecordContent$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r0)
        L5c:
            r4 = r0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r6 = 6
            r7 = 6
            java.lang.String r1 = "ScreenCaptureRecordContent#ScreenCaptureRecordViewModel"
            r2 = 0
            r3 = 0
            java.lang.Object r10 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6, r7)
            com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordViewModel r10 = (com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordViewModel) r10
            boolean r0 = r10.isLargeScreen$2()
            boolean r0 = r5.changed(r0)
            java.lang.Object r1 = r5.rememberedValue()
            if (r0 != 0) goto L81
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto La3
        L81:
            boolean r10 = r10.isLargeScreen$2()
            if (r10 == 0) goto L94
            dagger.Lazy r10 = r9.largeScreenCaptureContent
            java.lang.Object r10 = r10.get()
            r10.getClass()
            com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent r10 = (com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent) r10
        L92:
            r1 = r10
            goto La0
        L94:
            dagger.Lazy r10 = r9.smallScreenCaptureRecordContent
            java.lang.Object r10 = r10.get()
            r10.getClass()
            com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent r10 = (com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent) r10
            goto L92
        La0:
            r5.updateRememberedValue(r1)
        La3:
            com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent r1 = (com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent) r1
            r1.Content(r5, r8)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Lb5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb5
        Lb2:
            r5.skipToGroupEnd()
        Lb5:
            androidx.compose.runtime.ScopeUpdateScope r10 = r5.endRestartGroup()
            if (r10 == 0) goto Lca
            com.android.systemui.screencapture.record.ui.compose.ScreenCaptureRecordContent$$ExternalSyntheticLambda1 r0 = new com.android.systemui.screencapture.record.ui.compose.ScreenCaptureRecordContent$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r9
            r0.f$1 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r0)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.ui.compose.ScreenCaptureRecordContent.Content(androidx.compose.runtime.Composer, int):void");
    }
}
