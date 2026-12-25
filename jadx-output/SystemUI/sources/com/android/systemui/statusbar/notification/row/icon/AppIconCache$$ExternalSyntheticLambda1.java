package com.android.systemui.statusbar.notification.row.icon;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AppIconCache$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Collection f$0;
    public /* synthetic */ AppIconCache f$1;

    public /* synthetic */ AppIconCache$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zContains;
        int i = this.$r8$classId;
        Collection collection = this.f$0;
        String str = (String) obj;
        switch (i) {
            case 0:
                zContains = collection.contains(StringsKt__StringsKt.substringBefore(str, '|', str));
                break;
            default:
                zContains = collection.contains(StringsKt__StringsKt.substringBefore(str, '|', str));
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
