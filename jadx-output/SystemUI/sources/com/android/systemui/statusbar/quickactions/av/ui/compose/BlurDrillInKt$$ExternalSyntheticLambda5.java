package com.android.systemui.statusbar.quickactions.av.ui.compose;

import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BlurDrillInKt$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BlurDrillInKt$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                ButtonViewModel buttonViewModel = (ButtonViewModel) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-955707146, iIntValue, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.BlurSelectionButton.<anonymous> (BlurDrillIn.kt:77)");
                    }
                    Integer mainTitle = buttonViewModel.getState().getMainTitle();
                    if (mainTitle == null) {
                        composer.startReplaceGroup(-133335018);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-133335017);
                        TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(mainTitle.intValue(), composer, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 0).getTitleSmallEmphasized(), composer, 0, 0, 131070);
                        composer.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                ButtonViewModel buttonViewModel2 = (ButtonViewModel) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1485002126, iIntValue2, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.BlurSelectionButton.<anonymous> (BlurDrillIn.kt:72)");
                    }
                    Integer image = buttonViewModel2.getState().getImage();
                    if (image == null) {
                        composer2.startReplaceGroup(-1535146968);
                    } else {
                        composer2.startReplaceGroup(-1535146967);
                        IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(image.intValue(), composer2, 0), (String) null, (Modifier) null, 0L, composer2, 56, 12);
                    }
                    composer2.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                BlurDrillInViewModel blurDrillInViewModel = (BlurDrillInViewModel) obj3;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-97520541, iIntValue3, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.BlurDrillIn.<anonymous> (BlurDrillIn.kt:51)");
                    }
                    DrillInKt.DrillInButtonColumn(CollectionsKt__CollectionsKt.listOf((Object[]) new BlurDrillInViewModel.Button[]{blurDrillInViewModel.getBlurOffButton(), blurDrillInViewModel.getBlurLightButton(), blurDrillInViewModel.getBlurFullButton()}), ComposableSingletons$BlurDrillInKt.INSTANCE.m6868x482356be(), true, null, composer3, 432, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
