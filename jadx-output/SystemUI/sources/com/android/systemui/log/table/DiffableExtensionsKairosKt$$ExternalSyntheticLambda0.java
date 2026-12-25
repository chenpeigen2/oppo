package com.android.systemui.log.table;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DiffableExtensionsKairosKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Ref$BooleanRef f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                TableLogBuffer tableLogBuffer = this.f$0;
                String str = this.f$1;
                String str2 = this.f$2;
                Ref$BooleanRef ref$BooleanRef = this.f$3;
                tableLogBuffer.logChange(str, str2, (String) obj2, ref$BooleanRef.element);
                ref$BooleanRef.element = false;
                break;
            case 1:
                TableLogBuffer tableLogBuffer2 = this.f$0;
                String str3 = this.f$1;
                String str4 = this.f$2;
                Ref$BooleanRef ref$BooleanRef2 = this.f$3;
                tableLogBuffer2.logChange(str3, str4, ((List) obj2).toString(), ref$BooleanRef2.element);
                ref$BooleanRef2.element = false;
                break;
            case 2:
                TableLogBuffer tableLogBuffer3 = this.f$0;
                String str5 = this.f$1;
                String str6 = this.f$2;
                Ref$BooleanRef ref$BooleanRef3 = this.f$3;
                tableLogBuffer3.logChange(str5, str6, (Integer) obj2, ref$BooleanRef3.element);
                ref$BooleanRef3.element = false;
                break;
            default:
                TableLogBuffer tableLogBuffer4 = this.f$0;
                String str7 = this.f$1;
                String str8 = this.f$2;
                Ref$BooleanRef ref$BooleanRef4 = this.f$3;
                tableLogBuffer4.logChange(str7, str8, ((Boolean) obj2).booleanValue(), ref$BooleanRef4.element);
                ref$BooleanRef4.element = false;
                break;
        }
        return Unit.INSTANCE;
    }
}
