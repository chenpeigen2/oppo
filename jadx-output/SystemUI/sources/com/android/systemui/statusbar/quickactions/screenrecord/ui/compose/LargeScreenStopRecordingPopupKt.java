package com.android.systemui.statusbar.quickactions.screenrecord.ui.compose;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.PrimaryButtonKt;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class LargeScreenStopRecordingPopupKt {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LargeScreenStopRecordingPopup(com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel.LargeScreenStopRecordingPopupViewModel2 r17, androidx.compose.ui.Modifier r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
        /*
            r0 = r17
            r1 = r20
            r2 = r21
            r3 = 829814406(0x3175f686, float:3.5792325E-9)
            r4 = r19
            androidx.compose.runtime.Composer r14 = r4.startRestartGroup(r3)
            r4 = r1 & 6
            if (r4 != 0) goto L1e
            boolean r4 = r14.changedInstance(r0)
            if (r4 == 0) goto L1b
            r4 = 4
            goto L1c
        L1b:
            r4 = 2
        L1c:
            r4 = r4 | r1
            goto L1f
        L1e:
            r4 = r1
        L1f:
            r5 = r2 & 2
            if (r5 == 0) goto L28
            r4 = r4 | 48
        L25:
            r6 = r18
            goto L3a
        L28:
            r6 = r1 & 48
            if (r6 != 0) goto L25
            r6 = r18
            boolean r7 = r14.changed(r6)
            if (r7 == 0) goto L37
            r7 = 32
            goto L39
        L37:
            r7 = 16
        L39:
            r4 = r4 | r7
        L3a:
            r7 = r4 & 19
            r8 = 18
            r9 = 0
            r10 = 1
            if (r7 == r8) goto L44
            r7 = r10
            goto L45
        L44:
            r7 = r9
        L45:
            r8 = r4 & 1
            boolean r7 = r14.shouldExecute(r7, r8)
            if (r7 == 0) goto La7
            if (r5 == 0) goto L52
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            goto L53
        L52:
            r5 = r6
        L53:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L5f
            r6 = -1
            java.lang.String r7 = "com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopup (LargeScreenStopRecordingPopup.kt:50)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r6, r7)
        L5f:
            androidx.compose.material3.FloatingToolbarDefaults r3 = androidx.compose.material3.FloatingToolbarDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r3 = r3.getContainerShape(r14, r9)
            androidx.compose.material3.MaterialTheme r6 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r6 = r6.getColorScheme(r14, r9)
            long r6 = r6.m1189getSurface0d7_KjU()
            r8 = 1103101952(0x41c00000, float:24.0)
            float r8 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r8)
            com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopupKt$$ExternalSyntheticLambda0 r9 = new com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopupKt$$ExternalSyntheticLambda0
            r9.<init>()
            r9.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r11 = 54
            r12 = 71723809(0x4466b21, float:2.332398E-36)
            androidx.compose.runtime.internal.ComposableLambda r13 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r12, r10, r9, r14, r11)
            int r4 = r4 >> 3
            r4 = r4 & 14
            r9 = 12607488(0xc06000, float:1.7666854E-38)
            r15 = r4 | r9
            r16 = 104(0x68, float:1.46E-43)
            r10 = r8
            r8 = 0
            r11 = 0
            r12 = 0
            r4 = r5
            r5 = r3
            androidx.compose.material3.SurfaceKt.m1638SurfaceT9BRK9s(r4, r5, r6, r8, r10, r11, r12, r13, r14, r15, r16)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lab
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lab
        La7:
            r14.skipToGroupEnd()
            r4 = r6
        Lab:
            androidx.compose.runtime.ScopeUpdateScope r3 = r14.endRestartGroup()
            if (r3 == 0) goto Lc4
            com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopupKt$$ExternalSyntheticLambda1 r5 = new com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopupKt$$ExternalSyntheticLambda1
            r5.<init>()
            r5.f$0 = r0
            r5.f$1 = r4
            r5.f$2 = r1
            r5.f$3 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateScope(r5)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopupKt.LargeScreenStopRecordingPopup(com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel.LargeScreenStopRecordingPopupViewModel2, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void StopRecordingButton(Modifier modifier, Function0 function0, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2034513303);
        int i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2034513303, i2, -1, "com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.StopRecordingButton (LargeScreenStopRecordingPopup.kt:80)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.screenrecord_stop_label, composerStartRestartGroup, 0);
            Icon.Resource resource = new Icon.Resource(R.drawable.ic_stop, null);
            PaddingValues paddingValuesM460PaddingValuesYgX7TsA$default = PaddingKt.m460PaddingValuesYgX7TsA$default(Dp.m4514constructorimpl(14.0f), 0.0f, 2);
            float fM4514constructorimpl = Dp.m4514constructorimpl(4.0f);
            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            PrimaryButtonKt.m6585PrimaryButtoncJHQLPU(strStringResource, function0, modifier, false, resource, paddingValuesM460PaddingValuesYgX7TsA$default, fM4514constructorimpl, null, null, buttonDefaults.m1092buttonColorsro_MJ88(materialTheme.getColorScheme(composerStartRestartGroup, 0).m1156getError0d7_KjU(), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1162getOnError0d7_KjU(), 0L, 0L, composerStartRestartGroup, 0, 12), composerStartRestartGroup, ((i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 1769856, 392);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LargeScreenStopRecordingPopupKt$$ExternalSyntheticLambda3 largeScreenStopRecordingPopupKt$$ExternalSyntheticLambda3 = new LargeScreenStopRecordingPopupKt$$ExternalSyntheticLambda3();
            largeScreenStopRecordingPopupKt$$ExternalSyntheticLambda3.f$0 = function0;
            largeScreenStopRecordingPopupKt$$ExternalSyntheticLambda3.f$1 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(largeScreenStopRecordingPopupKt$$ExternalSyntheticLambda3);
        }
    }
}
