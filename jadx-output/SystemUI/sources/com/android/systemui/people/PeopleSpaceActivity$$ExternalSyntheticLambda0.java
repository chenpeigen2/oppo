package com.android.systemui.people;

import com.android.systemui.people.ui.viewmodel.PeopleViewModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceActivity$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PeopleViewModel f$0;
    public /* synthetic */ PeopleSpaceActivity f$1;

    public /* synthetic */ PeopleSpaceActivity$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
        /*
            r12 = this;
            int r0 = r12.$r8$classId
            r1 = -1
            r2 = -566938192(0xffffffffde3535b0, float:-3.264384E18)
            r3 = 0
            r4 = 2
            r5 = 1
            switch(r0) {
                case 0: goto L71;
                default: goto Lc;
            }
        Lc:
            com.android.systemui.people.ui.viewmodel.PeopleViewModel r6 = r12.f$0
            com.android.systemui.people.PeopleSpaceActivity r12 = r12.f$1
            r9 = r13
            androidx.compose.runtime.Composer r9 = (androidx.compose.runtime.Composer) r9
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r13 = r14.intValue()
            com.android.systemui.people.PeopleSpaceActivity$Companion r14 = com.android.systemui.people.PeopleSpaceActivity.Companion
            r14 = r13 & 3
            if (r14 == r4) goto L20
            r3 = r5
        L20:
            r14 = r13 & 1
            boolean r14 = r9.shouldExecute(r3, r14)
            if (r14 == 0) goto L6b
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L33
            java.lang.String r14 = "com.android.systemui.people.PeopleSpaceActivity.onCreate.<anonymous>.<anonymous> (PeopleSpaceActivity.kt:80)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r13, r1, r14)
        L33:
            boolean r13 = r9.changedInstance(r12)
            java.lang.Object r14 = r9.rememberedValue()
            if (r13 != 0) goto L45
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r14 != r13) goto L52
        L45:
            com.android.systemui.people.PeopleSpaceActivity$$ExternalSyntheticLambda2 r14 = new com.android.systemui.people.PeopleSpaceActivity$$ExternalSyntheticLambda2
            r14.<init>()
            r14.f$0 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r14)
        L52:
            r7 = r14
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = com.android.systemui.compose.modifiers.SysuiTestTagKt.sysUiResTagContainer(r12)
            r10 = 384(0x180, float:5.38E-43)
            r11 = 0
            com.android.systemui.people.ui.compose.PeopleScreenKt.PeopleScreen(r6, r7, r8, r9, r10, r11)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L6e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L6e
        L6b:
            r9.skipToGroupEnd()
        L6e:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L71:
            com.android.systemui.people.ui.viewmodel.PeopleViewModel r0 = r12.f$0
            com.android.systemui.people.PeopleSpaceActivity r12 = r12.f$1
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r14 = r14.intValue()
            com.android.systemui.people.PeopleSpaceActivity$Companion r6 = com.android.systemui.people.PeopleSpaceActivity.Companion
            r6 = r14 & 3
            if (r6 == r4) goto L85
            r4 = r5
            goto L86
        L85:
            r4 = r3
        L86:
            r6 = r14 & 1
            boolean r4 = r13.shouldExecute(r4, r6)
            if (r4 == 0) goto Lbd
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L9c
            r4 = 1140881722(0x4400793a, float:513.89417)
            java.lang.String r6 = "com.android.systemui.people.PeopleSpaceActivity.onCreate.<anonymous> (PeopleSpaceActivity.kt:79)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r14, r1, r6)
        L9c:
            com.android.systemui.people.PeopleSpaceActivity$$ExternalSyntheticLambda0 r14 = new com.android.systemui.people.PeopleSpaceActivity$$ExternalSyntheticLambda0
            r14.<init>(r5)
            r14.f$0 = r0
            r14.f$1 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r12 = 54
            androidx.compose.runtime.internal.ComposableLambda r12 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r5, r14, r13, r12)
            r14 = 48
            com.android.compose.theme.PlatformThemeKt.PlatformTheme(r3, r12, r13, r14, r5)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto Lc0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lc0
        Lbd:
            r13.skipToGroupEnd()
        Lc0:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.people.PeopleSpaceActivity$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
