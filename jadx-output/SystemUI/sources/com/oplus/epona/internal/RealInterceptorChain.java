package com.oplus.epona.internal;

import com.oplus.epona.Call$Callback;
import com.oplus.epona.Interceptor;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.oplus.epona.ResponseCode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RealInterceptorChain {
    public final Call$Callback mCallback;
    public final int mIndex;
    public final List mInterceptors;
    public final boolean mIsAsync;
    public final Request mRequest;

    public RealInterceptorChain(List list, int i, Request request, Call$Callback call$Callback, boolean z) {
        this.mInterceptors = list;
        this.mIndex = i;
        this.mRequest = request;
        this.mCallback = call$Callback;
        this.mIsAsync = z;
    }

    public final void proceed() {
        int size = ((ArrayList) this.mInterceptors).size();
        Call$Callback call$Callback = this.mCallback;
        int i = this.mIndex;
        if (i < size) {
            List list = this.mInterceptors;
            ((Interceptor) ((ArrayList) list).get(i)).intercept(new RealInterceptorChain(list, i + 1, this.mRequest, call$Callback, this.mIsAsync));
            return;
        }
        StringBuilder sb = new StringBuilder();
        Request request = this.mRequest;
        sb.append(request.getComponentName());
        sb.append("#");
        sb.append(request.getActionName());
        sb.append(" cannot be proceeded");
        call$Callback.onReceive(new Response(ResponseCode.FAILED.getCode(), sb.toString()));
    }
}
