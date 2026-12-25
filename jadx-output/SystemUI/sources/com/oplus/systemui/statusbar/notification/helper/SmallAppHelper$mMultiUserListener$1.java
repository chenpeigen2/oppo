package com.oplus.systemui.statusbar.notification.helper;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.notification.smallapp.SmallAppUtil;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SmallAppHelper$mMultiUserListener$1 implements IMultiUserListener {
    public /* synthetic */ SmallAppHelper this$0;

    @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
    public final void onSwitched(int i) {
        Context context;
        ContentResolver contentResolver;
        SmallAppHelper smallAppHelper = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            SmallAppHelper.Companion.getClass();
            OplusLockIconView$$ExternalSyntheticOutline0.m("on user switched update small app info, sRegistered： ", "SmallAppHelper-->", "SystemUi--Notification", SmallAppHelper.isRegister);
        }
        SmallAppHelper.Companion.getClass();
        if (SmallAppHelper.isRegister) {
            ContentObserver contentObserver = smallAppHelper.mObserver;
            if (contentObserver != null && (context = smallAppHelper.mUserContext) != null && (contentResolver = context.getContentResolver()) != null) {
                contentResolver.unregisterContentObserver(contentObserver);
            }
            SmallAppHelper.isRegister = false;
        }
        smallAppHelper.initHelper();
        SmallAppUtil.initSmallAppInfo(smallAppHelper.mUserContext);
    }
}
