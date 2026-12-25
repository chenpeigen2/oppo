package com.android.systemui.util.kotlin;

import android.content.SharedPreferences;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SharedPreferencesExt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        String str2 = this.f$1;
        String string = ((SharedPreferences) obj).getString(str, str2);
        return string == null ? str2 : string;
    }
}
