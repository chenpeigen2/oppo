package com.oplus.utrace.sdk;

import com.oplus.utrace.lib.SpanType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UTraceBatch {
    public static final UTraceBatch INSTANCE = new UTraceBatch();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addSpanTags$default(UTraceBatch uTraceBatch, List list, Map map, Map map2, Map map3, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            map2 = null;
        }
        if ((i & 8) != 0) {
            map3 = null;
        }
        uTraceBatch.addSpanTags(list, map, map2, map3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addTraceTags$default(UTraceBatch uTraceBatch, List list, Map map, Map map2, Map map3, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            map2 = null;
        }
        if ((i & 8) != 0) {
            map3 = null;
        }
        uTraceBatch.addTraceTags(list, map, map2, map3);
    }

    public static UTraceContextV2 convertContext(UTraceContext uTraceContext) {
        return uTraceContext instanceof UTraceContextV2 ? (UTraceContextV2) uTraceContext : UTraceContextV2.Companion.fromLegacyObj$utrace_sdk_liteRelease(uTraceContext);
    }

    public static /* synthetic */ void end$default(UTraceBatch uTraceBatch, List list, CompletionType completionType, CompletionType completionType2, int i, Object obj) {
        if ((i & 2) != 0) {
            completionType = CompletionType.GOAHEAD;
        }
        if ((i & 4) != 0) {
            completionType2 = CompletionType.GOAHEAD;
        }
        uTraceBatch.end(list, completionType, completionType2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void error$default(UTraceBatch uTraceBatch, List list, Pair pair, Pair pair2, Pair pair3, int i, Object obj) {
        if ((i & 2) != 0) {
            pair = null;
        }
        if ((i & 4) != 0) {
            pair2 = null;
        }
        if ((i & 8) != 0) {
            pair3 = null;
        }
        uTraceBatch.error(list, pair, pair2, pair3);
    }

    public static /* synthetic */ List start$default(UTraceBatch uTraceBatch, List list, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return uTraceBatch.start(list, str, str2);
    }

    public static /* synthetic */ List startHead$default(UTraceBatch uTraceBatch, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return uTraceBatch.startHead(str, str2);
    }

    public final void addSpanTags(List<? extends UTraceContext> list, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        for (UTraceContext uTraceContext : list) {
            Map<String, String> map4 = map == null ? convertContext(uTraceContext).getSpanType$utrace_sdk_liteRelease() == SpanType.IntentTrace.getValue() ? map3 : map2 : map;
            if (map4 != null) {
                UTrace.addSpanTags(uTraceContext, map4);
            }
        }
    }

    public final void addTraceTags(List<? extends UTraceContext> list, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        for (UTraceContext uTraceContext : list) {
            Map<String, String> map4 = map == null ? convertContext(uTraceContext).getSpanType$utrace_sdk_liteRelease() == SpanType.IntentTrace.getValue() ? map3 : map2 : map;
            if (map4 != null) {
                UTrace.addTraceTags(uTraceContext, map4);
            }
        }
    }

    public final void end(List<? extends UTraceContext> list, CompletionType completionType, CompletionType completionType2) {
        for (UTraceContext uTraceContext : list) {
            UTrace.end$default(uTraceContext, convertContext(uTraceContext).getSpanType$utrace_sdk_liteRelease() == SpanType.IntentTrace.getValue() ? completionType2 : completionType, false, 4, null);
        }
    }

    public final void error(List<? extends UTraceContext> list, Pair<Integer, String> pair, Pair<Integer, String> pair2, Pair<Integer, String> pair3) {
        String second;
        Integer first;
        for (UTraceContext uTraceContext : list) {
            UTraceContextV2 uTraceContextV2ConvertContext = convertContext(uTraceContext);
            String str = null;
            Integer first2 = pair == null ? null : pair.getFirst();
            if (first2 == null) {
                if (uTraceContextV2ConvertContext.getSpanType$utrace_sdk_liteRelease() == SpanType.IntentTrace.getValue()) {
                    if (pair3 != null) {
                        first = pair3.getFirst();
                        first2 = first;
                    }
                    first2 = null;
                } else {
                    if (pair2 != null) {
                        first = pair2.getFirst();
                        first2 = first;
                    }
                    first2 = null;
                }
            }
            String second2 = pair == null ? null : pair.getSecond();
            if (second2 != null) {
                str = second2;
            } else if (uTraceContextV2ConvertContext.getSpanType$utrace_sdk_liteRelease() == SpanType.IntentTrace.getValue()) {
                if (pair3 != null) {
                    second = pair3.getSecond();
                    str = second;
                }
            } else if (pair2 != null) {
                second = pair2.getSecond();
                str = second;
            }
            if (first2 != null) {
                int iIntValue = first2.intValue();
                if (str == null) {
                    str = "";
                }
                UTrace.error(uTraceContext, iIntValue, str);
            }
        }
    }

    public final void setFlag(List<? extends UTraceContext> list, int i, long j) {
        Iterator<? extends UTraceContext> it = list.iterator();
        while (it.hasNext()) {
            UTrace.setFlag(it.next(), i, j);
        }
    }

    public final List<UTraceContext> start(List<? extends UTraceContext> list, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (UTraceContext uTraceContext : list) {
            arrayList.add(UTrace.start$default(uTraceContext, null, convertContext(uTraceContext).getSpanType$utrace_sdk_liteRelease() == SpanType.IntentTrace.getValue() ? str2 : str, 2, null));
        }
        return arrayList;
    }

    public final List<UTraceContext> startHead(String str, String str2) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new UTraceContext[]{UTrace.startHead$default(null, str, null, 5, null), UTrace.startHead$default(null, str2, SpanType.IntentTrace, 1, null)});
    }
}
