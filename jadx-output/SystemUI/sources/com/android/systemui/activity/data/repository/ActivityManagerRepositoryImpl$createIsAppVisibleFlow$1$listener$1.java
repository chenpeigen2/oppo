package com.android.systemui.activity.data.repository;

import android.app.ActivityManager;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1 implements ActivityManager.OnUidImportanceListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ int $creationUid;
    public /* synthetic */ String $identifyingLogTag;
    public /* synthetic */ Logger $logger;
    public /* synthetic */ ActivityManagerRepositoryImpl this$0;

    public final void onUidImportance(int i, int i2) {
        if (i != this.$creationUid) {
            return;
        }
        this.this$0.getClass();
        boolean z = i2 <= 100;
        Logger logger = this.$logger;
        ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0 activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0 = new ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0(2);
        String str = this.$identifyingLogTag;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setInt1(i2);
        logMessageObtain.setBool1(z);
        logger.getBuffer().commit(logMessageObtain);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(z));
    }
}
