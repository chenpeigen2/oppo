package com.oplus.systemui.plugins.qs.customize.data.roomdatabase;

import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.LocCache;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Converters {
    public static final Companion Companion = new Companion();
    private static final String SEPARATOR = ",";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final String locToString(Loc loc) {
        return loc.getPageIndex() + "," + loc.getStartCol() + "," + loc.getStartRow();
    }

    public final String spanSizeToString(SpanSize spanSize) {
        return spanSize.getColSpan() + "," + spanSize.getRowSpan();
    }

    public final Loc stringToLoc(String str) {
        Object objM10817constructorimpl;
        try {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ",", 0, false, 6);
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default(str, ",", 0, 6);
            objM10817constructorimpl = Result.m10817constructorimpl(LocCache.INSTANCE.loc(Integer.parseInt(str.substring(0, iIndexOf$default)), Integer.parseInt(str.substring(iIndexOf$default + 1, iLastIndexOf$default)), Integer.parseInt(str.substring(iLastIndexOf$default + 1, str.length()))));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            objM10817constructorimpl = LocCache.loc$default(LocCache.INSTANCE, 0, 0, 7);
        }
        return (Loc) objM10817constructorimpl;
    }

    public final SpanSize stringToSpanSize(String str) {
        Object objM10817constructorimpl;
        try {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ",", 0, false, 6);
            objM10817constructorimpl = Result.m10817constructorimpl(SpanCache.INSTANCE.spanSize(Integer.parseInt(str.substring(0, iIndexOf$default)), Integer.parseInt(str.substring(iIndexOf$default + 1, str.length()))));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            objM10817constructorimpl = SpanCache.INSTANCE.spanSize(1, 1);
        }
        return (SpanSize) objM10817constructorimpl;
    }
}
