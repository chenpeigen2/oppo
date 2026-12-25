package com.android.systemui.locationbutton.ui.compose;

import android.content.res.Resources;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.locationbutton.ui.viewmodel.ButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LocationButtonKt$$ExternalSyntheticLambda4 implements Function3 {
    public /* synthetic */ float f$0;
    public /* synthetic */ ButtonViewModel f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        float f = this.f$0;
        ButtonViewModel buttonViewModel = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(881979045, iIntValue, -1, "com.android.systemui.locationbutton.ui.compose.LocationButton.<anonymous>.<anonymous>.<anonymous> (LocationButton.kt:143)");
            }
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_my_location, composer, 0);
            Modifier.Companion companion = Modifier.Companion;
            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
            buttonDefaults.getClass();
            float f2 = ButtonDefaults.MinHeight;
            float f3 = ButtonDefaults.MediumContainerHeight;
            float f4 = ButtonDefaults.LargeContainerHeight;
            float f5 = ButtonDefaults.ExtraLargeContainerHeight;
            IconKt.m1371Iconww6aTOc(painterPainterResource, (String) null, SizeKt.m497requiredSize3ABfNKs(companion, Dp.m4513compareTo0680j_4(f, f2) < 0 ? ButtonDefaults.ExtraSmallIconSize : Dp.m4513compareTo0680j_4(f, f3) < 0 ? ButtonDefaults.SmallIconSize : Dp.m4513compareTo0680j_4(f, f4) < 0 ? ButtonDefaults.MediumIconSize : Dp.m4513compareTo0680j_4(f, f5) < 0 ? ButtonDefaults.LargeIconSize : ButtonDefaults.ExtraLargeIconSize), buttonViewModel.m6070getIconTint0d7_KjU(), composer, 56, 0);
            Integer textResId = buttonViewModel.getTextResId();
            if (textResId == null) {
                composer.startReplaceGroup(-1571748279);
            } else {
                composer.startReplaceGroup(-1571748278);
                TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(textResId.intValue(), composer, 0), PaddingKt.m468paddingqDBjuR0$default(companion, Dp.m4513compareTo0680j_4(f, f2) < 0 ? ButtonDefaults.ExtraSmallIconSpacing : Dp.m4513compareTo0680j_4(f, f3) < 0 ? ButtonDefaults.IconSpacing : Dp.m4513compareTo0680j_4(f, f4) < 0 ? ButtonDefaults.MediumIconSpacing : Dp.m4513compareTo0680j_4(f, f5) < 0 ? ButtonDefaults.LargeIconSpacing : ButtonDefaults.ExtraLargeIconSpacing, 0.0f, 0.0f, 0.0f, 14, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, buttonDefaults.m1119textStyleFor8Feqmps(f, composer, 0), composer, 0, 27648, 106492);
                composer = composer;
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
