package com.android.systemui.screenrecord.data.repository;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ScreenRecordingPreferenceRepository.m6627$r8$lambda$BOkVA1AHrGf9CneyK4CG1OYLXs((ScreenRecordingPreferenceRepository) obj);
            default:
                return ((Context) obj).getSharedPreferences(ScreenRecordingPreferenceRepository.SHARED_PREFERENCES_NAME, 0);
        }
    }
}
