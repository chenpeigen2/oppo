package com.android.wm.shell.apptoweb.data;

import android.util.Slog;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class AppToWebDatastoreRepository$dataStoreFlow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;

    public AppToWebDatastoreRepository$dataStoreFlow$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector flowCollector, Throwable th, Continuation continuation) {
        AppToWebDatastoreRepository$dataStoreFlow$1 appToWebDatastoreRepository$dataStoreFlow$1 = new AppToWebDatastoreRepository$dataStoreFlow$1(continuation);
        appToWebDatastoreRepository$dataStoreFlow$1.L$0 = th;
        return appToWebDatastoreRepository$dataStoreFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th = (Throwable) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!(th instanceof IOException)) {
            throw th;
        }
        Slog.e("AppToWebDatastoreRepository", "Error in reading App-to-Web education related data from datastore,data is stored in a file namedAPP_TO_WEB.pb", th);
        return Unit.INSTANCE;
    }
}
