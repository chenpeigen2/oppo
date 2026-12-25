package com.android.systemui.locationbutton.domain.interactor;

import com.android.systemui.locationbutton.shared.model.ButtonModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LocationButtonInteractor$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LocationButtonInteractor f$0;
    public /* synthetic */ float f$1;

    public /* synthetic */ LocationButtonInteractor$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        float f = this.f$1;
        switch (i) {
            case 0:
                return ButtonModel.m6057copySY0volc$default((ButtonModel) obj, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, null, Float.valueOf(LocationButtonInteractor.validateCornerRadius(f)), 0L, null, 0L, null, 0.0f, 0, 0, 261119);
            default:
                return ButtonModel.m6057copySY0volc$default((ButtonModel) obj, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, Float.valueOf(LocationButtonInteractor.validateCornerRadius(f)), null, 0L, null, 0L, null, 0.0f, 0, 0, 261631);
        }
    }
}
