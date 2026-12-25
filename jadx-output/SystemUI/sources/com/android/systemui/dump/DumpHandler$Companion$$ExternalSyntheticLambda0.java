package com.android.systemui.dump;

import com.android.systemui.dump.DumpsysEntry;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DumpHandler$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    public /* synthetic */ DumpHandler$Companion$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zEndsWith;
        int i = this.$r8$classId;
        String str = this.f$0;
        switch (i) {
            case 0:
                DumpHandler.Companion.getClass();
                zEndsWith = StringsKt__StringsJVMKt.endsWith(((DumpsysEntry.DumpableEntry) obj).getName(), str, false);
                break;
            default:
                DumpHandler.Companion.getClass();
                zEndsWith = StringsKt__StringsJVMKt.endsWith(((DumpsysEntry) obj).getName(), str, false);
                break;
        }
        return Boolean.valueOf(zEndsWith);
    }
}
