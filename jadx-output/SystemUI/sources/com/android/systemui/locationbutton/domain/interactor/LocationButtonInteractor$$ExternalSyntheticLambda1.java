package com.android.systemui.locationbutton.domain.interactor;

import com.android.systemui.locationbutton.domain.interactor.LocationButtonInteractor;
import com.android.systemui.locationbutton.shared.model.ButtonModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LocationButtonInteractor$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ LocationButtonInteractor f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$1;
        int i2 = this.f$2;
        ButtonModel buttonModel = (ButtonModel) obj;
        LocationButtonInteractor.ValidationScope validationScope = new LocationButtonInteractor.ValidationScope();
        return ButtonModel.m6057copySY0volc$default(buttonModel, LocationButtonInteractor.validateWidth(validationScope, i, buttonModel.getDensity()), LocationButtonInteractor.validateHeight(validationScope, i2, buttonModel.getDensity()), 0, 0, 0, 0, 0L, 0L, 0, null, null, 0L, null, 0L, null, 0.0f, 0, (buttonModel.getValidationFlags() & (-13)) | validationScope.getValidationFlags(), 131068);
    }
}
