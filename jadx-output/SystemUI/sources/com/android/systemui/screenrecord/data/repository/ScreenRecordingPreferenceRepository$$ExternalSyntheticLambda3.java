package com.android.systemui.screenrecord.data.repository;

import android.content.Context;
import android.provider.Settings;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2 = this.$r8$classId;
        Context context = this.f$0;
        String str = (String) obj;
        switch (i2) {
            case 0:
                i = Settings.Secure.getInt(context.getContentResolver(), str, 0);
                break;
            default:
                i = Settings.System.getInt(context.getContentResolver(), str, 0);
                break;
        }
        return Integer.valueOf(i);
    }
}
