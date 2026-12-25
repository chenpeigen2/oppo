package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import android.hardware.fingerprint.FingerprintManager;
import com.android.internal.widget.LockPatternUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FpQLSettingsActivity$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FpQLSettingsActivity f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        FpQLSettingsActivity fpQLSettingsActivity = this.f$0;
        switch (i) {
            case 0:
                FpQLSettingsActivity.Companion companion = FpQLSettingsActivity.Companion;
                return FpQLSetting.getInstance(fpQLSettingsActivity);
            case 1:
                FpQLSettingsActivity.Companion companion2 = FpQLSettingsActivity.Companion;
                return new LockPatternUtils(fpQLSettingsActivity);
            case 2:
                FpQLSettingsActivity.Companion companion3 = FpQLSettingsActivity.Companion;
                return new FpQLMoldelWriter(fpQLSettingsActivity);
            default:
                FpQLSettingsActivity.Companion companion4 = FpQLSettingsActivity.Companion;
                return (FingerprintManager) fpQLSettingsActivity.getSystemService("fingerprint");
        }
    }
}
