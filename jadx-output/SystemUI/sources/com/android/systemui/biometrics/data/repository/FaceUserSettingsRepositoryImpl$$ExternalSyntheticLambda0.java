package com.android.systemui.biometrics.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FaceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableStateFlow f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableStateFlow mutableStateFlow = this.f$0;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        mutableStateFlow.setValue(bool);
        return Unit.INSTANCE;
    }
}
