package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import androidx.compose.runtime.State;
import com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShareContentListKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ State f$0;
    public /* synthetic */ TargetsViewModel f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r15, java.lang.Object r16) {
        /*
            r14 = this;
            androidx.compose.runtime.State r0 = r14.f$0
            com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel r14 = r14.f$1
            r11 = r15
            androidx.compose.runtime.Composer r11 = (androidx.compose.runtime.Composer) r11
            r1 = r16
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r3 = 2
            if (r2 == r3) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            r3 = r1 & 1
            boolean r2 = r11.shouldExecute(r2, r3)
            if (r2 == 0) goto L83
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L2e
            r2 = -1
            java.lang.String r3 = "com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentList.<anonymous> (ShareContentList.kt:65)"
            r4 = 1727946917(0x66fe60a5, float:6.0063193E23)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L2e:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            java.lang.String r2 = "ShareContentList"
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.platform.TestTagKt.testTag(r1, r2)
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            r3 = 1073741824(0x40000000, float:2.0)
            float r3 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r3)
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r5 = r2.m384spacedBy0680j_4(r3)
            boolean r2 = r11.changed(r0)
            boolean r3 = r11.changedInstance(r14)
            r2 = r2 | r3
            java.lang.Object r3 = r11.rememberedValue()
            if (r2 != 0) goto L59
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L68
        L59:
            com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentListKt$$ExternalSyntheticLambda2 r3 = new com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentListKt$$ExternalSyntheticLambda2
            r3.<init>()
            r3.f$0 = r0
            r3.f$1 = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r3)
        L68:
            r10 = r3
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r12 = 24582(0x6006, float:3.4447E-41)
            r13 = 494(0x1ee, float:6.92E-43)
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L86
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L86
        L83:
            r11.skipToGroupEnd()
        L86:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentListKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
