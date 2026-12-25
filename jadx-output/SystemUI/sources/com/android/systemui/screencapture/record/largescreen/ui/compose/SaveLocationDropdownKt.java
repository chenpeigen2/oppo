package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.Icon;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SaveLocationDropdownKt {
    public static final void Item(String str, boolean z, Function0 function0, Icon.Loaded loaded, Icon.Loaded loaded2, Shape shape, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(110368728);
        int i2 = 2;
        int i3 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i4 = i3 | (composerStartRestartGroup.changedInstance(function0) ? 256 : 128) | (composerStartRestartGroup.changed(loaded) ? 2048 : 1024) | (composerStartRestartGroup.changed(loaded2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192) | (composerStartRestartGroup.changed(shape) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        int i5 = 1;
        if (composerStartRestartGroup.shouldExecute((599187 & i4) != 599186, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(110368728, i4, -1, "com.android.systemui.screencapture.record.largescreen.ui.compose.Item (SaveLocationDropdown.kt:207)");
            }
            PaddingValues paddingValuesM461PaddingValuesa9UjIt4 = PaddingKt.m461PaddingValuesa9UjIt4(Dp.m4514constructorimpl(12.0f), Dp.m4514constructorimpl(12.0f), Dp.m4514constructorimpl(16.0f), Dp.m4514constructorimpl(12.0f));
            Modifier modifierClip = ClipKt.clip(modifier, shape);
            SaveLocationDropdownKt$$ExternalSyntheticLambda10 saveLocationDropdownKt$$ExternalSyntheticLambda10 = new SaveLocationDropdownKt$$ExternalSyntheticLambda10(i5);
            saveLocationDropdownKt$$ExternalSyntheticLambda10.f$0 = str;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1788190632, true, saveLocationDropdownKt$$ExternalSyntheticLambda10, composerStartRestartGroup, 54);
            SaveLocationDropdownKt$$ExternalSyntheticLambda10 saveLocationDropdownKt$$ExternalSyntheticLambda102 = new SaveLocationDropdownKt$$ExternalSyntheticLambda10(i2);
            saveLocationDropdownKt$$ExternalSyntheticLambda102.f$0 = loaded;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-174370517, true, saveLocationDropdownKt$$ExternalSyntheticLambda102, composerStartRestartGroup, 54);
            SaveLocationDropdownKt$$ExternalSyntheticLambda13 saveLocationDropdownKt$$ExternalSyntheticLambda13 = new SaveLocationDropdownKt$$ExternalSyntheticLambda13();
            saveLocationDropdownKt$$ExternalSyntheticLambda13.f$0 = loaded2;
            saveLocationDropdownKt$$ExternalSyntheticLambda13.f$1 = z;
            VarHandle.storeStoreFence();
            AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, function0, modifierClip, composableLambdaRememberComposableLambda2, ComposableLambdaKt.rememberComposableLambda(2034753964, true, saveLocationDropdownKt$$ExternalSyntheticLambda13, composerStartRestartGroup, 54), true, null, paddingValuesM461PaddingValuesa9UjIt4, null, composerStartRestartGroup, ((i4 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 12807174, 320);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SaveLocationDropdownKt$$ExternalSyntheticLambda14 saveLocationDropdownKt$$ExternalSyntheticLambda14 = new SaveLocationDropdownKt$$ExternalSyntheticLambda14();
            saveLocationDropdownKt$$ExternalSyntheticLambda14.f$0 = str;
            saveLocationDropdownKt$$ExternalSyntheticLambda14.f$1 = z;
            saveLocationDropdownKt$$ExternalSyntheticLambda14.f$2 = function0;
            saveLocationDropdownKt$$ExternalSyntheticLambda14.f$3 = loaded;
            saveLocationDropdownKt$$ExternalSyntheticLambda14.f$4 = loaded2;
            saveLocationDropdownKt$$ExternalSyntheticLambda14.f$5 = shape;
            saveLocationDropdownKt$$ExternalSyntheticLambda14.f$6 = modifier;
            saveLocationDropdownKt$$ExternalSyntheticLambda14.f$7 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(saveLocationDropdownKt$$ExternalSyntheticLambda14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SaveLocationDropdown(com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel r33, kotlin.jvm.functions.Function0 r34, androidx.compose.ui.Modifier r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.SaveLocationDropdownKt.SaveLocationDropdown(com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
