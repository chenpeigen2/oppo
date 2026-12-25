package com.android.systemui.activity.data.repository;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": Security exception on #addOnUidImportanceListener");
            case 1:
                return logMessage.getStr1() + ": Setting lastAppVisibleTime=" + logMessage.getLong1();
            case 2:
                return logMessage.getStr1() + ": #onUidImportance. importance=" + logMessage.getInt1() + ", isAppVisible=" + logMessage.getBool1();
            case 3:
                return logMessage.getStr1() + ": Starting UID observation. isAppVisible=" + logMessage.getBool1();
            default:
                return Bundler$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": Security exception on #getUidImportance");
        }
    }
}
