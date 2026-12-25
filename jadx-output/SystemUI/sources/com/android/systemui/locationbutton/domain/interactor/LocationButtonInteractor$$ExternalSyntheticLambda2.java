package com.android.systemui.locationbutton.domain.interactor;

import android.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.locationbutton.domain.interactor.LocationButtonInteractor;
import com.android.systemui.locationbutton.shared.model.ButtonModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LocationButtonInteractor$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LocationButtonInteractor f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ LocationButtonInteractor$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jColor;
        int i = this.$r8$classId;
        int i2 = this.f$1;
        switch (i) {
            case 0:
                ButtonModel buttonModel = (ButtonModel) obj;
                LocationButtonInteractor.ValidationScope validationScope = new LocationButtonInteractor.ValidationScope();
                return ButtonModel.m6057copySY0volc$default(buttonModel, 0, 0, 0, 0, 0, 0, 0L, 0L, LocationButtonInteractor.validateStrokeWidth(validationScope, i2, buttonModel.getDensity()), null, null, 0L, null, 0L, null, 0.0f, 0, (buttonModel.getValidationFlags() & (-33)) | validationScope.getValidationFlags(), 130815);
            case 1:
                ButtonModel buttonModel2 = (ButtonModel) obj;
                LocationButtonInteractor.ValidationScope validationScope2 = new LocationButtonInteractor.ValidationScope();
                if (Color.alpha(i2) != 255) {
                    validationScope2.addValidationFlags(128);
                    jColor = ColorKt.Color(ColorUtils.setAlphaComponent(i2, 255));
                } else {
                    jColor = ColorKt.Color(i2);
                }
                long j = jColor;
                return ButtonModel.m6057copySY0volc$default(buttonModel2, 0, 0, 0, 0, 0, 0, j, 0L, 0, null, null, LocationButtonInteractor.m6056validateForegroundColor32nO9ks(validationScope2, "Icon tint", buttonModel2.m6060getIconTint0d7_KjU(), j, 2), null, LocationButtonInteractor.m6056validateForegroundColor32nO9ks(validationScope2, "Text color", buttonModel2.m6062getTextColor0d7_KjU(), j, 1), null, 0.0f, 0, (buttonModel2.getValidationFlags() & (-132)) | validationScope2.getValidationFlags(), 120767);
            case 2:
                ButtonModel buttonModel3 = (ButtonModel) obj;
                LocationButtonInteractor.ValidationScope validationScope3 = new LocationButtonInteractor.ValidationScope();
                return ButtonModel.m6057copySY0volc$default(buttonModel3, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, null, null, LocationButtonInteractor.m6056validateForegroundColor32nO9ks(validationScope3, "Icon tint", ColorKt.Color(i2), buttonModel3.m6059getBackgroundColor0d7_KjU(), 2), null, 0L, null, 0.0f, 0, (buttonModel3.getValidationFlags() & (-3)) | validationScope3.getValidationFlags(), 129023);
            case 3:
                ButtonModel buttonModel4 = (ButtonModel) obj;
                LocationButtonInteractor.ValidationScope validationScope4 = new LocationButtonInteractor.ValidationScope();
                return ButtonModel.m6057copySY0volc$default(buttonModel4, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, null, null, 0L, LocationButtonInteractor.getTextResourceId(validationScope4, i2), 0L, null, 0.0f, i2, (buttonModel4.getValidationFlags() & (-65)) | validationScope4.getValidationFlags(), 61439);
            default:
                ButtonModel buttonModel5 = (ButtonModel) obj;
                LocationButtonInteractor.ValidationScope validationScope5 = new LocationButtonInteractor.ValidationScope();
                return ButtonModel.m6057copySY0volc$default(buttonModel5, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, null, null, 0L, null, LocationButtonInteractor.m6056validateForegroundColor32nO9ks(validationScope5, "Text color", ColorKt.Color(i2), buttonModel5.m6059getBackgroundColor0d7_KjU(), 1), null, 0.0f, 0, (buttonModel5.getValidationFlags() & (-2)) | validationScope5.getValidationFlags(), 122879);
        }
    }
}
