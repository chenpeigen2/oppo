package com.oplus.utrace.sdk;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.utrace.lib.NodeID;
import com.oplus.utrace.lib.SdkConfigData;
import com.oplus.utrace.lib.SpanType;
import com.oplus.utrace.lib.UTraceRecordV2;
import com.oplus.utrace.sdk.UTraceContextV2;
import com.oplus.utrace.sdk.internal.SdkConfig;
import com.oplus.utrace.sdk.internal.UTraceManager;
import com.oplus.utrace.utils.Interval;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.TraceUtil;
import com.oplus.zoom.common.ZoomParameterHelper;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UTrace {
    public static final UTrace INSTANCE = new UTrace();
    private static final AtomicInteger nodeSeq = new AtomicInteger(0);
    private static final Interval logInterval1 = new Interval();
    private static final Interval logInterval2 = new Interval();
    private static final ThreadLocal<UTraceContext> currentContext = new ThreadLocal<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CompletionType.values().length];
            iArr[CompletionType.COMPLETE.ordinal()] = 1;
            iArr[CompletionType.RETURN.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void addSpanTags(UTraceContext uTraceContext, Map<String, String> map) {
        Object objM10817constructorimpl;
        UTraceContextV2 uTraceContextV2CheckCtx;
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d("UTrace.Sdk", "addSpanTags() myCtx=" + uTraceContext + " tags=" + map);
        }
        try {
            INSTANCE.getClass();
            uTraceContextV2CheckCtx = checkCtx(uTraceContext);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (uTraceContextV2CheckCtx == null) {
            return;
        }
        traceLog(uTraceContextV2CheckCtx, 4, Intrinsics.stringPlus(map, "addSpanTags, tags: "));
        if (uTraceContextV2CheckCtx.getValid$utrace_sdk_liteRelease() == UTraceContextV2.Valid.VALID.getValue() && TraceUtil.switchOn$utrace_sdk_liteRelease()) {
            UTraceManager.INSTANCE.addTrace(uTraceContextV2CheckCtx, 0L, System.currentTimeMillis(), UTraceRecordV2.Status.START, UTraceRecordV2.RecordType.SPAN_TAG, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 32) != 0 ? 0 : 0, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 64) != 0 ? "" : null, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 128) != 0 ? UTraceRecordV2.StatusError.NO_ERROR.getValue() : 0, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 256) != 0 ? null : null, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 512) != 0 ? MapsKt__MapsKt.emptyMap() : map);
        }
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        Logs.INSTANCE.e("UTrace.Sdk", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "addSpanTags failure "), thM10818exceptionOrNullimpl);
    }

    public static final void addTraceTags(UTraceContext uTraceContext, Map<String, String> map) {
        Object objM10817constructorimpl;
        UTraceContextV2 uTraceContextV2CheckCtx;
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d("UTrace.Sdk", "addTraceTags() myCtx=" + uTraceContext + " tags=" + map);
        }
        try {
            INSTANCE.getClass();
            uTraceContextV2CheckCtx = checkCtx(uTraceContext);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (uTraceContextV2CheckCtx == null) {
            return;
        }
        traceLog(uTraceContextV2CheckCtx, 4, Intrinsics.stringPlus(map, "addTraceTags, tags: "));
        if (uTraceContextV2CheckCtx.getValid$utrace_sdk_liteRelease() == UTraceContextV2.Valid.VALID.getValue() && TraceUtil.switchOn$utrace_sdk_liteRelease()) {
            UTraceManager.INSTANCE.addTrace(uTraceContextV2CheckCtx, 0L, System.currentTimeMillis(), UTraceRecordV2.Status.START, UTraceRecordV2.RecordType.TRACE_TAG, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 32) != 0 ? 0 : 0, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 64) != 0 ? "" : null, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 128) != 0 ? UTraceRecordV2.StatusError.NO_ERROR.getValue() : 0, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 256) != 0 ? null : null, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 512) != 0 ? MapsKt__MapsKt.emptyMap() : map);
        }
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        Logs.INSTANCE.e("UTrace.Sdk", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "addTraceTags failure "), thM10818exceptionOrNullimpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oplus.utrace.sdk.UTraceContextV2 checkCtx(com.oplus.utrace.sdk.UTraceContext r5) {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            goto L39
        L4:
            java.lang.String r1 = r5.getTraceID$utrace_sdk_liteRelease()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto Lf
            goto L39
        Lf:
            com.oplus.utrace.lib.NodeID r1 = r5.getParent$utrace_sdk_liteRelease()
            r2 = 20
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2b
            com.oplus.utrace.lib.NodeID r1 = r5.getParent$utrace_sdk_liteRelease()
            r1.getClass()
            java.lang.String r1 = com.oplus.utrace.lib.NodeID.getSpanID$default(r1, r4, r3, r0)
            int r1 = r1.length()
            if (r1 <= r2) goto L2b
            goto L39
        L2b:
            com.oplus.utrace.lib.NodeID r1 = r5.getCurrent$utrace_sdk_liteRelease()
            java.lang.String r1 = com.oplus.utrace.lib.NodeID.getSpanID$default(r1, r4, r3, r0)
            int r1 = r1.length()
            if (r1 <= r2) goto L3a
        L39:
            return r0
        L3a:
            boolean r0 = r5 instanceof com.oplus.utrace.sdk.UTraceContextV2
            if (r0 == 0) goto L41
            com.oplus.utrace.sdk.UTraceContextV2 r5 = (com.oplus.utrace.sdk.UTraceContextV2) r5
            return r5
        L41:
            com.oplus.utrace.sdk.UTraceContextV2$Companion r0 = com.oplus.utrace.sdk.UTraceContextV2.Companion
            com.oplus.utrace.sdk.UTraceContextV2 r5 = r0.fromLegacyObj$utrace_sdk_liteRelease(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.utrace.sdk.UTrace.checkCtx(com.oplus.utrace.sdk.UTraceContext):com.oplus.utrace.sdk.UTraceContextV2");
    }

    public static final void clearContext() {
        currentContext.remove();
    }

    public static final void end(UTraceContext uTraceContext, CompletionType completionType, boolean z) {
        Object objM10817constructorimpl;
        UTraceContextV2 uTraceContextV2CheckCtx;
        try {
            INSTANCE.getClass();
            uTraceContextV2CheckCtx = checkCtx(uTraceContext);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (uTraceContextV2CheckCtx == null) {
            return;
        }
        traceLog(uTraceContextV2CheckCtx, 4, Intrinsics.stringPlus(completionType, "end, completionType: "));
        if (uTraceContextV2CheckCtx.getValid$utrace_sdk_liteRelease() == UTraceContextV2.Valid.VALID.getValue() && TraceUtil.switchOn$utrace_sdk_liteRelease()) {
            UTraceManager uTraceManager = UTraceManager.INSTANCE;
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = WhenMappings.$EnumSwitchMapping$0[completionType.ordinal()];
            uTraceManager.addTrace(uTraceContextV2CheckCtx, 0L, jCurrentTimeMillis, i != 1 ? i != 2 ? UTraceRecordV2.Status.END_GO_AHEAD : UTraceRecordV2.Status.END_RETURN : UTraceRecordV2.Status.END_COMPLETE, UTraceRecordV2.RecordType.END, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 32) != 0 ? 0 : 0, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 64) != 0 ? "" : null, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 128) != 0 ? UTraceRecordV2.StatusError.NO_ERROR.getValue() : 0, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 256) != 0 ? null : null, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 512) != 0 ? MapsKt__MapsKt.emptyMap() : null);
        }
        clearContext();
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        Logs.INSTANCE.e("UTrace.Sdk", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "UTrace.end failure "), thM10818exceptionOrNullimpl);
    }

    public static /* synthetic */ void end$default(UTraceContext uTraceContext, CompletionType completionType, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            completionType = CompletionType.GOAHEAD;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        end(uTraceContext, completionType, z);
    }

    @Deprecated
    public static final void error(UTraceContext uTraceContext, String str) {
        Object objM10817constructorimpl;
        UTraceContextV2 uTraceContextV2CheckCtx;
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d("UTrace.Sdk", "error() myCtx=" + uTraceContext + " errorInfo=" + str);
            logs.w("UTrace.Sdk", "error(UTraceContext, String) 方法已废弃，请调用 error(UTraceContext, Int, String) 方法。", new IllegalAccessException("本方法已废弃"));
        }
        try {
            INSTANCE.getClass();
            uTraceContextV2CheckCtx = checkCtx(uTraceContext);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (uTraceContextV2CheckCtx == null) {
            return;
        }
        errorImpl(uTraceContextV2CheckCtx, StringsKt__StringsKt.isBlank(str) ? -1 : -3, str);
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        Logs.INSTANCE.e("UTrace.Sdk", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "error() failure "), thM10818exceptionOrNullimpl);
    }

    public static void errorImpl(UTraceContextV2 uTraceContextV2, int i, String str) {
        String strSubstring = str;
        traceLog(uTraceContextV2, 6, KeyguardLogger$$ExternalSyntheticOutline0.m("error, errorCode: ", i, ", errorInfo: ", strSubstring));
        if (uTraceContextV2.getValid$utrace_sdk_liteRelease() == UTraceContextV2.Valid.VALID.getValue() && TraceUtil.switchOn$utrace_sdk_liteRelease()) {
            UTraceManager uTraceManager = UTraceManager.INSTANCE;
            long jCurrentTimeMillis = System.currentTimeMillis();
            UTraceRecordV2.Status status = UTraceRecordV2.Status.START;
            UTraceRecordV2.RecordType recordType = UTraceRecordV2.RecordType.ERROR;
            if (strSubstring.length() > 500) {
                strSubstring = strSubstring.substring(0, 500);
            }
            uTraceManager.addTrace(uTraceContextV2, 0L, jCurrentTimeMillis, status, recordType, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 32) != 0 ? 0 : i, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 64) != 0 ? "" : strSubstring, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 128) != 0 ? UTraceRecordV2.StatusError.NO_ERROR.getValue() : UTraceRecordV2.StatusError.ERROR.getValue(), (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 256) != 0 ? null : null, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 512) != 0 ? MapsKt__MapsKt.emptyMap() : null);
        }
    }

    public static NodeID generateNodeID(String str) {
        String strGenSpanId;
        if (str == null) {
            strGenSpanId = TraceUtil.genSpanId();
        } else {
            if (str.length() > 20) {
                str = str.substring(0, 20);
            }
            strGenSpanId = TraceUtil.genSpanId(str);
        }
        return new NodeID(strGenSpanId, nodeSeq.getAndIncrement() & Integer.MAX_VALUE);
    }

    public static final UTraceContext getContext() {
        return currentContext.get();
    }

    public static final void setContext(UTraceContext uTraceContext) {
        currentContext.set(uTraceContext);
    }

    public static final void setFlag(UTraceContext uTraceContext, int i, long j) {
        Object objM10817constructorimpl;
        UTraceContextV2 uTraceContextV2CheckCtx;
        final String str = "setFlags() myCtx=" + uTraceContext + " flag=" + i + " value=" + j;
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d("UTrace.Sdk", str);
        } else {
            logInterval2.exec(new Function0() { // from class: com.oplus.utrace.sdk.UTrace$setFlag$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Logs.INSTANCE.i("UTrace.Sdk", str);
                    return Unit.INSTANCE;
                }
            });
        }
        try {
            INSTANCE.getClass();
            uTraceContextV2CheckCtx = checkCtx(uTraceContext);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (uTraceContextV2CheckCtx == null) {
            return;
        }
        if (uTraceContextV2CheckCtx.getValid$utrace_sdk_liteRelease() == UTraceContextV2.Valid.VALID.getValue() && TraceUtil.switchOn$utrace_sdk_liteRelease()) {
            UTraceManager.INSTANCE.addTrace(uTraceContextV2CheckCtx, 0L, System.currentTimeMillis(), UTraceRecordV2.Status.START, UTraceRecordV2.RecordType.TRACE_FLAG, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 32) != 0 ? 0 : 0, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 64) != 0 ? "" : null, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 128) != 0 ? UTraceRecordV2.StatusError.NO_ERROR.getValue() : 0, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 256) != 0 ? null : null, (ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP & 512) != 0 ? MapsKt__MapsKt.emptyMap() : MapsKt__MapsJVMKt.mapOf(TuplesKt.to(String.valueOf(i), String.valueOf(j))));
        }
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        Logs.INSTANCE.e("UTrace.Sdk", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "setFlag failure "), thM10818exceptionOrNullimpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.oplus.utrace.sdk.UTraceContext start(com.oplus.utrace.sdk.UTraceContext r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.utrace.sdk.UTrace.start(com.oplus.utrace.sdk.UTraceContext, java.lang.String, java.lang.String):com.oplus.utrace.sdk.UTraceContext");
    }

    public static /* synthetic */ UTraceContext start$default(UTraceContext uTraceContext, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return start(uTraceContext, str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.oplus.utrace.sdk.UTraceContext startHead(java.lang.String r16, java.lang.String r17, com.oplus.utrace.lib.SpanType r18) {
        /*
            java.lang.String r1 = "UTrace.Sdk"
            java.lang.String r0 = "startHead() myCtx="
            com.oplus.utrace.sdk.UTraceContextV2 r2 = new com.oplus.utrace.sdk.UTraceContextV2
            java.lang.String r3 = com.oplus.utrace.utils.TraceUtil.genTraceId()
            com.oplus.utrace.sdk.UTrace r4 = com.oplus.utrace.sdk.UTrace.INSTANCE
            r4.getClass()
            com.oplus.utrace.lib.NodeID r4 = generateNodeID(r16)
            int r6 = r18.getValue()
            r9 = 48
            r10 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            setContext(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "startHead, spanName: "
            r3.<init>(r4)
            r13 = r17
            r3.append(r13)
            java.lang.String r4 = ", spanType: "
            r3.append(r4)
            r4 = r18
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r4 = 4
            traceLog(r2, r4, r3)
            boolean r3 = com.oplus.utrace.utils.TraceUtil.switchOn$utrace_sdk_liteRelease()     // Catch: java.lang.Throwable -> L75
            com.oplus.utrace.utils.Logs r4 = com.oplus.utrace.utils.Logs.INSTANCE     // Catch: java.lang.Throwable -> L75
            boolean r5 = r4.getDebuggable()     // Catch: java.lang.Throwable -> L75
            if (r5 == 0) goto L77
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L75
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L75
            r5.append(r2)     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = " UTraceApp.mEnabled="
            r5.append(r0)     // Catch: java.lang.Throwable -> L75
            com.oplus.utrace.sdk.UTraceApp r0 = com.oplus.utrace.sdk.UTraceApp.INSTANCE     // Catch: java.lang.Throwable -> L75
            boolean r0 = r0.getMEnabled$utrace_sdk_liteRelease()     // Catch: java.lang.Throwable -> L75
            r5.append(r0)     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = " switchOn="
            r5.append(r0)     // Catch: java.lang.Throwable -> L75
            r5.append(r3)     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L75
            r4.d(r1, r0)     // Catch: java.lang.Throwable -> L75
            goto L81
        L75:
            r0 = move-exception
            goto La5
        L77:
            com.oplus.utrace.utils.Interval r0 = com.oplus.utrace.sdk.UTrace.logInterval1     // Catch: java.lang.Throwable -> L75
            com.oplus.utrace.sdk.UTrace$startHead$1$1 r4 = new com.oplus.utrace.sdk.UTrace$startHead$1$1     // Catch: java.lang.Throwable -> L75
            r4.<init>()     // Catch: java.lang.Throwable -> L75
            r0.exec(r4)     // Catch: java.lang.Throwable -> L75
        L81:
            if (r3 == 0) goto L9e
            r3 = r2
            com.oplus.utrace.sdk.internal.UTraceManager r2 = com.oplus.utrace.sdk.internal.UTraceManager.INSTANCE     // Catch: java.lang.Throwable -> L9b
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9b
            com.oplus.utrace.lib.UTraceRecordV2$Status r8 = com.oplus.utrace.lib.UTraceRecordV2.Status.START     // Catch: java.lang.Throwable -> L9b
            com.oplus.utrace.lib.UTraceRecordV2$RecordType r9 = com.oplus.utrace.lib.UTraceRecordV2.RecordType.START     // Catch: java.lang.Throwable -> L9b
            r14 = 0
            r15 = 736(0x2e0, float:1.031E-42)
            r6 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            com.oplus.utrace.sdk.internal.UTraceManager.addTrace$default(r2, r3, r4, r6, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L9b
            r2 = r3
            goto L9e
        L9b:
            r0 = move-exception
            r2 = r3
            goto La5
        L9e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L75
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L75
            goto Lad
        La5:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        Lad:
            java.lang.Throwable r0 = kotlin.Result.m10818exceptionOrNullimpl(r0)
            if (r0 != 0) goto Lb4
            goto Lbd
        Lb4:
            com.oplus.utrace.utils.Logs r3 = com.oplus.utrace.utils.Logs.INSTANCE
            java.lang.String r4 = r0.getMessage()
            r3.e(r1, r4, r0)
        Lbd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.utrace.sdk.UTrace.startHead(java.lang.String, java.lang.String, com.oplus.utrace.lib.SpanType):com.oplus.utrace.sdk.UTraceContext");
    }

    public static /* synthetic */ UTraceContext startHead$default(String str, String str2, SpanType spanType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            spanType = SpanType.CodeSpans;
        }
        return startHead(str, str2, spanType);
    }

    public static void traceLog(UTraceContextV2 uTraceContextV2, int i, String str) {
        ULog.INSTANCE.getTempCtx$utrace_sdk_liteRelease().set(uTraceContextV2);
        int spanType$utrace_sdk_liteRelease = uTraceContextV2.getSpanType$utrace_sdk_liteRelease();
        SdkConfigData.TraceLogCtrl traceLogCtrl = SdkConfig.INSTANCE.getTraceLogCtrl();
        if (!(spanType$utrace_sdk_liteRelease == SpanType.CodeSpans.getValue() ? traceLogCtrl.getCodeUseInfo() : traceLogCtrl.getIntentUseInfo())) {
            i = 3;
        }
        ULog.println(i, "UTrace.Sdk", str);
    }

    public static final void error(UTraceContext uTraceContext, int i, String str) {
        Object objM10817constructorimpl;
        UTraceContextV2 uTraceContextV2CheckCtx;
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d("UTrace.Sdk", "error() myCtx=" + uTraceContext + " errorCode=" + i + " errorInfo=" + str);
        }
        try {
            INSTANCE.getClass();
            uTraceContextV2CheckCtx = checkCtx(uTraceContext);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (uTraceContextV2CheckCtx == null) {
            return;
        }
        errorImpl(uTraceContextV2CheckCtx, i, str);
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        Logs.INSTANCE.e("UTrace.Sdk", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "UTrace.error failure "), thM10818exceptionOrNullimpl);
    }

    public static final void end(UTraceContext uTraceContext, CompletionType completionType) {
        end$default(uTraceContext, completionType, false, 4, null);
    }

    public static final void end(UTraceContext uTraceContext) {
        end$default(uTraceContext, null, false, 6, null);
    }

    public static final UTraceContext startHead(String str) {
        return startHead$default(str, null, null, 6, null);
    }

    public static final UTraceContext startHead(String str, String str2) {
        return startHead$default(str, str2, null, 4, null);
    }

    public static final UTraceContext startHead() {
        return startHead$default(null, null, null, 7, null);
    }

    public static final UTraceContext start(UTraceContext uTraceContext, String str) {
        return start$default(uTraceContext, str, null, 4, null);
    }

    public static final UTraceContext start(UTraceContext uTraceContext) {
        return start$default(uTraceContext, null, null, 6, null);
    }
}
