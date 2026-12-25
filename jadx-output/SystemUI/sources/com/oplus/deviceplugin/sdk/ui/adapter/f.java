package com.oplus.deviceplugin.sdk.ui.adapter;

import android.net.Uri;
import android.os.Bundle;
import com.oplus.deviceplugin.sdk.entity.ClickEvent;
import com.oplus.deviceplugin.sdk.entity.ClickParam;
import com.oplus.deviceplugin.sdk.port.a;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class f extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ g b;
    public final /* synthetic */ ClickEvent c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, ClickEvent clickEvent, Continuation continuation) {
        super(2, continuation);
        this.b = gVar;
        this.c = clickEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new f(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM10817constructorimpl;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PluginLog pluginLog = PluginLog.INSTANCE;
            pluginLog.i("ItemClickProcessor", "handleClickEvent: provider");
            a aVar = this.b.b;
            Uri uri = Uri.parse(this.c.getUri());
            String method = this.c.getMethod();
            g gVar = this.b;
            List<ClickParam> params = this.c.getParams();
            gVar.getClass();
            pluginLog.i("ItemClickProcessor", "parseProviderParams: params=" + params);
            Bundle bundle = new Bundle();
            for (ClickParam clickParam : params) {
                try {
                    int i2 = e.a[clickParam.getFormat().ordinal()];
                    if (i2 == 1) {
                        bundle.putInt(clickParam.getKey(), Integer.parseInt(clickParam.getValue()));
                    } else if (i2 == 2) {
                        bundle.putString(clickParam.getKey(), clickParam.getValue());
                    } else if (i2 == 3) {
                        bundle.putBoolean(clickParam.getKey(), Boolean.parseBoolean(clickParam.getValue()));
                    }
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    PluginLog.INSTANCE.e("ItemClickProcessor", "parse provider params error:" + thM10818exceptionOrNullimpl.getMessage());
                }
            }
            this.a = 1;
            if (((com.oplus.deviceplugin.sdk.data.a) aVar).a(uri, method, "", bundle) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
