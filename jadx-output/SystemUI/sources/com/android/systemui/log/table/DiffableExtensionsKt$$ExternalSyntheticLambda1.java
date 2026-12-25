package com.android.systemui.log.table;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DiffableExtensionsKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Object f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                TableLogBuffer tableLogBuffer = this.f$0;
                String str = this.f$1;
                String str2 = this.f$2;
                String str3 = (String) this.f$3;
                tableLogBuffer.logChange(str, str2, str3, true);
                return str3;
            case 1:
                TableLogBuffer tableLogBuffer2 = this.f$0;
                String str4 = this.f$1;
                String str5 = this.f$2;
                Integer num = (Integer) this.f$3;
                tableLogBuffer2.logChange(str4, str5, num, true);
                return num;
            default:
                TableLogBuffer tableLogBuffer3 = this.f$0;
                String str6 = this.f$1;
                String str7 = this.f$2;
                List list = (List) this.f$3;
                tableLogBuffer3.logChange(str6, str7, list.toString(), true);
                return list;
        }
    }
}
