package com.android.systemui.brightness.ui.compose;

import android.view.MotionEvent;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.unit.Density;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BrightnessSliderKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return Integer.valueOf(((Density) obj).mo233roundToPx0680j_4(((BrightnessSliderDimensions) obj2).m5546getVerticalPaddingD9Ej5fM()));
            case 1:
                SemanticsPropertiesKt.setText((SemanticsPropertyReceiver) obj, new AnnotatedString((String) obj2));
                return Unit.INSTANCE;
            default:
                BrightnessSliderViewModel brightnessSliderViewModel = (BrightnessSliderViewModel) obj2;
                MotionEvent motionEvent = (MotionEvent) obj;
                if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                    brightnessSliderViewModel.emitBrightnessTouchForFalsing();
                }
                return Boolean.FALSE;
        }
    }
}
