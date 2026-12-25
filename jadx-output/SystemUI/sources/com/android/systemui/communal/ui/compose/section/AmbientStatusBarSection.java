package com.android.systemui.communal.ui.compose.section;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.ambient.statusbar.dagger.AmbientStatusBarComponent;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AmbientStatusBarSection {
    private final AmbientStatusBarComponent.Factory factory;

    /* renamed from: $r8$lambda$-5W5yBPBwN4f9jmrrKNgI3FIB5c, reason: not valid java name */
    public static AmbientStatusBarView m5666$r8$lambda$5W5yBPBwN4f9jmrrKNgI3FIB5c(AmbientStatusBarSection ambientStatusBarSection, Context context) {
        AmbientStatusBarView ambientStatusBarView = (AmbientStatusBarView) LayoutInflater.from(context).inflate(R.layout.ambient_status_bar_view, (ViewGroup) new FrameLayout(context), false);
        ambientStatusBarView.setVisibility(0);
        ambientStatusBarSection.factory.create(ambientStatusBarView).getController().init();
        return ambientStatusBarView;
    }

    public AmbientStatusBarSection(AmbientStatusBarComponent.Factory factory) {
        this.factory = factory;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AmbientStatusBar(com.android.compose.animation.scene.ContentScope r9, androidx.compose.ui.Modifier r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            r8 = this;
            r0 = -1461877625(0xffffffffa8dd8487, float:-2.4593403E-14)
            androidx.compose.runtime.Composer r4 = r11.startRestartGroup(r0)
            r11 = r12 & 6
            if (r11 != 0) goto L16
            boolean r11 = r4.changed(r9)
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
            r1 = r13 & 1
            if (r1 == 0) goto L1e
            r11 = r11 | 48
            goto L2e
        L1e:
            r2 = r12 & 48
            if (r2 != 0) goto L2e
            boolean r2 = r4.changed(r10)
            if (r2 == 0) goto L2b
            r2 = 32
            goto L2d
        L2b:
            r2 = 16
        L2d:
            r11 = r11 | r2
        L2e:
            r2 = r12 & 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L48
            r2 = r12 & 512(0x200, float:7.17E-43)
            if (r2 != 0) goto L3d
            boolean r2 = r4.changed(r8)
            goto L41
        L3d:
            boolean r2 = r4.changedInstance(r8)
        L41:
            if (r2 == 0) goto L45
            r2 = r3
            goto L47
        L45:
            r2 = 128(0x80, float:1.8E-43)
        L47:
            r11 = r11 | r2
        L48:
            r2 = r11 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            r6 = 0
            r7 = 1
            if (r2 == r5) goto L52
            r2 = r7
            goto L53
        L52:
            r2 = r6
        L53:
            r5 = r11 & 1
            boolean r2 = r4.shouldExecute(r2, r5)
            if (r2 == 0) goto Lb2
            if (r1 == 0) goto L5f
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
        L5f:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L6b
            r1 = -1
            java.lang.String r2 = "com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection.AmbientStatusBar (AmbientStatusBarSection.kt:35)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r1, r2)
        L6b:
            r0 = r11 & 896(0x380, float:1.256E-42)
            if (r0 == r3) goto L79
            r11 = r11 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L7a
            boolean r11 = r4.changedInstance(r8)
            if (r11 == 0) goto L7a
        L79:
            r6 = r7
        L7a:
            java.lang.Object r11 = r4.rememberedValue()
            if (r6 != 0) goto L88
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r11 != r0) goto L95
        L88:
            com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection$$ExternalSyntheticLambda0 r11 = new com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection$$ExternalSyntheticLambda0
            r11.<init>()
            r11.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r11)
        L95:
            r1 = r11
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            com.android.systemui.communal.ui.compose.Communal$Elements r11 = com.android.systemui.communal.ui.compose.Communal$Elements.INSTANCE
            com.android.compose.animation.scene.ElementKey r11 = r11.getStatusBar()
            androidx.compose.ui.Modifier r2 = r9.element(r10, r11)
            r5 = 0
            r6 = 4
            r3 = 0
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r1, r2, r3, r4, r5, r6)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto Lb5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb5
        Lb2:
            r4.skipToGroupEnd()
        Lb5:
            androidx.compose.runtime.ScopeUpdateScope r11 = r4.endRestartGroup()
            if (r11 == 0) goto Ld0
            com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection$$ExternalSyntheticLambda1 r0 = new com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r8
            r0.f$1 = r9
            r0.f$2 = r10
            r0.f$3 = r12
            r0.f$4 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateScope(r0)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection.AmbientStatusBar(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
