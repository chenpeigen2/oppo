package com.oplus.systemui.keyguard.clockstyle;

import com.google.gson.GsonBuilder;
import com.oplus.keyguard.config.BaseUiStyleConfig;
import com.oplus.keyguard.config.BaseUiStyleConfigTypeAdapter;
import com.oplus.keyguard.config.ClockStyleConfig;
import com.oplus.keyguard.config.ClockStyleConfigTypeAdapter;
import com.oplus.keyguard.config.KeyguardStyleConfig;
import com.oplus.keyguard.config.KeyguardStyleConfigTypeAdapter;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.keyguard.data.personalise.PersonalityDataTypeAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GsonBuilder gsonBuilder = (GsonBuilder) obj;
        switch (this.$r8$classId) {
            case 0:
                gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, null), KeyguardStyleConfig.class);
                break;
            case 1:
                gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, null), KeyguardStyleConfig.class);
                break;
            case 2:
                gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
                break;
            case 3:
                gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, null), KeyguardStyleConfig.class);
                break;
            case 4:
                gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
                break;
            case 5:
                gsonBuilder.registerTypeAdapter(new BaseUiStyleConfigTypeAdapter(), BaseUiStyleConfig.class);
                break;
            case 6:
                gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
                break;
            case 7:
                gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, null), KeyguardStyleConfig.class);
                break;
            case 8:
                gsonBuilder.registerTypeAdapter(new ClockStyleConfigTypeAdapter(null, 1, null), ClockStyleConfig.class);
                break;
            case 9:
                gsonBuilder.registerTypeAdapter(new BaseUiStyleConfigTypeAdapter(), BaseUiStyleConfig.class);
                break;
            case 10:
                gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
                break;
            case 11:
                gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
                break;
            case 12:
                gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, null), KeyguardStyleConfig.class);
                break;
            case 13:
                gsonBuilder.registerTypeAdapter(new BaseUiStyleConfigTypeAdapter(), BaseUiStyleConfig.class);
                break;
            default:
                gsonBuilder.registerTypeAdapter(new BaseUiStyleConfigTypeAdapter(), BaseUiStyleConfig.class);
                break;
        }
        return Unit.INSTANCE;
    }
}
