package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.common.ui.compose.LoadingIconKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda8 implements Function3 {
    public /* synthetic */ DrawableLoaderViewModel f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DrawableLoaderViewModel drawableLoaderViewModel = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1423340459, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.player.ui.compose.PlayerButton.<anonymous> (DefaultVideoPlayerControls.kt:158)");
            }
            LoadingIconKt.m6584LoadingIconFNF3uiM((Icon) LoadIconKt.loadIcon(drawableLoaderViewModel, i, new ContentDescription.Loaded(StringResources_androidKt.stringResource(i2, composer, 0)), composer, 0).getValue(), SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(24.0f)), 0L, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
