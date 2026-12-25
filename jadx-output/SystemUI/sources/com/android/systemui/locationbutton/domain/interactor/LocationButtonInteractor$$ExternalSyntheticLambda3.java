package com.android.systemui.locationbutton.domain.interactor;

import com.android.systemui.locationbutton.domain.interactor.LocationButtonInteractor;
import com.android.systemui.locationbutton.shared.model.ButtonModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LocationButtonInteractor$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ LocationButtonInteractor f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ ButtonModel f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$1;
        ButtonModel buttonModel = this.f$2;
        ButtonModel buttonModel2 = (ButtonModel) obj;
        return ButtonModel.m6057copySY0volc$default(buttonModel2, 0, 0, LocationButtonInteractor.validatePadding(buttonModel.getDensity(), i), LocationButtonInteractor.validatePadding(buttonModel.getDensity(), this.f$3), LocationButtonInteractor.validatePadding(buttonModel.getDensity(), this.f$4), LocationButtonInteractor.validatePadding(buttonModel.getDensity(), this.f$5), 0L, 0L, 0, null, null, 0L, null, 0L, null, 0.0f, 0, (buttonModel2.getValidationFlags() & (-17)) | new LocationButtonInteractor.ValidationScope().getValidationFlags(), 131011);
    }
}
