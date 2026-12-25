package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleBarnKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;

    public /* synthetic */ BundleBarnKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            int r0 = r9.$r8$classId
            r1 = 1
            switch(r0) {
                case 0: goto L1b;
                default: goto L6;
            }
        L6:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r9.f$1
            kotlin.jvm.functions.Function0 r9 = r9.f$0
            androidx.compose.runtime.Composer r10 = (androidx.compose.runtime.Composer) r10
            java.lang.Integer r11 = (java.lang.Integer) r11
            r11.getClass()
            int r11 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r1)
            com.android.systemui.statusbar.notification.collection.render.BundleBarnKt.HeaderComposeViewContent(r0, r9, r10, r11)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L1b:
            kotlin.jvm.functions.Function0 r3 = r9.f$0
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r9 = r9.f$1
            r4 = r10
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            r11 = r10 & 3
            r7 = 0
            r8 = 2
            if (r11 == r8) goto L2f
            goto L30
        L2f:
            r1 = r7
        L30:
            r11 = r10 & 1
            boolean r11 = r4.shouldExecute(r1, r11)
            if (r11 == 0) goto L8c
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L47
            r11 = -1
            java.lang.String r0 = "com.android.systemui.statusbar.notification.collection.render.HeaderComposeViewContent.<anonymous> (BundleBarn.kt:193)"
            r1 = 388084862(0x1721b47e, float:5.224972E-25)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r11, r0)
        L47:
            r5 = 6
            r6 = 6
            java.lang.String r0 = "BundleHeaderViewModel"
            r1 = 0
            r2 = 0
            java.lang.Object r10 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r0, r1, r2, r3, r4, r5, r6)
            com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel r10 = (com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel) r10
            r11 = 0
            com.android.systemui.notifications.ui.composable.row.BundleHeaderKt.BundleHeader(r10, r11, r4, r7, r8)
            boolean r11 = r4.changedInstance(r9)
            boolean r0 = r4.changedInstance(r10)
            r11 = r11 | r0
            java.lang.Object r0 = r4.rememberedValue()
            if (r11 != 0) goto L6e
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r0 != r11) goto L7d
        L6e:
            com.android.systemui.statusbar.notification.collection.render.BundleBarnKt$$ExternalSyntheticLambda2 r0 = new com.android.systemui.statusbar.notification.collection.render.BundleBarnKt$$ExternalSyntheticLambda2
            r0.<init>()
            r0.f$0 = r9
            r0.f$1 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r0)
        L7d:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r10, r0, r4, r7)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L8f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8f
        L8c:
            r4.skipToGroupEnd()
        L8f:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.render.BundleBarnKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
