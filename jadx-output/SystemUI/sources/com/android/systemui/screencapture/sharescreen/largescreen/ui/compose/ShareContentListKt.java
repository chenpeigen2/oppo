package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShareContentListKt {
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SelectorItem(com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel r17, boolean r18, kotlin.jvm.functions.Function0 r19, androidx.compose.runtime.Composer r20, int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentListKt.SelectorItem(com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ShareContentList(Modifier modifier, TargetsViewModel targetsViewModel, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        Modifier modifier3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1837382688);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerStartRestartGroup.changed(targetsViewModel) : composerStartRestartGroup.changedInstance(targetsViewModel) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            Modifier modifier4 = i4 != 0 ? Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1837382688, i3, -1, "com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentList (ShareContentList.kt:58)");
            }
            State targets = targetsViewModel.getTargets();
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(20.0f));
            long jM1190getSurfaceBright0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1190getSurfaceBright0d7_KjU();
            Modifier modifierM492heightInVpY3zN4 = SizeKt.m492heightInVpY3zN4(modifier4, Dp.m4514constructorimpl(48.0f), Dp.m4514constructorimpl(224.0f));
            ShareContentListKt$$ExternalSyntheticLambda0 shareContentListKt$$ExternalSyntheticLambda0 = new ShareContentListKt$$ExternalSyntheticLambda0();
            shareContentListKt$$ExternalSyntheticLambda0.f$0 = targets;
            shareContentListKt$$ExternalSyntheticLambda0.f$1 = targetsViewModel;
            VarHandle.storeStoreFence();
            modifier3 = modifier4;
            SurfaceKt.m1638SurfaceT9BRK9s(modifierM492heightInVpY3zN4, roundedCornerShapeM637RoundedCornerShape0680j_4, jM1190getSurfaceBright0d7_KjU, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1727946917, true, shareContentListKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShareContentListKt$$ExternalSyntheticLambda1 shareContentListKt$$ExternalSyntheticLambda1 = new ShareContentListKt$$ExternalSyntheticLambda1();
            shareContentListKt$$ExternalSyntheticLambda1.f$0 = modifier3;
            shareContentListKt$$ExternalSyntheticLambda1.f$1 = targetsViewModel;
            shareContentListKt$$ExternalSyntheticLambda1.f$2 = i;
            shareContentListKt$$ExternalSyntheticLambda1.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shareContentListKt$$ExternalSyntheticLambda1);
        }
    }
}
