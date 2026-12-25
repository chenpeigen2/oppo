package com.oplus.systemui.seedlingservice.utils;

import android.net.Uri;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UriExtKt {
    private static final String TAG = "UriExt";
    private static final String URI_RESOURCE_ID_KEY = "resourceId";

    public static final Integer toResourceId(Uri uri) {
        String queryParameter = uri.getQueryParameter(URI_RESOURCE_ID_KEY);
        if (queryParameter != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter);
        }
        return null;
    }

    public static final Uri toUri(int i) {
        return new Uri.Builder().scheme("android.resource").appendQueryParameter(URI_RESOURCE_ID_KEY, String.valueOf(i)).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Uri updateQueryParameter(Uri uri, String str, String str2) {
        Uri uriM10817constructorimpl;
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (String str3 : queryParameterNames) {
                builderClearQuery.appendQueryParameter(str3, Intrinsics.areEqual(str3, str) ? str2 : uri.getQueryParameter(str3));
            }
            uriM10817constructorimpl = Result.m10817constructorimpl(builderClearQuery.build());
        } catch (Throwable th) {
            uriM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(uriM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w(TAG, "Uri.updateQueryParameter onFailure " + thM10818exceptionOrNullimpl.getMessage());
        }
        if (!(uriM10817constructorimpl instanceof Result.Failure)) {
            uri = uriM10817constructorimpl;
        }
        return uri;
    }
}
