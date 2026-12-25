package com.oplus.systemui.keyguard;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.util.Log;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceExtraManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardExtraService implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardExtraService";
    private Context applicationContext;
    public boolean isStart;
    private final OplusKeyguardExtraService$receiver$1 receiver = new BroadcastReceiver() { // from class: com.oplus.systemui.keyguard.OplusKeyguardExtraService$receiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent != null) {
                OplusKeyguardExtraService oplusKeyguardExtraService = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    String action = intent.getAction();
                    Uri data = intent.getData();
                    Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("action = ", action, ", data = ", data != null ? data.getEncodedSchemeSpecificPart() : null, "OplusKeyguardExtraService-->"));
                }
                Context context2 = oplusKeyguardExtraService.applicationContext;
                Uri data2 = intent.getData();
                AffordanceExtraManager.packageChanged(context2, data2 != null ? data2.getEncodedSchemeSpecificPart() : null);
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.keyguard.OplusKeyguardExtraService$receiver$1] */
    public OplusKeyguardExtraService(Context context) {
        this.applicationContext = context.getApplicationContext();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.isStart) {
            return;
        }
        this.isStart = true;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addDataScheme("package");
            Context context = this.applicationContext;
            if (context != null) {
                context.registerReceiver(this.receiver, intentFilter, 2);
            }
        }
        if (!FeatureOption.isTablet() || FeatureOption.isExpRegion()) {
            return;
        }
        updateStudySpaceUser(this.applicationContext);
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.keyguard.OplusKeyguardExtraService$registerStudySpaceUserAdded$userSwitchReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                KgdLogUtil.i("OplusKeyguardExtraService", "ACTION_USER_ADDED ACTION_USER_REMOVED onReceive, update user");
                this.this$0.updateStudySpaceUser(context2);
            }
        };
        Context context2 = this.applicationContext;
        if (context2 != null) {
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.USER_ADDED");
            intentFilter2.addAction("android.intent.action.USER_REMOVED");
            context2.registerReceiver(broadcastReceiver, intentFilter2);
        }
    }

    public final void updateStudySpaceUser(Context context) {
        if (context != null) {
            int studyUserId = OplusMultiUserManager.getStudyUserId(context);
            int studySpaceUserId = OsBinderCacheUtils.getStudySpaceUserId();
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("newStudyUserId:", studyUserId, studySpaceUserId, ", cacheStudyUserId:", TAG);
            if (studyUserId != studySpaceUserId) {
                OsBinderCacheUtils.setStudySpaceUserId(studyUserId);
            }
        }
    }
}
