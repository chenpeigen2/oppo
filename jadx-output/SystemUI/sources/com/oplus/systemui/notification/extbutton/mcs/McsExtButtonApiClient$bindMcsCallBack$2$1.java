package com.oplus.systemui.notification.extbutton.mcs;

import android.util.Pair;
import com.heytap.mcs.extend.hangviews.GroupNotificationApi;
import com.oplus.systemui.notification.extbutton.debug.ExtButtonDebug;
import com.oplus.systemui.notification.extbutton.model.ExtButtonInfo;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class McsExtButtonApiClient$bindMcsCallBack$2$1 implements GroupNotificationApi.CallBack {
    public /* synthetic */ McsExtButtonCallback $callback;

    @Override // com.heytap.mcs.extend.hangviews.GroupNotificationApi.CallBack
    public final Pair getGroupAppAndChannelName(String str) {
        kotlin.Pair<String, String> groupAppAndChannelName = this.$callback.getGroupAppAndChannelName(str);
        if (groupAppAndChannelName != null) {
            return Pair.create(groupAppAndChannelName.getFirst(), groupAppAndChannelName.getSecond());
        }
        return null;
    }

    @Override // com.heytap.mcs.extend.hangviews.GroupNotificationApi.CallBack
    public final void onGroupButtonAdd(String str, GroupNotificationApi.ButtonInfo buttonInfo, GroupNotificationApi.ButtonInfo buttonInfo2, String str2) {
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        McsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda0 mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda0 = new McsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda0();
        mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda0.f$0 = str;
        mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda0.f$1 = str2;
        mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda0.f$2 = buttonInfo;
        mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda0.f$3 = buttonInfo2;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda0);
        McsExtButtonCallback mcsExtButtonCallback = this.$callback;
        String str3 = buttonInfo.name;
        if (str3 == null) {
            str3 = "";
        }
        ExtButtonInfo extButtonInfo = new ExtButtonInfo(str3, buttonInfo.intent);
        String str4 = buttonInfo2.name;
        mcsExtButtonCallback.onGroupButtonAdd(str, extButtonInfo, new ExtButtonInfo(str4 != null ? str4 : "", buttonInfo2.intent), str2);
    }

    @Override // com.heytap.mcs.extend.hangviews.GroupNotificationApi.CallBack
    public final void onGroupButtonRemove(String str) {
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        McsExtButtonApiClient$$ExternalSyntheticLambda2 mcsExtButtonApiClient$$ExternalSyntheticLambda2 = new McsExtButtonApiClient$$ExternalSyntheticLambda2(2);
        mcsExtButtonApiClient$$ExternalSyntheticLambda2.f$0 = str;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(mcsExtButtonApiClient$$ExternalSyntheticLambda2);
        this.$callback.onGroupButtonRemove(str);
    }

    @Override // com.heytap.mcs.extend.hangviews.GroupNotificationApi.CallBack
    public final void onMcsDataReport(String str, String str2, Map map) {
        ExtButtonDebug.INSTANCE.logMcsBridge(new McsExtButtonApiClient$$ExternalSyntheticLambda0(4));
        this.$callback.onMcsDataReport(str, str2, map);
    }

    @Override // com.heytap.mcs.extend.hangviews.GroupNotificationApi.CallBack
    public final void onMcsLog(int i, String str, String str2) {
        this.$callback.onMcsLog(i, str, str2);
    }

    @Override // com.heytap.mcs.extend.hangviews.GroupNotificationApi.CallBack
    public final void onSilentDialogShow(String str, String str2, String str3) {
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        McsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda2 mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda2 = new McsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda2();
        mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda2.f$0 = str;
        mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda2.f$1 = str2;
        mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda2.f$2 = str3;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(mcsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda2);
        this.$callback.onSilentDialogShow(str, str2, str3);
    }
}
