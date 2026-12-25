package com.android.systemui.education.domain.interactor;

import com.android.systemui.education.data.model.EduDeviceConnectionTime;
import com.android.systemui.education.data.model.GestureEduModel;
import com.heytap.accessory.constant.AFConstants;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ContextualEducationInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContextualEducationInteractor f$0;

    public /* synthetic */ ContextualEducationInteractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ContextualEducationInteractor contextualEducationInteractor = this.f$0;
        switch (i) {
            case 0:
                return EduDeviceConnectionTime.copy$default((EduDeviceConnectionTime) obj, null, contextualEducationInteractor.clock.instant(), 1);
            case 1:
                return EduDeviceConnectionTime.copy$default((EduDeviceConnectionTime) obj, contextualEducationInteractor.clock.instant(), null, 2);
            case 2:
                GestureEduModel gestureEduModel = (GestureEduModel) obj;
                return GestureEduModel.copy$default(gestureEduModel, 0, gestureEduModel.getEducationShownCount() + 1, null, null, contextualEducationInteractor.clock.instant(), 73);
            case 3:
                return GestureEduModel.copy$default((GestureEduModel) obj, 0, 0, contextualEducationInteractor.clock.instant(), null, null, AFConstants.ACTION_DEVICE_ACCEPTED);
            case 4:
                return GestureEduModel.copy$default((GestureEduModel) obj, 1, 0, null, contextualEducationInteractor.clock.instant(), null, AFConstants.ACTION_DEVICE_STATE_CHANGED);
            default:
                GestureEduModel gestureEduModel2 = (GestureEduModel) obj;
                return GestureEduModel.copy$default(gestureEduModel2, gestureEduModel2.getSignalCount() + 1, 0, null, gestureEduModel2.getSignalCount() == 0 ? contextualEducationInteractor.clock.instant() : gestureEduModel2.getUsageSessionStartTime(), null, AFConstants.ACTION_DEVICE_STATE_CHANGED);
        }
    }
}
