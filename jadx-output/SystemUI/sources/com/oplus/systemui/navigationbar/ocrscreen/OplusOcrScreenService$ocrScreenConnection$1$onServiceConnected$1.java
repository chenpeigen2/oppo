package com.oplus.systemui.navigationbar.ocrscreen;

import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.oplus.infocollection.collection.IEntranceServiceInterface;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusOcrScreenService$ocrScreenConnection$1$onServiceConnected$1 implements Runnable {
    public /* synthetic */ IBinder $service;
    public /* synthetic */ OplusOcrScreenService this$1;

    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        OplusOcrScreenService oplusOcrScreenService = this.this$1;
        IBinder iBinder = this.$service;
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "OcrScreenService-->".concat("onServiceConnected bound " + oplusOcrScreenService.bound));
            }
            if (oplusOcrScreenService.bound) {
                oplusOcrScreenService.entranceServiceInterface = IEntranceServiceInterface.Stub.asInterface(iBinder);
                Function0 function0 = oplusOcrScreenService.onServiceDisconnected;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_NAVBAR, "OcrScreenService", FileProvider$$ExternalSyntheticOutline0.m("onServiceConnected e ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
    }
}
