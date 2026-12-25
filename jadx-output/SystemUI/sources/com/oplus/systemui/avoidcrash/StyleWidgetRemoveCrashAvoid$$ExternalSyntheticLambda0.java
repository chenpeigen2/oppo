package com.oplus.systemui.avoidcrash;

import com.google.gson.GsonBuilder;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.keyguard.data.personalise.PersonalityDataTypeAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class StyleWidgetRemoveCrashAvoid$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((GsonBuilder) obj).registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
        return Unit.INSTANCE;
    }
}
