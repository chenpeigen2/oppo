package com.android.systemui.screenrecord.data.repository;

import android.content.Context;
import android.provider.Settings;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    public /* synthetic */ ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Context context = this.f$0;
        String str = (String) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                Settings.Secure.putInt(context.getContentResolver(), str, iIntValue);
                break;
            default:
                Settings.System.putInt(context.getContentResolver(), str, iIntValue);
                break;
        }
        return Unit.INSTANCE;
    }
}
