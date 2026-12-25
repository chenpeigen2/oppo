package androidx.compose.material3;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda24 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ SearchBarState f$1;
    public /* synthetic */ Shape f$2;
    public /* synthetic */ SearchBarColors f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Function2 f$6;

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r17, java.lang.Object r18) {
        /*
            r16 = this;
            r0 = r16
            androidx.compose.ui.Modifier r1 = r0.f$0
            androidx.compose.material3.SearchBarState r2 = r0.f$1
            androidx.compose.ui.graphics.Shape r4 = r0.f$2
            androidx.compose.material3.SearchBarColors r3 = r0.f$3
            float r9 = r0.f$4
            float r10 = r0.f$5
            kotlin.jvm.functions.Function2 r12 = r0.f$6
            r13 = r17
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            r0 = r18
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r5 = r0 & 3
            r6 = 2
            r7 = 0
            if (r5 == r6) goto L24
            r5 = 1
            goto L25
        L24:
            r5 = r7
        L25:
            r6 = r0 & 1
            boolean r5 = r13.shouldExecute(r5, r6)
            if (r5 == 0) goto L7f
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L3c
            r5 = -1
            java.lang.String r6 = "androidx.compose.material3.SearchBar.<anonymous> (SearchBar.kt:267)"
            r8 = -615762271(0xffffffffdb4c36a1, float:-5.748096E16)
            androidx.compose.runtime.ComposerKt.traceEventStart(r8, r0, r5, r6)
        L3c:
            boolean r0 = r13.changed(r2)
            java.lang.Object r5 = r13.rememberedValue()
            if (r0 != 0) goto L4e
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto L5b
        L4e:
            androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda55 r5 = new androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda55
            r5.<init>(r7)
            r5.f$0 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r5)
        L5b:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r1, r5)
            long r5 = r3.m1563getContainerColor0d7_KjU()
            long r1 = r3.m1563getContainerColor0d7_KjU()
            long r7 = androidx.compose.material3.ColorSchemeKt.m1205contentColorForek8zF_U(r1, r13, r7)
            r14 = 0
            r15 = 64
            r11 = 0
            r3 = r0
            androidx.compose.material3.SurfaceKt.m1638SurfaceT9BRK9s(r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L82
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L82
        L7f:
            r13.skipToGroupEnd()
        L82:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda24.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
