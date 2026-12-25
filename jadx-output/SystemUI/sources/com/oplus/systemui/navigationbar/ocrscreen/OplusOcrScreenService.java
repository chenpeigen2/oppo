package com.oplus.systemui.navigationbar.ocrscreen;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.oplus.infocollection.collection.IEntranceServiceInterface;
import com.oplus.systemui.navigationbar.gesture.manager.GestureBGThreadManager;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusOcrScreenService {
    public static final Companion Companion = new Companion();
    private static final String EXTRA_ENTRANCE_FUNCTION_NAME = "extra_entrance_function";
    private static final String EXTRA_ENTRANCE_FUNCTION_VALUE = "full_screen_ocr";
    private static final String EXTRA_SKIP_GESTURE_CHECK_NAME = "skip_gesture_check";
    private static final String EXTRA_TRIGGERED_APP_NAME = "triggered_app";
    private static final String EXTRA_TRIGGERED_APP_VALUE = "com.android.systemui";
    private static final String OCR_SCREEN_SERVICE_ACTION = "com.coloros.directui.InvokeEntranceService";
    private static final String SERVER_PACKAGE_NAME = "com.coloros.colordirectservice";
    private static final String START_UP_TYPE = "StartUpType";
    private static final String TAG = "OcrScreenService";
    public boolean bound;
    public final Context context;
    private IEntranceServiceInterface entranceServiceInterface;
    private final Handler gestureBGHandler = GestureBGThreadManager.INSTANCE.getGestureBGHandler();
    private final OplusOcrScreenService$ocrScreenConnection$1 ocrScreenConnection;
    private Function0 onServiceDisconnected;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusOcrScreenService(Context context) {
        this.context = context.getApplicationContext();
        OplusOcrScreenService$ocrScreenConnection$1 oplusOcrScreenService$ocrScreenConnection$1 = new OplusOcrScreenService$ocrScreenConnection$1();
        oplusOcrScreenService$ocrScreenConnection$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.ocrScreenConnection = oplusOcrScreenService$ocrScreenConnection$1;
    }

    private final Intent getServiceIntent() {
        Bundle bundle = new Bundle();
        if (OplusNavBarUtils.isHomeHandleEnableOcrDialog()) {
            bundle.putInt(START_UP_TYPE, 2);
        } else if (OplusNavBarUtils.isHomeButtonEnableOcrDialog()) {
            bundle.putInt(START_UP_TYPE, 1);
        } else {
            bundle.putInt(START_UP_TYPE, 0);
        }
        LogUtil.i$default(LogUtil.TAG_NAVBAR, TAG, "getServiceIntent bundle: " + bundle, null, 8);
        Intent intent = new Intent();
        intent.setAction(OCR_SCREEN_SERVICE_ACTION);
        intent.setPackage(SERVER_PACKAGE_NAME);
        intent.putExtra(EXTRA_ENTRANCE_FUNCTION_NAME, EXTRA_ENTRANCE_FUNCTION_VALUE);
        intent.putExtra(EXTRA_TRIGGERED_APP_NAME, "com.android.systemui");
        intent.putExtra(EXTRA_SKIP_GESTURE_CHECK_NAME, true);
        intent.putExtras(bundle);
        return intent;
    }

    public final void bindService(Function0 function0) {
        Object objM10817constructorimpl;
        try {
            this.onServiceDisconnected = function0;
            unbindService();
            this.bound = this.context.bindServiceAsUser(getServiceIntent(), this.ocrScreenConnection, 67108865, UserHandle.CURRENT);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "OcrScreenService-->".concat("bindService bound = " + this.bound));
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_NAVBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("bindService failed ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
    }

    public final IEntranceServiceInterface getEntranceServiceInterface() {
        return this.entranceServiceInterface;
    }

    public final void unbindService() {
        Object objM10817constructorimpl;
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "OcrScreenService-->".concat("unbindService bound " + this.bound));
            }
            if (this.bound) {
                this.context.unbindService(this.ocrScreenConnection);
                this.entranceServiceInterface = null;
                this.bound = false;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_NAVBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("unbindService error ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
    }
}
