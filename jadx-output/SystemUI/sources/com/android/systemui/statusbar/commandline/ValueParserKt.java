package com.android.systemui.statusbar.commandline;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ValueParserKt {
    private static final ValueParser parseString = ValueParserKt$parseInt$1.INSTANCE$4;
    private static final ValueParser parseBoolean = ValueParserKt$parseInt$1.INSTANCE$1;
    private static final ValueParser parseInt = ValueParserKt$parseInt$1.INSTANCE;
    private static final ValueParser parseFloat = ValueParserKt$parseInt$1.INSTANCE$3;
    private static final ValueParser parseColor = ValueParserKt$parseInt$1.INSTANCE$2;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.commandline.ValueParserKt$map$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueParser {
        public /* synthetic */ ValueParser $this_map;
        public /* synthetic */ Function1 $transform;

        @Override // com.android.systemui.statusbar.commandline.ValueParser
        /* renamed from: parseValue-IoAF18A */
        public final Object mo5703parseValueIoAF18A(String str) {
            Object objMo5703parseValueIoAF18A = this.$this_map.mo5703parseValueIoAF18A(str);
            Function1 function1 = this.$transform;
            if (objMo5703parseValueIoAF18A instanceof Result.Failure) {
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objMo5703parseValueIoAF18A);
                thM10818exceptionOrNullimpl.getClass();
                return Result.m10817constructorimpl(ResultKt.createFailure(thM10818exceptionOrNullimpl));
            }
            ResultKt.throwOnFailure(objMo5703parseValueIoAF18A);
            Object objInvoke = function1.invoke(objMo5703parseValueIoAF18A);
            return objInvoke != null ? Result.m10817constructorimpl(objInvoke) : Result.m10817constructorimpl(ResultKt.createFailure(new ArgParseError(FileProvider$$ExternalSyntheticOutline0.m("Failed to transform value ", str))));
        }
    }

    public static final <R, T> Object flatMap(Object obj, Function1 function1) {
        if (!(obj instanceof Result.Failure)) {
            ResultKt.throwOnFailure(obj);
            return ((Result) function1.invoke(obj)).m10820unboximpl();
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(obj);
        thM10818exceptionOrNullimpl.getClass();
        return Result.m10817constructorimpl(ResultKt.createFailure(thM10818exceptionOrNullimpl));
    }

    public static final <A, B> ValueParser map(ValueParser valueParser, Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_map = valueParser;
        anonymousClass1.$transform = function1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
