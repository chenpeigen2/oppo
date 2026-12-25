package com.oplus.systemui.notification.extbutton.mcs;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.heytap.mcs.extend.hangviews.GroupNotificationApi;
import com.oplus.systemui.notification.extbutton.debug.ExtButtonDebug;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class McsExtButtonApiClient {
    private final Context context;
    private final GroupNotificationApi groupNotificationApi = new GroupNotificationApi();
    public volatile boolean initialized;

    public McsExtButtonApiClient(Context context) {
        this.context = context;
    }

    public final void bindMcsCallBack(McsExtButtonCallback mcsExtButtonCallback) {
        Object objM10817constructorimpl;
        if (!this.initialized) {
            ExtButtonDebug.INSTANCE.logMcsBridge(new McsExtButtonApiClient$$ExternalSyntheticLambda0(0));
            return;
        }
        try {
            GroupNotificationApi groupNotificationApi = this.groupNotificationApi;
            McsExtButtonApiClient$bindMcsCallBack$2$1 mcsExtButtonApiClient$bindMcsCallBack$2$1 = new McsExtButtonApiClient$bindMcsCallBack$2$1();
            mcsExtButtonApiClient$bindMcsCallBack$2$1.$callback = mcsExtButtonCallback;
            VarHandle.storeStoreFence();
            groupNotificationApi.bindMcsCallBack(mcsExtButtonApiClient$bindMcsCallBack$2$1);
            ExtButtonDebug.INSTANCE.logMcsBridge(new McsExtButtonApiClient$$ExternalSyntheticLambda0(1));
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
            McsExtButtonApiClient$$ExternalSyntheticLambda2 mcsExtButtonApiClient$$ExternalSyntheticLambda2 = new McsExtButtonApiClient$$ExternalSyntheticLambda2(0);
            mcsExtButtonApiClient$$ExternalSyntheticLambda2.f$0 = thM10818exceptionOrNullimpl;
            VarHandle.storeStoreFence();
            extButtonDebug.logMcsBridge(mcsExtButtonApiClient$$ExternalSyntheticLambda2);
        }
    }

    public final void init() {
        Object objM10817constructorimpl;
        if (this.initialized) {
            ExtButtonDebug.INSTANCE.logMcsBridge(new McsExtButtonApiClient$$ExternalSyntheticLambda0(2));
            return;
        }
        try {
            this.groupNotificationApi.init(this.context.getApplicationContext());
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (!(objM10817constructorimpl instanceof Result.Failure)) {
            this.initialized = true;
            ExtButtonDebug.INSTANCE.logMcsBridge(new McsExtButtonApiClient$$ExternalSyntheticLambda0(3));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
            McsExtButtonApiClient$$ExternalSyntheticLambda2 mcsExtButtonApiClient$$ExternalSyntheticLambda2 = new McsExtButtonApiClient$$ExternalSyntheticLambda2(1);
            mcsExtButtonApiClient$$ExternalSyntheticLambda2.f$0 = thM10818exceptionOrNullimpl;
            VarHandle.storeStoreFence();
            extButtonDebug.logMcsBridge(mcsExtButtonApiClient$$ExternalSyntheticLambda2);
        }
    }

    public final void onLocaleChange() {
        if (this.initialized) {
            this.groupNotificationApi.onLocaleChange();
        }
    }

    public final void onSilentGroupDone(String str, String str2, String str3) {
        if (this.initialized) {
            this.groupNotificationApi.onSilentGroupDone(str, str2, str3);
        }
    }

    public final void updateNotificationGroupMcs(String str, String str2, boolean z, List<? extends StatusBarNotification> list, String str3, String str4, boolean z2) {
        if (this.initialized) {
            this.groupNotificationApi.updateNotificationGroupMcs(str, str2, z, list, str3, str4, z2);
        }
    }
}
