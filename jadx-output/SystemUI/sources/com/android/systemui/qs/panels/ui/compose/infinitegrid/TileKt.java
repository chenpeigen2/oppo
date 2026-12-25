package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.Alignment;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.panels.ui.viewmodel.IconProvider;
import com.android.systemui.qs.tileimpl.QSTileImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TileKt {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LargeStaticTile(com.android.systemui.qs.panels.ui.viewmodel.TileUiState r24, com.android.systemui.qs.panels.ui.viewmodel.IconProvider r25, androidx.compose.ui.Modifier r26, kotlin.jvm.functions.Function0 r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.LargeStaticTile(com.android.systemui.qs.panels.ui.viewmodel.TileUiState, com.android.systemui.qs.panels.ui.viewmodel.IconProvider, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SmallStaticTile(com.android.systemui.qs.panels.ui.viewmodel.TileUiState r22, com.android.systemui.qs.panels.ui.viewmodel.IconProvider r23, androidx.compose.ui.Modifier r24, kotlin.jvm.functions.Function0 r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.SmallStaticTile(com.android.systemui.qs.panels.ui.viewmodel.TileUiState, com.android.systemui.qs.panels.ui.viewmodel.IconProvider, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0293 A[Catch: all -> 0x045a, TryCatch #0 {all -> 0x045a, blocks: (B:130:0x01ac, B:132:0x01b6, B:133:0x01bf, B:135:0x01d6, B:136:0x01d9, B:140:0x01ea, B:142:0x01f7, B:145:0x0207, B:149:0x0230, B:151:0x0236, B:154:0x0246, B:156:0x026c, B:158:0x0270, B:167:0x0284, B:169:0x028b, B:172:0x02a3, B:174:0x02fb, B:175:0x0302, B:177:0x0306, B:179:0x0360, B:183:0x036b, B:184:0x0394, B:186:0x03cf, B:188:0x03e4, B:189:0x03f1, B:185:0x03bc, B:171:0x0293, B:153:0x023e, B:144:0x01ff), top: B:202:0x01ac }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Tile(com.android.compose.animation.scene.ContentScope r42, final com.android.systemui.qs.panels.ui.viewmodel.TileViewModel r43, final boolean r44, final kotlin.jvm.functions.Function0 r45, final kotlinx.coroutines.CoroutineScope r46, com.android.systemui.qs.panels.ui.compose.BounceableInfo r47, com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.Factory r48, androidx.compose.ui.Modifier r49, kotlin.jvm.functions.Function0 r50, kotlin.jvm.functions.Function1 r51, final com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel r52, boolean r53, androidx.compose.runtime.Composer r54, int r55, int r56, int r57) {
        /*
            Method dump skipped, instructions count: 1191
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.Tile(com.android.compose.animation.scene.ContentScope, com.android.systemui.qs.panels.ui.viewmodel.TileViewModel, boolean, kotlin.jvm.functions.Function0, kotlinx.coroutines.CoroutineScope, com.android.systemui.qs.panels.ui.compose.BounceableInfo, com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$Factory, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel, boolean, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TileContainer(kotlin.jvm.functions.Function0 r19, kotlin.jvm.functions.Function0 r20, com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState r21, boolean r22, boolean r23, androidx.compose.foundation.interaction.MutableInteractionSource r24, androidx.compose.ui.Modifier r25, kotlin.jvm.functions.Function3 r26, androidx.compose.runtime.Composer r27, int r28, int r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.TileContainer(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState, boolean, boolean, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TileExpandable(com.android.systemui.animation.Expandable r18, kotlin.jvm.functions.Function0 r19, androidx.compose.ui.graphics.Shape r20, kotlin.jvm.functions.Function0 r21, com.android.systemui.haptics.msdl.qs.TileHapticsViewModel r22, androidx.compose.ui.Modifier r23, kotlin.jvm.functions.Function3 r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.TileExpandable(com.android.systemui.animation.Expandable, kotlin.jvm.functions.Function0, androidx.compose.ui.graphics.Shape, kotlin.jvm.functions.Function0, com.android.systemui.haptics.msdl.qs.TileHapticsViewModel, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    public static final Icon getTileIcon(Context context, IconProvider iconProvider) {
        QSTile.Icon icon = iconProvider.getIcon();
        return icon != null ? icon instanceof QSTileImpl.ResourceIcon ? new Icon.Resource(((QSTileImpl.ResourceIcon) icon).getResId(), null) : new Icon.Loaded(icon.getDrawable(context), (ContentDescription) null, (Integer) null, 12) : new Icon.Resource(R.drawable.ic_error_outline, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier tileCombinedClickable(androidx.compose.ui.Modifier r13, kotlin.jvm.functions.Function0 r14, kotlin.jvm.functions.Function0 r15, com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState r16, androidx.compose.foundation.interaction.MutableInteractionSource r17, boolean r18, boolean r19, androidx.compose.runtime.Composer r20, int r21) {
        /*
            r0 = r16
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L19
            r5 = -1
            java.lang.String r6 = "com.android.systemui.qs.panels.ui.compose.infinitegrid.tileCombinedClickable (Tile.kt:482)"
            r7 = 1234694055(0x4997efa7, float:1244660.9)
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r4, r5, r6)
        L19:
            r5 = 6
            if (r1 == 0) goto L2f
            if (r2 == 0) goto L2f
            r6 = 1130023746(0x435acb42, float:218.79398)
            r3.startReplaceGroup(r6)
            com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults r6 = com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.INSTANCE
            java.lang.String r5 = r6.longPressLabelMoreDetails(r3, r5)
        L2a:
            r3.endReplaceGroup()
            r8 = r5
            goto L3c
        L2f:
            r6 = 1130024799(0x435acf5f, float:218.81004)
            r3.startReplaceGroup(r6)
            com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults r6 = com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.INSTANCE
            java.lang.String r5 = r6.longPressLabelSettings(r3, r5)
            goto L2a
        L3c:
            java.lang.String r7 = r0.getClickLabel()
            r12 = 37
            r6 = r13
            r11 = r14
            r9 = r15
            r10 = r17
            androidx.compose.ui.Modifier r13 = androidx.compose.foundation.ClickableKt.m165combinedClickablehoGz1lA$default(r6, r7, r8, r9, r10, r11, r12)
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r4
            r15 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 ^ r15
            r5 = 131072(0x20000, float:1.83671E-40)
            r6 = 1
            r7 = 0
            if (r14 <= r5) goto L5d
            boolean r14 = r3.changed(r1)
            if (r14 != 0) goto L61
        L5d:
            r14 = r4 & r15
            if (r14 != r5) goto L63
        L61:
            r14 = r6
            goto L64
        L63:
            r14 = r7
        L64:
            r15 = 3670016(0x380000, float:5.142788E-39)
            r15 = r15 & r4
            r5 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 ^ r5
            r8 = 1048576(0x100000, float:1.469368E-39)
            if (r15 <= r8) goto L74
            boolean r15 = r3.changed(r2)
            if (r15 != 0) goto L78
        L74:
            r15 = r4 & r5
            if (r15 != r8) goto L7a
        L78:
            r15 = r6
            goto L7b
        L7a:
            r15 = r7
        L7b:
            r14 = r14 | r15
            r15 = r4 & 7168(0x1c00, float:1.0045E-41)
            r15 = r15 ^ 3072(0xc00, float:4.305E-42)
            r5 = 2048(0x800, float:2.87E-42)
            if (r15 <= r5) goto L8a
            boolean r15 = r3.changed(r0)
            if (r15 != 0) goto L90
        L8a:
            r15 = r4 & 3072(0xc00, float:4.305E-42)
            if (r15 != r5) goto L8f
            goto L90
        L8f:
            r6 = r7
        L90:
            r14 = r14 | r6
            java.lang.Object r15 = r3.rememberedValue()
            if (r14 != 0) goto L9f
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r15 != r14) goto Lb0
        L9f:
            com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt$$ExternalSyntheticLambda13 r15 = new com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt$$ExternalSyntheticLambda13
            r15.<init>()
            r15.f$0 = r1
            r15.f$1 = r2
            r15.f$2 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r15)
        Lb0:
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            androidx.compose.ui.Modifier r13 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r13, r7, r15)
            if (r1 == 0) goto Lcc
            androidx.compose.ui.Modifier$Companion r14 = androidx.compose.ui.Modifier.Companion
            com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt$tileCombinedClickable$2$1 r15 = new com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt$tileCombinedClickable$2$1
            r15.<init>()
            r15.$accessibilityUiState = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r14, r7, r15)
            androidx.compose.ui.Modifier r13 = r13.then(r14)
        Lcc:
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto Ld5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld5:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.tileCombinedClickable(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState, androidx.compose.foundation.interaction.MutableInteractionSource, boolean, boolean, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }

    public static final Arrangement.Horizontal tileHorizontalArrangement() {
        return Arrangement.INSTANCE.m385spacedByD5KLDUw(CommonTileDefaults.INSTANCE.m6445getTileArrangementPaddingD9Ej5fM(), Alignment.Companion.getStart());
    }
}
