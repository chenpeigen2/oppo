package com.android.systemui.appfunctions.trampoline;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.appfunctions.AppFunctionException;
import android.app.appfunctions.AppFunctionManager;
import android.app.appfunctions.ExecuteAppFunctionRequest;
import android.app.appfunctions.ExecuteAppFunctionResponse;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.OutcomeReceiver;
import android.util.Log;
import android.util.Slog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppFunctionExecutorProxyController {
    public static final Companion Companion = new Companion();
    private static final String KEY_PREFIX = "property/";
    private static final String TAG = "AppFunctionExecutorProxy";
    private final AppFunctionManager appFunctionManager;
    private final Executor callbackExecutor;
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.appfunctions.trampoline.AppFunctionExecutorProxyController$parseAppFuncAndExecute$1, reason: invalid class name */
    public final class AnonymousClass1 implements OutcomeReceiver {
        public /* synthetic */ boolean $launchPendingIntent;

        @Override // android.os.OutcomeReceiver
        public final void onError(Throwable th) {
            Slog.e(AppFunctionExecutorProxyController.TAG, "Error in executing AppFunction: " + Log.getStackTraceString((AppFunctionException) th));
        }

        @Override // android.os.OutcomeReceiver
        public final void onResult(Object obj) throws PendingIntent.CanceledException {
            ExecuteAppFunctionResponse executeAppFunctionResponse = (ExecuteAppFunctionResponse) obj;
            if (this.$launchPendingIntent) {
                Bundle extras = executeAppFunctionResponse.getExtras();
                try {
                    ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                    activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
                    PendingIntent pendingIntent = (PendingIntent) extras.getParcelable("property/androidAppfunctionsReturnValue", PendingIntent.class);
                    if (pendingIntent != null) {
                        pendingIntent.send(activityOptionsMakeBasic.toBundle());
                    }
                } catch (Exception e) {
                    Slog.e(AppFunctionExecutorProxyController.TAG, "Error in parsing and executing retrieved PendingIntent: " + Log.getStackTraceString(e));
                }
                Slog.d(AppFunctionExecutorProxyController.TAG, "AppFunction execution via proxy complete.");
            }
        }
    }

    public AppFunctionExecutorProxyController(Context context, Executor executor) {
        this.context = context;
        this.callbackExecutor = executor;
        this.appFunctionManager = (AppFunctionManager) context.getSystemService(AppFunctionManager.class);
    }

    public final void parseAppFuncAndExecute(Intent intent) {
        if (this.appFunctionManager == null) {
            Slog.e(TAG, "AppFunctionManager unavailable, unable to fulfill request");
            return;
        }
        ExecuteAppFunctionRequest executeAppFunctionRequest = (ExecuteAppFunctionRequest) intent.getParcelableExtra("EXTRA_EXECUTE_APP_FUNCTION_REQUEST", ExecuteAppFunctionRequest.class);
        boolean booleanExtra = intent.getBooleanExtra("EXTRA_LAUNCH_PENDING_INTENT_FROM_RESPONSE", false);
        if (executeAppFunctionRequest == null) {
            Slog.e(TAG, "Unable to retrieve ExecuteAppFunctionRequest");
            return;
        }
        AppFunctionManager appFunctionManager = this.appFunctionManager;
        Executor executor = this.callbackExecutor;
        CancellationSignal cancellationSignal = new CancellationSignal();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$launchPendingIntent = booleanExtra;
        VarHandle.storeStoreFence();
        appFunctionManager.executeAppFunction(executeAppFunctionRequest, executor, cancellationSignal, anonymousClass1);
    }
}
