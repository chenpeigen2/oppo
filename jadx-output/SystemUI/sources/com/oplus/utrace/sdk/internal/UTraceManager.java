package com.oplus.utrace.sdk.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.LruCache;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.oplus.utrace.lib.IUTraceInterface;
import com.oplus.utrace.lib.NodeID;
import com.oplus.utrace.lib.UTraceRecordV2;
import com.oplus.utrace.sdk.UTraceApp;
import com.oplus.utrace.sdk.UTraceContextV2;
import com.oplus.utrace.sdk.internal.UTraceManager$mHandler$2;
import com.oplus.utrace.utils.Interval;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.SharedPreferencesUtil;
import com.oplus.utrace.utils.TraceUtil;
import com.oplus.utrace.utils.UtilsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UTraceManager {
    private static final String KEY_EXP_TS = "exception_timestamp";
    private static final String TAG = "UTrace.Sdk.Manager";
    private static String bindInfo = "";
    public static int excpCount = 0;
    public static long excpTS = -1;
    public static int mAgentLevel = Integer.MAX_VALUE;
    private static volatile IUTraceInterface mAgentProxy;
    public static volatile boolean mIsBinding;
    public static final UTraceManager INSTANCE = new UTraceManager();
    private static final LinkedList<UTraceRecordV2> mPendingRecords = new LinkedList<>();
    private static final ConcurrentHashMap<NodeID, String> mSpanNamesL1 = new ConcurrentHashMap<>();
    private static final LruCache<NodeID, String> mSpanNamesL2 = new LruCache<>(32);
    private static final Object mSpanNamesLock = new Object();
    private static final Overflow overflow = new Overflow();
    public static final ExecutorService mExecutor = Executors.newSingleThreadExecutor(new UTraceManager$$ExternalSyntheticLambda0());
    private static final Interval logInterval1 = new Interval();
    private static final Interval logInterval2 = new Interval();
    private static final Lazy mHandler$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.utrace.sdk.internal.UTraceManager$mHandler$2

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.utrace.sdk.internal.UTraceManager$mHandler$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends Handler {
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                UTraceManager.INSTANCE.getClass();
                ExecutorService executorService = UTraceManager.mExecutor;
                if (executorService.isShutdown()) {
                    Logs.INSTANCE.i("UTrace.Sdk.Manager", Intrinsics.stringPlus(message, "handleMessage() isShutdown=true ignore msg="));
                    return;
                }
                int i = message.what;
                if (i == 1) {
                    Logs.INSTANCE.d("UTrace.Sdk.Manager", "handleMessage: 触发了MSG_UNBIND消息");
                    UtilsKt.submitSafe(executorService, new UTraceManager$$ExternalSyntheticLambda2(3));
                } else {
                    if (i != 2) {
                        return;
                    }
                    UtilsKt.submitSafe(executorService, new UTraceManager$$ExternalSyntheticLambda2(4));
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            return new AnonymousClass1(TraceUtil.INSTANCE.getCommonLooper());
        }
    });
    private static ServiceConnection mConnection = new UTraceManager$mConnection$1();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class AddTraceResult {
        public static final /* synthetic */ AddTraceResult[] $VALUES;
        public static final AddTraceResult NEED_REBIND;
        public static final AddTraceResult NO_CACHE;
        public static final AddTraceResult OK;
        public static final AddTraceResult REJECT;
        public static final AddTraceResult TIMEOUT;

        static {
            AddTraceResult addTraceResult = new AddTraceResult("OK", 0);
            OK = addTraceResult;
            AddTraceResult addTraceResult2 = new AddTraceResult("REJECT", 1);
            REJECT = addTraceResult2;
            AddTraceResult addTraceResult3 = new AddTraceResult("TIMEOUT", 2);
            TIMEOUT = addTraceResult3;
            AddTraceResult addTraceResult4 = new AddTraceResult("NEED_REBIND", 3);
            NEED_REBIND = addTraceResult4;
            AddTraceResult addTraceResult5 = new AddTraceResult("NO_CACHE", 4);
            NO_CACHE = addTraceResult5;
            $VALUES = new AddTraceResult[]{addTraceResult, addTraceResult2, addTraceResult3, addTraceResult4, addTraceResult5};
        }

        public static AddTraceResult valueOf(String str) {
            return (AddTraceResult) Enum.valueOf(AddTraceResult.class, str);
        }

        public static AddTraceResult[] values() {
            return (AddTraceResult[]) $VALUES.clone();
        }
    }

    public static String genSpanName(UTraceContextV2 uTraceContextV2, UTraceRecordV2.Status status, String str) {
        String str2;
        NodeID current$utrace_sdk_liteRelease = uTraceContextV2.getCurrent$utrace_sdk_liteRelease();
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            synchronized (mSpanNamesLock) {
                str2 = mSpanNamesL1.get(current$utrace_sdk_liteRelease);
                if (str2 == null) {
                    str2 = mSpanNamesL2.get(current$utrace_sdk_liteRelease);
                }
            }
        } else {
            str2 = str;
        }
        String str3 = UTraceApp.mPkgName;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            str3 = str3 + '(' + ((Object) str2) + ')';
        }
        synchronized (mSpanNamesLock) {
            try {
                if (status == UTraceRecordV2.Status.START) {
                    if (str == null || StringsKt__StringsKt.isBlank(str)) {
                        str = null;
                    }
                    if (str != null) {
                        mSpanNamesL1.put(current$utrace_sdk_liteRelease, str);
                    }
                } else {
                    String strRemove = mSpanNamesL1.remove(current$utrace_sdk_liteRelease);
                    if (strRemove != null) {
                        mSpanNamesL2.put(current$utrace_sdk_liteRelease, strRemove);
                    }
                }
            } finally {
            }
        }
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UTraceManager$mHandler$2.AnonymousClass1 getMHandler() {
        return (UTraceManager$mHandler$2.AnonymousClass1) mHandler$delegate.getValue();
    }

    private static /* synthetic */ void getMSpanNamesL2$annotations() {
    }

    public static boolean setExcpTimestamp() {
        int i = excpCount;
        if (i < 3) {
            excpCount = i + 1;
        }
        Logs logs = Logs.INSTANCE;
        logs.i(TAG, Intrinsics.stringPlus(Integer.valueOf(excpCount), "setExcpTimestamp() excpCount="));
        if (excpCount < 3) {
            return false;
        }
        excpTS = System.currentTimeMillis();
        Context context = UTraceApp.mContext;
        if (context == null) {
            return true;
        }
        UTraceManager uTraceManager = INSTANCE;
        logs.i(TAG, Intrinsics.stringPlus(Long.valueOf(uTraceManager.getExcpTS()), "setExcpTimestamp() excpTS="));
        SharedPreferencesUtil.putLong(context, KEY_EXP_TS, uTraceManager.getExcpTS());
        return true;
    }

    public static AddTraceResult tryProxyAddTrace2() {
        Object objM10817constructorimpl;
        int iAddTraces;
        Object objM10817constructorimpl2;
        boolean zCheckInternal = logInterval2.checkInternal();
        if (mAgentProxy == null) {
            if (zCheckInternal) {
                Logs.INSTANCE.i(TAG, "tryProxyAddTrace2 proxy is null. return NEED_REBIND");
            } else {
                Logs.INSTANCE.d(TAG, "tryProxyAddTrace2 proxy is null. return NEED_REBIND");
            }
            return AddTraceResult.NEED_REBIND;
        }
        IUTraceInterface iUTraceInterface = mAgentProxy;
        if (iUTraceInterface == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.oplus.utrace.lib.IUTraceInterface");
            return null;
        }
        LinkedList<UTraceRecordV2> linkedList = mPendingRecords;
        if (linkedList.isEmpty()) {
            if (zCheckInternal) {
                Logs.INSTANCE.i(TAG, "tryProxyAddTrace2 mPendingRecords is empty, return NO_CACHE");
            } else {
                Logs.INSTANCE.d(TAG, "tryProxyAddTrace2 mPendingRecords is empty, return NO_CACHE");
            }
            return AddTraceResult.NO_CACHE;
        }
        if (mAgentLevel >= 3) {
            try {
                Logs logs = Logs.INSTANCE;
                if (logs.getDebuggable()) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedList, 10));
                    Iterator<T> it = linkedList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((UTraceRecordV2) it.next()).getCurrent());
                    }
                    logs.d(TAG, Intrinsics.stringPlus(arrayList, "tryProxyAddTrace2 addTraces records="));
                }
                LinkedList<UTraceRecordV2> linkedList2 = mPendingRecords;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedList2, 10));
                Iterator<T> it2 = linkedList2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((UTraceRecordV2) it2.next()).toJsonString());
                }
                iAddTraces = iUTraceInterface.addTraces(arrayList2);
                String strStringPlus = Intrinsics.stringPlus(Integer.valueOf(iAddTraces), "tryProxyAddTrace2 addTraces returns ");
                if (zCheckInternal) {
                    Logs.INSTANCE.i(TAG, strStringPlus);
                } else {
                    Logs.INSTANCE.d(TAG, strStringPlus);
                }
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            if (iAddTraces != 0) {
                return AddTraceResult.OK;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                Logs.INSTANCE.e(TAG, Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "tryProxyAddTrace, addTraces: "));
                if (thM10818exceptionOrNullimpl instanceof SecurityException) {
                    return AddTraceResult.REJECT;
                }
            }
            mAgentLevel = 2;
        }
        for (UTraceRecordV2 uTraceRecordV2 : mPendingRecords) {
            try {
                if (mAgentLevel == 2) {
                    Logs logs2 = Logs.INSTANCE;
                    logs2.d(TAG, Intrinsics.stringPlus(uTraceRecordV2.getCurrent(), "tryProxyAddTrace2 addTrace2 record="));
                    int iAddTrace2 = iUTraceInterface.addTrace2(uTraceRecordV2.toJsonString());
                    String strStringPlus2 = Intrinsics.stringPlus(Integer.valueOf(iAddTrace2), "tryProxyAddTrace2 addTrace2 returns ");
                    if (zCheckInternal) {
                        logs2.i(TAG, strStringPlus2);
                    } else {
                        logs2.d(TAG, strStringPlus2);
                    }
                    if (iAddTrace2 == 0) {
                        mAgentLevel = 1;
                    }
                }
                if (mAgentLevel == 1) {
                    if (uTraceRecordV2.getType() != UTraceRecordV2.RecordType.START.getValue() && uTraceRecordV2.getType() != UTraceRecordV2.RecordType.ERROR.getValue() && uTraceRecordV2.getType() != UTraceRecordV2.RecordType.END.getValue()) {
                        uTraceRecordV2 = null;
                    }
                    if (uTraceRecordV2 != null) {
                        String strStringPlus3 = Intrinsics.stringPlus(uTraceRecordV2.getCurrent(), "tryProxyAddTrace2 addTrace record=");
                        if (zCheckInternal) {
                            Logs.INSTANCE.i(TAG, strStringPlus3);
                        } else {
                            Logs.INSTANCE.d(TAG, strStringPlus3);
                        }
                        iUTraceInterface.addTrace(uTraceRecordV2.toLegacyObj());
                    }
                }
                objM10817constructorimpl2 = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl2 != null) {
                Logs.INSTANCE.e(TAG, Intrinsics.stringPlus(thM10818exceptionOrNullimpl2.getMessage(), "tryProxyAddTrace, addTraces: "));
                return thM10818exceptionOrNullimpl2 instanceof SecurityException ? AddTraceResult.REJECT : AddTraceResult.NEED_REBIND;
            }
        }
        return AddTraceResult.OK;
    }

    public final void addTrace(UTraceContextV2 uTraceContextV2, long j, long j2, UTraceRecordV2.Status status, UTraceRecordV2.RecordType recordType, int i, String str, int i2, String str2, Map<String, String> map) {
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder("addTrace() myCtx=");
        sb.append(uTraceContextV2);
        sb.append(" status=");
        sb.append(status);
        sb.append(" hasError=");
        sb.append(i2);
        sb.append(" recordType=");
        sb.append(recordType);
        sb.append(" info=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(i, str, " statusCode=", " startTime=", sb);
        sb.append(j);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, " endTime=", j2, " spanName=");
        sb.append((Object) str2);
        logs.d(TAG, sb.toString());
        ExecutorService executorService = mExecutor;
        UTraceManager$$ExternalSyntheticLambda1 uTraceManager$$ExternalSyntheticLambda1 = new UTraceManager$$ExternalSyntheticLambda1();
        uTraceManager$$ExternalSyntheticLambda1.f$0 = uTraceContextV2;
        uTraceManager$$ExternalSyntheticLambda1.f$1 = status;
        uTraceManager$$ExternalSyntheticLambda1.f$2 = str2;
        uTraceManager$$ExternalSyntheticLambda1.f$3 = j;
        uTraceManager$$ExternalSyntheticLambda1.f$4 = j2;
        uTraceManager$$ExternalSyntheticLambda1.f$5 = str;
        uTraceManager$$ExternalSyntheticLambda1.f$6 = i2;
        uTraceManager$$ExternalSyntheticLambda1.f$7 = i;
        uTraceManager$$ExternalSyntheticLambda1.f$8 = recordType;
        uTraceManager$$ExternalSyntheticLambda1.f$9 = map;
        VarHandle.storeStoreFence();
        UtilsKt.submitSafe(executorService, uTraceManager$$ExternalSyntheticLambda1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addTraceInThread(com.oplus.utrace.lib.UTraceRecordV2 r22) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.utrace.sdk.internal.UTraceManager.addTraceInThread(com.oplus.utrace.lib.UTraceRecordV2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean bindService() {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.utrace.sdk.internal.UTraceManager.bindService():boolean");
    }

    public final void crossDevice$utrace_sdk_liteRelease(String str) {
    }

    public final int getExcpCount() {
        return excpCount;
    }

    public final long getExcpTS() {
        return excpTS;
    }

    public final void resetUnbindMessage() {
        getMHandler().removeMessages(1);
        if (mExecutor.isShutdown()) {
            Logs.INSTANCE.i(TAG, "resetUnbindMessage() isShutdown=true");
        } else {
            getMHandler().sendEmptyMessageDelayed(1, 10000L);
        }
        Logs.INSTANCE.d(TAG, "resetUnbindMessage:Reset the MSG_UNBIND message");
    }

    public final void setExcpCount(int i) {
        excpCount = i;
    }

    public final void setExcpTS(long j) {
        excpTS = j;
    }

    public final void unBindService() {
        Object objM10817constructorimpl;
        Logs.INSTANCE.d(TAG, "unBindService()");
        bindInfo = "unbinding";
        boolean z = true;
        getMHandler().removeMessages(1);
        if (!mIsBinding && mAgentProxy == null) {
            z = false;
        }
        Unit unit = null;
        mAgentProxy = null;
        mIsBinding = false;
        if (z) {
            try {
                Context context = UTraceApp.mContext;
                if (context != null) {
                    context.unbindService(mConnection);
                    unit = Unit.INSTANCE;
                }
                objM10817constructorimpl = Result.m10817constructorimpl(unit);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl == null) {
                return;
            }
            Logs.INSTANCE.e(TAG, "unBindService() error: " + ((Object) thM10818exceptionOrNullimpl.getMessage()) + '.');
        }
    }

    public final void uninit$utrace_sdk_liteRelease() {
        Logs.INSTANCE.i(TAG, "uninit()");
        getMHandler().removeMessages(1);
        getMHandler().removeMessages(2);
        ExecutorService executorService = mExecutor;
        UtilsKt.submitSafe(executorService, new UTraceManager$$ExternalSyntheticLambda2(0));
        executorService.shutdown();
    }
}
