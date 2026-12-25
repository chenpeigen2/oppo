package com.android.systemui.decor;

import android.graphics.Path;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.commandline.ArgParseError;
import com.android.systemui.statusbar.commandline.ValueParser;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RoundedCornerSubCommand$special$$inlined$map$1 implements ValueParser {
    public /* synthetic */ ValueParser $this_map;

    @Override // com.android.systemui.statusbar.commandline.ValueParser
    /* renamed from: parseValue-IoAF18A, reason: not valid java name */
    public final Object mo5703parseValueIoAF18A(String str) {
        Object objMo5703parseValueIoAF18A = this.$this_map.mo5703parseValueIoAF18A(str);
        if (objMo5703parseValueIoAF18A instanceof Result.Failure) {
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objMo5703parseValueIoAF18A);
            thM10818exceptionOrNullimpl.getClass();
            return Result.m10817constructorimpl(ResultKt.createFailure(thM10818exceptionOrNullimpl));
        }
        ResultKt.throwOnFailure(objMo5703parseValueIoAF18A);
        Path pathOrNull = ScreenDecorCommandKt.toPathOrNull((String) objMo5703parseValueIoAF18A);
        return pathOrNull != null ? Result.m10817constructorimpl(pathOrNull) : Result.m10817constructorimpl(ResultKt.createFailure(new ArgParseError(FileProvider$$ExternalSyntheticOutline0.m("Failed to transform value ", str))));
    }
}
