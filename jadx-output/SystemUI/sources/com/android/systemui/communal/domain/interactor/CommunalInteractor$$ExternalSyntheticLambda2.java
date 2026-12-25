package com.android.systemui.communal.domain.interactor;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CommunalInteractor$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CommunalInteractor$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CommunalInteractor.setScrollPosition$lambda$18(logMessage);
            case 1:
                CommunalInteractor.Companion companion = CommunalInteractor.Companion;
                return Bundler$$ExternalSyntheticOutline0.m("On clear scroll position (", logMessage.getStr1(), ")");
            case 2:
                return Bundler$$ExternalSyntheticOutline0.m("Communal is ", logMessage.getBool1() ? "" : "un", "available");
            default:
                return "Communal is ".concat(logMessage.getBool1() ? "showing" : "gone");
        }
    }
}
