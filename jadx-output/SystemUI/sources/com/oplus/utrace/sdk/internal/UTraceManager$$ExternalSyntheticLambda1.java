package com.oplus.utrace.sdk.internal;

import com.oplus.utrace.lib.NodeID;
import com.oplus.utrace.lib.UTraceRecordV2;
import com.oplus.utrace.sdk.UTraceContextV2;
import com.oplus.utrace.utils.Logs;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class UTraceManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ UTraceContextV2 f$0;
    public /* synthetic */ UTraceRecordV2.Status f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ UTraceRecordV2.RecordType f$8;
    public /* synthetic */ Map f$9;

    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        UTraceContextV2 uTraceContextV2 = this.f$0;
        UTraceRecordV2.Status status = this.f$1;
        String str = this.f$2;
        long j = this.f$3;
        long j2 = this.f$4;
        String str2 = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        UTraceRecordV2.RecordType recordType = this.f$8;
        Map map = this.f$9;
        UTraceManager uTraceManager = UTraceManager.INSTANCE;
        try {
            String traceID$utrace_sdk_liteRelease = uTraceContextV2.getTraceID$utrace_sdk_liteRelease();
            NodeID current$utrace_sdk_liteRelease = uTraceContextV2.getCurrent$utrace_sdk_liteRelease();
            NodeID parent$utrace_sdk_liteRelease = uTraceContextV2.getParent$utrace_sdk_liteRelease();
            uTraceManager.getClass();
            uTraceManager.addTraceInThread(new UTraceRecordV2(traceID$utrace_sdk_liteRelease, current$utrace_sdk_liteRelease, parent$utrace_sdk_liteRelease, UTraceManager.genSpanName(uTraceContextV2, status, str), j, j2, status.getValue(), str2, i, i2, recordType.getValue(), uTraceContextV2.getSpanType$utrace_sdk_liteRelease(), map));
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        Logs.INSTANCE.e("UTrace.Sdk.Manager", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "addTrace error: "), thM10818exceptionOrNullimpl);
    }
}
