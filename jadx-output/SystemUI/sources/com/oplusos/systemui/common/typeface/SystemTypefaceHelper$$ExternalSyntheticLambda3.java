package com.oplusos.systemui.common.typeface;

import android.graphics.Paint;
import android.graphics.Typeface;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SystemTypefaceHelper$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ SystemTypefaceHelper f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objM10817constructorimpl;
        int i = this.f$1;
        try {
            Paint paint = new Paint();
            paint.setTypeface(Typeface.create("sys-sans-en", 0));
            paint.setFontVariationSettings("'wght' " + i);
            objM10817constructorimpl = Result.m10817constructorimpl(paint.getTypeface());
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e(LogUtil.TAG_COMMON, "SystemTypefaceHelper", "Create SansTypeface failed", thM10818exceptionOrNullimpl);
        }
        Typeface typeface = Typeface.DEFAULT;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = typeface;
        }
        return (Typeface) objM10817constructorimpl;
    }
}
