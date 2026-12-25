package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.LoadingIconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsSettingsKt$$ExternalSyntheticLambda16 implements Function3 {
    public /* synthetic */ State f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ boolean f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        State state = this.f$0;
        String str = this.f$1;
        boolean z = this.f$2;
        Function1 function1 = this.f$3;
        boolean z2 = this.f$4;
        RowScope rowScope = (RowScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(rowScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(768108938, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.RichSwitch.<anonymous> (RecordDetailsSettings.kt:229)");
            }
            Icon icon = (Icon) state.getValue();
            Modifier.Companion companion = Modifier.Companion;
            LoadingIconKt.m6584LoadingIconFNF3uiM(icon, PaddingKt.m464padding3ABfNKs(SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(40.0f)), Dp.m4514constructorimpl(8.0f)), 0L, composer, 48, 4);
            TextKt.m1734TextNvy7gAk(str, BasicMarqueeKt.m144basicMarquee1Mj1MLw$default(RowScope.weight$default(rowScope, PaddingKt.m466paddingVpY3zN4$default(companion, Dp.m4514constructorimpl(8.0f), 0.0f, 2, null), 1.0f, false, 2, null), 0, 0, 63), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 0).getTitleSmall(), composer, 0, 24576, 114684);
            SwitchKt.Switch(z, function1, companion, null, z2, null, null, composer, 384, 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
