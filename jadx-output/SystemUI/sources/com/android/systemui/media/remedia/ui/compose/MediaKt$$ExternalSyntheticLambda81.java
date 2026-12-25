package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.Modifier;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda81 implements Function3 {
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$0;
    public /* synthetic */ Expandable f$1;
    public /* synthetic */ MediaPresentationStyle f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Modifier f$4;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19, java.lang.Object r20) {
        /*
            r17 = this;
            r0 = r17
            com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1 r1 = r0.f$0
            com.android.systemui.animation.Expandable r2 = r0.f$1
            com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r3 = r0.f$2
            kotlin.jvm.functions.Function0 r4 = r0.f$3
            androidx.compose.ui.Modifier r0 = r0.f$4
            r5 = r18
            com.android.compose.animation.scene.ContentScope r5 = (com.android.compose.animation.scene.ContentScope) r5
            r5 = r19
            androidx.compose.runtime.Composer r5 = (androidx.compose.runtime.Composer) r5
            r6 = r20
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r7 = r6 & 17
            r8 = 16
            r9 = 0
            if (r7 == r8) goto L25
            r7 = 1
            goto L26
        L25:
            r7 = r9
        L26:
            r8 = r6 & 1
            boolean r7 = r5.shouldExecute(r7, r8)
            if (r7 == 0) goto Lda
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L3d
            r7 = -1
            java.lang.String r8 = "com.android.systemui.media.remedia.ui.compose.Card.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Media.kt:495)"
            r10 = -728657855(0xffffffffd4919041, float:-5.0015235E12)
            androidx.compose.runtime.ComposerKt.traceEventStart(r10, r6, r7, r8)
        L3d:
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            boolean r6 = r5.changed(r1)
            boolean r7 = r5.changedInstance(r2)
            r6 = r6 | r7
            java.lang.Object r7 = r5.rememberedValue()
            if (r6 != 0) goto L56
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto L66
        L56:
            com.android.systemui.media.remedia.ui.compose.MediaKt$$ExternalSyntheticLambda3 r7 = new com.android.systemui.media.remedia.ui.compose.MediaKt$$ExternalSyntheticLambda3
            r6 = 2
            r7.<init>(r6)
            r7.f$0 = r1
            r7.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r7)
        L66:
            r15 = r7
            kotlin.jvm.functions.Function0 r15 = (kotlin.jvm.functions.Function0) r15
            r16 = 15
            r12 = 0
            r13 = 0
            r14 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.ClickableKt.m161clickableoSLSa3U$default(r11, r12, r13, r14, r15, r16)
            int r2 = r3.ordinal()
            boolean r2 = r5.changed(r2)
            boolean r6 = r5.changed(r4)
            r2 = r2 | r6
            java.lang.Object r6 = r5.rememberedValue()
            if (r2 != 0) goto L8d
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r6 != r2) goto L9c
        L8d:
            com.android.systemui.media.remedia.ui.compose.MediaKt$$ExternalSyntheticLambda8 r6 = new com.android.systemui.media.remedia.ui.compose.MediaKt$$ExternalSyntheticLambda8
            r6.<init>(r9)
            r6.f$0 = r3
            r6.f$1 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r6)
        L9c:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.ui.Modifier r1 = com.android.compose.modifiers.SizeKt.height(r1, r6)
            com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r2 = com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle.Compact
            if (r3 != r2) goto Lc2
            r2 = -680070120(0xffffffffd776f418, float:-2.7152824E14)
            r5.startReplaceGroup(r2)
            androidx.compose.material3.MaterialTheme r2 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r2 = r2.getColorScheme(r5, r9)
            long r2 = r2.m1191getSurfaceContainer0d7_KjU()
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.BackgroundKt.m139backgroundbw27NRU$default(r11, r2)
            androidx.compose.ui.Modifier r1 = r1.then(r2)
        Lbe:
            r5.endReplaceGroup()
            goto Lc9
        Lc2:
            r2 = -702331871(0xffffffffd6234421, float:-4.487825E13)
            r5.startReplaceGroup(r2)
            goto Lbe
        Lc9:
            androidx.compose.ui.Modifier r0 = r0.then(r1)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r5, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Ldd
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Ldd
        Lda:
            r5.skipToGroupEnd()
        Ldd:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt$$ExternalSyntheticLambda81.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
