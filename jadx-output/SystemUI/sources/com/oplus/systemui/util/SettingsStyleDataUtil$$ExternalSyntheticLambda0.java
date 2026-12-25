package com.oplus.systemui.util;

import com.google.gson.GsonBuilder;
import com.oplus.keyguard.config.KeyguardStyleConfig;
import com.oplus.keyguard.config.KeyguardStyleConfigTypeAdapter;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.keyguard.data.personalise.PersonalityDataTypeAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SettingsStyleDataUtil$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SettingsStyleDataUtil$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GsonBuilder gsonBuilder = (GsonBuilder) obj;
        switch (this.$r8$classId) {
            case 0:
                gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
                break;
            case 1:
                gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
                break;
            case 2:
                gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
                break;
            case 3:
                gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
                break;
            default:
                gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null), KeyguardStyleConfig.class);
                break;
        }
        return Unit.INSTANCE;
    }
}
