package com.oplus.systemui.statusbar.seeding.livealert;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.seeding.OplusLiveAlertViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LiveAlertService extends Service {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_CHIP_TYPE = "chip_type";
    public static final String EXTRA_PACKAGE_NAME = "packageName";
    public static final String EXTRA_STOP_ID = "stopId";
    private static final String KEY_CALL_ARG = "arg";
    private static final String KEY_CALL_AUTHORITY = "authority";
    private static final String KEY_CALL_EXTRAS = "extras";
    private static final String KEY_CALL_METHOD = "method";
    public static final String LIVE_ALERT_SERVICE_ACTION = "com.oplusos.livealert.action.LIVE_ALERT";
    private static final String TAG = "LiveAlertService";
    private final Handler bgHandler;
    private final OplusLiveAlertViewModel oplusLiveAlertViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.seeding.livealert.LiveAlertService$onStartCommand$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $arg;
        public /* synthetic */ String $authority;
        public /* synthetic */ Bundle $extras;
        public /* synthetic */ String $method;
        public /* synthetic */ LiveAlertService this$0;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.this$0.getContentResolver().call(this.$authority, this.$method, this.$arg, this.$extras);
            } catch (IllegalArgumentException e) {
                LogUtil.e$default(LogUtil.TAG_STATUSBAR, LiveAlertService.TAG, FileProvider$$ExternalSyntheticOutline0.m("call error: ", e.getMessage()), null, 8);
            }
        }
    }

    public LiveAlertService(OplusLiveAlertViewModel oplusLiveAlertViewModel, Handler handler) {
        this.oplusLiveAlertViewModel = oplusLiveAlertViewModel;
        this.bgHandler = handler;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String str;
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, LIVE_ALERT_SERVICE_ACTION)) {
            String stringExtra = intent.getStringExtra(KEY_CALL_AUTHORITY);
            if (stringExtra == null) {
                stringExtra = "";
            }
            if (stringExtra.length() > 0) {
                String stringExtra2 = intent.getStringExtra("method");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                Bundle bundleExtra = intent.getBundleExtra(KEY_CALL_EXTRAS);
                String stringExtra3 = intent.getStringExtra(KEY_CALL_ARG);
                str = stringExtra3 != null ? stringExtra3 : "";
                Handler handler = this.bgHandler;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                anonymousClass1.$authority = stringExtra;
                anonymousClass1.$method = stringExtra2;
                anonymousClass1.$arg = str;
                anonymousClass1.$extras = bundleExtra;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass1);
            } else {
                String stringExtra4 = intent.getStringExtra(EXTRA_STOP_ID);
                if (stringExtra4 == null) {
                    stringExtra4 = "";
                }
                String stringExtra5 = intent.getStringExtra("packageName");
                str = stringExtra5 != null ? stringExtra5 : "";
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, CursorUtil$$ExternalSyntheticOutline0.m("stopId: ", stringExtra4, ", package: ", str), null, 8);
                Function1 stopAction = this.oplusLiveAlertViewModel.getStopAction(stringExtra4);
                if (stopAction != null) {
                    stopAction.invoke(str.length() != 0 ? str : null);
                } else {
                    LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, "getStopAction returned null for stopId=".concat(stringExtra4), null, 8);
                }
            }
        }
        return super.onStartCommand(intent, i, i2);
    }
}
