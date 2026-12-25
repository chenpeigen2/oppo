package com.oplus.systemui.statusbar.notification.helper;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationCenterConnectImpl$doWaitWork$1$4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ NotificationCenterConnectImpl$doWaitWork$1$4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        switch (this.$r8$classId) {
            case 0:
                NotificationCenterConnectImpl.access$doWaitWork((NotificationCenterConnectImpl) this.this$0);
                break;
            case 1:
                NotificationCenterConnectImpl.access$unBind((NotificationCenterConnectImpl) this.this$0);
                if (!((NotificationCenterConnectImpl) this.this$0).waitQueue.isEmpty()) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "NotificationCenterConnect-->binderDied need rebind;");
                    }
                    NotificationCenterConnectImpl.access$bindInHandler((NotificationCenterConnectImpl) this.this$0);
                    break;
                }
                break;
            case 2:
                NotificationCenterConnectImpl.access$doWaitWork((NotificationCenterConnectImpl) this.this$0);
                break;
            case 3:
                NotificationCenterConnectImpl.access$bind((NotificationCenterConnectImpl) this.this$0);
                break;
            case 4:
                NotificationCenterConnectImpl.access$unBind((NotificationCenterConnectImpl) this.this$0);
                break;
            default:
                try {
                    ((Runnable) this.this$0).run();
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    Log.e("NotificationCenterConnect", "runOnWorkThread: fail," + thM10818exceptionOrNullimpl.getMessage());
                    break;
                }
                break;
        }
    }
}
