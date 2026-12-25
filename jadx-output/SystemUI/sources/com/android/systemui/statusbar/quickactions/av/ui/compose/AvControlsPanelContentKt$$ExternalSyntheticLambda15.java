package com.android.systemui.statusbar.quickactions.av.ui.compose;

import android.content.res.Resources;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorAccessSummary;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AvControlsPanelContentKt$$ExternalSyntheticLambda15 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ AvControlsPanelContentKt$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        Composer composer;
        String strM;
        String text;
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                ButtonViewModel buttonViewModel = (ButtonViewModel) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-458141226, iIntValue, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.SectionButton.<anonymous> (AvControlsPanelContent.kt:237)");
                    }
                    Integer mainTitle = buttonViewModel.getState().getMainTitle();
                    if (mainTitle == null) {
                        composer2.startReplaceGroup(920849206);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(920849207);
                        TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(mainTitle.intValue(), composer2, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 0).getTitleSmallEmphasized(), composer2, 0, 0, 131070);
                        composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 1:
                ButtonViewModel buttonViewModel2 = (ButtonViewModel) obj3;
                Composer composer3 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer3.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(59101017, iIntValue2, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.SectionButton.<anonymous> (AvControlsPanelContent.kt:245)");
                    }
                    if (buttonViewModel2.getState().isEnabled) {
                        composer3.startReplaceGroup(961504376);
                        Integer subTitle = buttonViewModel2.getState().getSubTitle();
                        if (subTitle == null) {
                            composer3.startReplaceGroup(-258093565);
                            composer3.endReplaceGroup();
                            composer = composer3;
                        } else {
                            composer3.startReplaceGroup(-258093564);
                            int iIntValue3 = subTitle.intValue();
                            if (buttonViewModel2.getState().getSubTitleArg() != null) {
                                composer3.startReplaceGroup(-275452677);
                                Integer subTitleArg = buttonViewModel2.getState().getSubTitleArg();
                                subTitleArg.getClass();
                                strM = StringResources_androidKt.stringResource(iIntValue3, new Object[]{subTitleArg}, composer3, 0);
                                composer3.endReplaceGroup();
                            } else {
                                strM = SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(composer3, -275343526, iIntValue3, composer3, 0);
                            }
                            TextKt.m1734TextNvy7gAk(strM, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 0).getLabelMedium(), composer3, 0, 0, 131070);
                            composer = composer3;
                            composer.endReplaceGroup();
                        }
                    } else {
                        composer = composer3;
                        composer.startReplaceGroup(-267870871);
                    }
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 2:
                ButtonViewModel buttonViewModel3 = (ButtonViewModel) obj3;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (composer4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(231515098, iIntValue4, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.SectionButton.<anonymous> (AvControlsPanelContent.kt:232)");
                    }
                    Integer image = buttonViewModel3.getState().getImage();
                    if (image == null) {
                        composer4.startReplaceGroup(-651152960);
                    } else {
                        composer4.startReplaceGroup(-651152959);
                        IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(image.intValue(), composer4, 0), (String) null, (Modifier) null, 0L, composer4, 56, 12);
                    }
                    composer4.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                SensorActivityViewModel sensorActivityViewModel = (SensorActivityViewModel) obj3;
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (composer5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1935835944, iIntValue5, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.SensorAccessButton.<anonymous> (AvControlsPanelContent.kt:296)");
                    }
                    SensorAccessSummary activeAppsSensorSectionSummary = sensorActivityViewModel.getActiveAppsSensorSectionSummary();
                    if (activeAppsSensorSectionSummary == null) {
                        composer5.startReplaceGroup(1962800201);
                        composer5.endReplaceGroup();
                    } else {
                        composer5.startReplaceGroup(1962800202);
                        if (activeAppsSensorSectionSummary instanceof SensorAccessSummary.Simple) {
                            composer5.startReplaceGroup(-2138744433);
                            composer5.endReplaceGroup();
                            text = ((SensorAccessSummary.Simple) activeAppsSensorSectionSummary).getText();
                        } else {
                            if (!(activeAppsSensorSectionSummary instanceof SensorAccessSummary.WithCount)) {
                                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer5, -2138747011);
                            }
                            composer5.startReplaceGroup(-2138740872);
                            SensorAccessSummary.WithCount withCount = (SensorAccessSummary.WithCount) activeAppsSensorSectionSummary;
                            text = withCount.getPrefix() + " " + StringResources_androidKt.stringResource(withCount.getSuffixResId(), new Object[]{Integer.valueOf(withCount.getSuffixArg())}, composer5, 0);
                            composer5.endReplaceGroup();
                        }
                        TextKt.m1734TextNvy7gAk(text, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer5, 0).getTitleSmallEmphasized(), composer5, 0, 0, 131070);
                        composer5.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
