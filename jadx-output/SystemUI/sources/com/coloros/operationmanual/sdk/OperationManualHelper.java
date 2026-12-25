package com.coloros.operationmanual.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OperationManualHelper {
    private static final String KEY_REQUEST_ID = "id";
    private static final String KEY_REQUEST_TAG = "tag";
    private static final String KEY_REQUEST_TYPE = "type";
    private static final String SERVICE_ACTION = "com.coloros.operationManual.feedbackandtips.seedlingCard.service.SkillTipsService";
    private static final String SERVICE_PACKAGE = "com.coloros.operationManual";
    private static final String TAG = "OperationManualHelper";
    private static final String TAG_SP_KEY = "sentTagList";
    private static Context appContext;
    private static ScheduledFuture<?> scheduledFuture;
    private static Messenger serviceMessenger;
    public static final OperationManualHelper INSTANCE = new OperationManualHelper();
    private static final Object locker = new Object();
    private static final Set<String> tagSet = new LinkedHashSet();
    private static final Runnable unbindRunnable = new OperationManualHelper$$ExternalSyntheticLambda0();
    private static final Lazy singleThreadPool$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coloros.operationmanual.sdk.OperationManualHelper$singleThreadPool$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Executors.newSingleThreadScheduledExecutor();
        }
    });
    private static final OperationManualHelper$connection$1 connection = new OperationManualHelper$connection$1();

    public static void $r8$lambda$G56wpTdIHPem3ovHpq0kAtOOUyQ() {
        INSTANCE.getClass();
        Log.d(TAG, "unbindService...");
        if (serviceMessenger != null) {
            synchronized (locker) {
                if (serviceMessenger != null) {
                    serviceMessenger = null;
                }
            }
            Context context = appContext;
            if (context != null) {
                context.unbindService(connection);
            }
        }
        scheduledFuture = null;
    }

    /* renamed from: $r8$lambda$LVUy-kWVW3KihapdTqAmFoTDoQM, reason: not valid java name */
    public static void m8889$r8$lambda$LVUykWVW3KihapdTqAmFoTDoQM(Context context, Integer num) {
        appContext = context.getApplicationContext();
        Message messageObtain = Message.obtain();
        messageObtain.what = 101;
        Bundle bundle = new Bundle();
        bundle.putInt("type", num.intValue());
        messageObtain.setData(bundle);
        Log.d(TAG, "sendEvent start type: " + num);
        INSTANCE.getClass();
        sendMsg(messageObtain);
    }

    public static void $r8$lambda$VWtA83yMw_Jl5879lAIVCpzXLHU(String str, Context context, Ref$BooleanRef ref$BooleanRef) {
        INSTANCE.getClass();
        if (new SharedPreferencesManager(context).getStringSet(TAG_SP_KEY).contains(str)) {
            Log.i(TAG, "tag has been sent, won't send");
            ref$BooleanRef.element = false;
            return;
        }
        appContext = context.getApplicationContext();
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        Bundle bundle = new Bundle();
        bundle.putString(KEY_REQUEST_TAG, str);
        messageObtain.setData(bundle);
        Log.d(TAG, "sendTag start: ".concat(str));
        sendMsg(messageObtain);
    }

    private final ScheduledExecutorService getSingleThreadPool() {
        return (ScheduledExecutorService) singleThreadPool$delegate.getValue();
    }

    public static void lockToBindService() {
        if (serviceMessenger != null) {
            Log.d(TAG, "numberService proxy object != null 1");
            return;
        }
        Object obj = locker;
        synchronized (obj) {
            try {
                Messenger messenger = serviceMessenger;
                if (messenger == null || !messenger.getBinder().isBinderAlive()) {
                    Intent intent = new Intent(SERVICE_ACTION);
                    intent.setPackage(SERVICE_PACKAGE);
                    Context context = appContext;
                    if (context != null ? context.bindService(intent, connection, 1) : false) {
                        Log.d(TAG, "synchronizedLock mLock.wait : " + Thread.currentThread());
                        obj.wait();
                        if (serviceMessenger != null) {
                            Log.d(TAG, "synchronizedLock mLock.notify, proxy!=null thread:" + Thread.currentThread());
                        } else {
                            Log.d(TAG, "synchronizedLock mLock.notify, proxy=null thread:" + Thread.currentThread());
                        }
                    } else {
                        Log.d(TAG, "synchronizedLock bindService failed!");
                    }
                } else {
                    Log.d(TAG, "numberService proxy object != null 2");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void sendMsg(Message message) {
        Object objM10817constructorimpl;
        try {
            OperationManualHelper operationManualHelper = INSTANCE;
            operationManualHelper.getClass();
            lockToBindService();
            Messenger messenger = serviceMessenger;
            if (messenger != null) {
                messenger.send(message);
            } else {
                Log.d(TAG, "serviceMessenger is null");
            }
            Context context = appContext;
            SharedPreferencesManager sharedPreferencesManager = context != null ? new SharedPreferencesManager(context) : null;
            String string = message.getData().getString(KEY_REQUEST_TAG);
            if (string != null) {
                tagSet.add(string);
            }
            if (sharedPreferencesManager != null) {
                sharedPreferencesManager.storeStringSet(TAG_SP_KEY, tagSet);
            }
            Log.d(TAG, "unBindService delay 30000 ms");
            ScheduledFuture<?> scheduledFuture2 = scheduledFuture;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(true);
            }
            scheduledFuture = operationManualHelper.getSingleThreadPool().schedule(unbindRunnable, 30000L, TimeUnit.MILLISECONDS);
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(Log.d(TAG, "processSmsMessage end")));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.d(TAG, "processSmsMessage fail: " + thM10818exceptionOrNullimpl);
        }
    }

    public final void sendEvent(Context context, Integer num) {
        if (context == null || num == null) {
            Log.i(TAG, "context or tag is empty");
            return;
        }
        ScheduledExecutorService singleThreadPool = getSingleThreadPool();
        OperationManualHelper$$ExternalSyntheticLambda2 operationManualHelper$$ExternalSyntheticLambda2 = new OperationManualHelper$$ExternalSyntheticLambda2();
        operationManualHelper$$ExternalSyntheticLambda2.f$0 = context;
        operationManualHelper$$ExternalSyntheticLambda2.f$1 = num;
        VarHandle.storeStoreFence();
        singleThreadPool.execute(operationManualHelper$$ExternalSyntheticLambda2);
    }

    public final void sendTag(Context context, String str) {
        if (context == null || str == null) {
            Log.i(TAG, "context or tag is empty");
            return;
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        ScheduledExecutorService singleThreadPool = getSingleThreadPool();
        OperationManualHelper$$ExternalSyntheticLambda1 operationManualHelper$$ExternalSyntheticLambda1 = new OperationManualHelper$$ExternalSyntheticLambda1();
        operationManualHelper$$ExternalSyntheticLambda1.f$0 = str;
        operationManualHelper$$ExternalSyntheticLambda1.f$1 = context;
        operationManualHelper$$ExternalSyntheticLambda1.f$2 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        singleThreadPool.execute(operationManualHelper$$ExternalSyntheticLambda1);
    }
}
