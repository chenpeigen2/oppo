package com.android.systemui.locationbutton.domain.interactor;

import android.content.res.Configuration;
import com.android.systemui.locationbutton.domain.interactor.LocationButtonInteractor;
import com.android.systemui.locationbutton.shared.model.ButtonModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LocationButtonInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LocationButtonInteractor f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ Configuration f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$1;
        Configuration configuration = this.f$2;
        ButtonModel buttonModel = (ButtonModel) obj;
        LocationButtonInteractor.ValidationScope validationScope = new LocationButtonInteractor.ValidationScope();
        return ButtonModel.m6057copySY0volc$default(buttonModel, LocationButtonInteractor.validateWidth(validationScope, buttonModel.getWidth(), f), LocationButtonInteractor.validateHeight(validationScope, buttonModel.getHeight(), f), LocationButtonInteractor.validatePadding(f, buttonModel.getPaddingLeft()), LocationButtonInteractor.validatePadding(f, buttonModel.getPaddingTop()), LocationButtonInteractor.validatePadding(f, buttonModel.getPaddingRight()), LocationButtonInteractor.validatePadding(f, buttonModel.getPaddingBottom()), 0L, 0L, LocationButtonInteractor.validateStrokeWidth(validationScope, buttonModel.getStrokeWidth(), f), null, null, 0L, null, 0L, configuration, f, 0, (buttonModel.getValidationFlags() & (-61)) | validationScope.getValidationFlags(), 81600);
    }
}
