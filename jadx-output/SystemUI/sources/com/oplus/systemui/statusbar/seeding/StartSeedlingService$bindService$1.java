package com.oplus.systemui.statusbar.seeding;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StartSeedlingService$bindService$1 implements Runnable {
    public /* synthetic */ Object $context;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StartSeedlingService this$0;

    public /* synthetic */ StartSeedlingService$bindService$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        Unit unit;
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "StartSeedlingService-->bindService");
                }
                Intent intent = new Intent();
                intent.setAction("com.oplus.seedlingservice.action.SEEDLING_SERVICE");
                intent.setPackage("com.android.systemui");
                Context context = (Context) this.$context;
                StartSeedlingService startSeedlingService = this.this$0;
                try {
                    boolean zBindService = context.bindService(intent, startSeedlingService.conn, 1);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                        Log.d("SystemUi--Common", "StartSeedlingService-->".concat("result: " + zBindService));
                    }
                    if (!zBindService) {
                        context.unbindService(startSeedlingService.conn);
                    }
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Context context2 = (Context) this.$context;
                StartSeedlingService startSeedlingService2 = this.this$0;
                if (objM10817constructorimpl instanceof Result.Failure) {
                    LogUtil.e(LogUtil.TAG_COMMON, "StartSeedlingService", "bind service error", Result.m10818exceptionOrNullimpl(objM10817constructorimpl));
                    if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) instanceof SecurityException) {
                        context2.unbindService(startSeedlingService2.conn);
                        break;
                    }
                }
                break;
            default:
                StartSeedlingService startSeedlingService3 = this.this$0;
                Bundle bundle = (Bundle) this.$context;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "StartSeedlingService-->".concat("sendDestroySeedling, serverMessenger=" + startSeedlingService3.serverMessenger + ", data=" + bundle));
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.setData((Bundle) this.$context);
                try {
                    Messenger messenger = this.this$0.serverMessenger;
                    if (messenger != null) {
                        messenger.send(messageObtain);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    objM10817constructorimpl2 = Result.m10817constructorimpl(unit);
                } catch (Throwable th2) {
                    objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                }
                if (objM10817constructorimpl2 instanceof Result.Failure) {
                    LogUtil.e(LogUtil.TAG_COMMON, "StartSeedlingService", "send message error", Result.m10818exceptionOrNullimpl(objM10817constructorimpl2));
                    break;
                }
                break;
        }
    }
}
