package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel;
import com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioCapsuleViewModelImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda19 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ScenarioCapsuleViewBinder$$ExternalSyntheticLambda19(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return (String) ((State) obj).getValue();
            case 1:
                return Integer.valueOf(((Number) ((State) obj).getValue()).intValue());
            case 2:
                return (String) ((State) obj).getValue();
            case 3:
                Boolean bool = (Boolean) ((State) obj).getValue();
                bool.booleanValue();
                return bool;
            case 4:
                return Boolean.valueOf(((List) ((State) obj).getValue()).contains("android.permission-group.CAMERA"));
            case 5:
                Boolean bool2 = (Boolean) ((State) obj).getValue();
                bool2.booleanValue();
                return bool2;
            case 6:
                Boolean bool3 = (Boolean) ((State) obj).getValue();
                bool3.booleanValue();
                return bool3;
            case 7:
                return Boolean.valueOf(((List) ((State) obj).getValue()).contains("android.permission-group.MICROPHONE"));
            case 8:
                return Boolean.valueOf(((List) ((State) obj).getValue()).contains("android.permission-group.LOCATION"));
            case 9:
                Boolean bool4 = (Boolean) ((State) obj).getValue();
                bool4.booleanValue();
                return bool4;
            case 10:
                Boolean bool5 = (Boolean) ((State) obj).getValue();
                bool5.booleanValue();
                return bool5;
            case 11:
                return Integer.valueOf(((Boolean) ((State) obj).getValue()).booleanValue() ? R.drawable.qs_privacy_item_microphone_with_theme : R.drawable.qs_privacy_item_microphone);
            case 12:
                return Integer.valueOf(((Boolean) ((State) obj).getValue()).booleanValue() ? R.drawable.qs_privacy_item_location_with_theme : R.drawable.qs_privacy_item_location);
            case 13:
                return Integer.valueOf(((Boolean) ((State) obj).getValue()).booleanValue() ? R.drawable.qs_privacy_item_camera_with_theme : R.drawable.qs_privacy_item_camera);
            default:
                ((PrivacyScenarioCapsuleViewModelImpl) ((PrivacyScenarioCapsuleViewModel) obj)).exitingToPrivacy = false;
                return Unit.INSTANCE;
        }
    }
}
