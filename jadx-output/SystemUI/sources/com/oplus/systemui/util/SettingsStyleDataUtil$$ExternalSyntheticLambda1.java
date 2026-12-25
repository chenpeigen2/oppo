package com.oplus.systemui.util;

import android.content.Context;
import com.google.gson.GsonBuilder;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.keyguard.data.personalise.PersonalityDataForSaveSettingTypeAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SettingsStyleDataUtil$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    public /* synthetic */ SettingsStyleDataUtil$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Context context = this.f$0;
        GsonBuilder gsonBuilder = (GsonBuilder) obj;
        switch (i) {
            case 0:
                gsonBuilder.registerTypeAdapter(new PersonalityDataForSaveSettingTypeAdapter(context), PersonalityData.class);
                break;
            default:
                gsonBuilder.registerTypeAdapter(new PersonalityDataForSaveSettingTypeAdapter(context), PersonalityData.class);
                break;
        }
        return Unit.INSTANCE;
    }
}
