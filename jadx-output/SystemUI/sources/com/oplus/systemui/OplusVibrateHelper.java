package com.oplus.systemui;

import android.content.Context;
import android.media.AudioAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.os.LinearmotorVibrator;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusVibrateHelper {
    private final Lazy linearMotorVibrator$delegate;
    private final Lazy nomalVibrator$delegate;
    private final Lazy sonificiationVibrationAttributes$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.OplusVibrateHelper$vibrate$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $fromTag;
        public /* synthetic */ int $linearMotorEffectId;
        public /* synthetic */ int $nomalEffectId;
        public /* synthetic */ int $strength;
        public /* synthetic */ OplusVibrateHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            String str = this.$fromTag;
            int i = this.$linearMotorEffectId;
            int i2 = this.$strength;
            int i3 = this.$nomalEffectId;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                FeatureOption.INSTANCE.getClass();
                boolean zIsLinearVibratorSupport = FeatureOption.isLinearVibratorSupport();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "fromTag = ", str, ", linearMotorEffectId = ", ", strength = ");
                RectList$$ExternalSyntheticOutline0.m(i2, i3, ", nomalEffectId = ", ", isLinearVibratorSupport = ", sbM4621m);
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusVibrateHelper-->", "SystemUi--Common", sbM4621m, zIsLinearVibratorSupport);
            }
            FeatureOption.INSTANCE.getClass();
            boolean zIsLinearVibratorSupport2 = FeatureOption.isLinearVibratorSupport();
            OplusVibrateHelper oplusVibrateHelper = this.this$0;
            if (zIsLinearVibratorSupport2) {
                OplusVibrateHelper.access$vibrateByLMVibrator(oplusVibrateHelper, this.$linearMotorEffectId, this.$strength);
            } else {
                OplusVibrateHelper.access$vibrateByNormalVibrator(oplusVibrateHelper, this.$nomalEffectId);
            }
        }
    }

    public OplusVibrateHelper(Context context) {
        OplusVibrateHelper$$ExternalSyntheticLambda0 oplusVibrateHelper$$ExternalSyntheticLambda0 = new OplusVibrateHelper$$ExternalSyntheticLambda0(0);
        oplusVibrateHelper$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.linearMotorVibrator$delegate = LazyKt__LazyJVMKt.lazy(oplusVibrateHelper$$ExternalSyntheticLambda0);
        OplusVibrateHelper$$ExternalSyntheticLambda0 oplusVibrateHelper$$ExternalSyntheticLambda02 = new OplusVibrateHelper$$ExternalSyntheticLambda0(1);
        oplusVibrateHelper$$ExternalSyntheticLambda02.f$0 = context;
        VarHandle.storeStoreFence();
        this.nomalVibrator$delegate = LazyKt__LazyJVMKt.lazy(oplusVibrateHelper$$ExternalSyntheticLambda02);
        this.sonificiationVibrationAttributes$delegate = LazyKt__LazyJVMKt.lazy(new OplusVibrateHelper$$ExternalSyntheticLambda2());
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$vibrateByLMVibrator(com.oplus.systemui.OplusVibrateHelper r7, int r8, int r9) {
        /*
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            java.lang.String r1 = "SystemUi--Common"
            java.lang.String r2 = "Common"
            if (r0 == 0) goto L33
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r0 == 0) goto L33
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isXLinearVibratorSupport()
            boolean r3 = com.oplusos.systemui.common.feature.FeatureOption.isLuxunVibratorSupport()
            java.lang.String r4 = ", strength = "
            java.lang.String r5 = ", isXLinearVibratorSupport = "
            java.lang.String r6 = "vibrateByLMVibrator: linearMotorEffectId = "
            java.lang.StringBuilder r4 = androidx.collection.FloatList$$ExternalSyntheticOutline0.m(r6, r8, r9, r4, r5)
            java.lang.String r5 = ", isLuxunVibratorSupport = "
            java.lang.String r6 = "OplusVibrateHelper-->"
            java.lang.String r0 = com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r5, r6, r4, r0, r3)
            android.util.Log.d(r1, r0)
        L33:
            com.oplus.os.LinearmotorVibrator r7 = r7.getLinearMotorVibrator()
            if (r7 == 0) goto La3
            com.oplusos.systemui.common.observer.HapticSettingObserver r0 = com.oplusos.systemui.common.observer.HapticSettingObserver.getInstance()
            boolean r0 = r0.mSystemHapticEnabled
            if (r0 == 0) goto La3
            r0 = 152(0x98, float:2.13E-43)
            if (r0 > r8) goto L66
            r0 = 155(0x9b, float:2.17E-43)
            if (r8 >= r0) goto L66
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isXLinearVibratorSupport()
            if (r0 != 0) goto L66
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r7 == 0) goto La3
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r7 == 0) goto La3
            java.lang.String r7 = "OplusVibrateHelper-->This project doesn't have a x_linear vibrator."
            android.util.Log.d(r1, r7)
            return
        L66:
            r0 = 1
            if (r9 < 0) goto L8f
            com.oplusos.systemui.common.feature.FeatureOption r1 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isLuxunVibratorSupport()
            if (r1 == 0) goto L8f
            com.oplus.os.WaveformEffect$Builder r1 = new com.oplus.os.WaveformEffect$Builder
            r1.<init>()
            r2 = 0
            com.oplus.os.WaveformEffect$Builder r1 = r1.setStrengthSettingEnabled(r2)
            com.oplus.os.WaveformEffect$Builder r9 = r1.setEffectStrength(r9)
            com.oplus.os.WaveformEffect$Builder r8 = r9.setEffectType(r8)
            com.oplus.os.WaveformEffect$Builder r8 = r8.setAsynchronous(r0)
            com.oplus.os.WaveformEffect r8 = r8.build()
            goto La0
        L8f:
            com.oplus.os.WaveformEffect$Builder r9 = new com.oplus.os.WaveformEffect$Builder
            r9.<init>()
            com.oplus.os.WaveformEffect$Builder r9 = r9.setAsynchronous(r0)
            com.oplus.os.WaveformEffect$Builder r8 = r9.setEffectType(r8)
            com.oplus.os.WaveformEffect r8 = r8.build()
        La0:
            r7.vibrate(r8)
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.OplusVibrateHelper.access$vibrateByLMVibrator(com.oplus.systemui.OplusVibrateHelper, int, int):void");
    }

    public static final void access$vibrateByNormalVibrator(OplusVibrateHelper oplusVibrateHelper, int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "vibrateByNormalVibrator: nomalEffectId = ", "OplusVibrateHelper-->", "SystemUi--Common");
        }
        Vibrator nomalVibrator = oplusVibrateHelper.getNomalVibrator();
        if (nomalVibrator != null) {
            if (!nomalVibrator.hasVibrator()) {
                nomalVibrator = null;
            }
            if (nomalVibrator != null) {
                nomalVibrator.vibrate(VibrationEffect.get(i), oplusVibrateHelper.getSonificiationVibrationAttributes());
            }
        }
    }

    private final LinearmotorVibrator getLinearMotorVibrator() {
        return (LinearmotorVibrator) this.linearMotorVibrator$delegate.getValue();
    }

    private final Vibrator getNomalVibrator() {
        return (Vibrator) this.nomalVibrator$delegate.getValue();
    }

    private final AudioAttributes getSonificiationVibrationAttributes() {
        return (AudioAttributes) this.sonificiationVibrationAttributes$delegate.getValue();
    }

    public final void vibrate(String str, int i, int i2, int i3) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$linearMotorEffectId = i;
        anonymousClass1.$strength = i2;
        anonymousClass1.$nomalEffectId = i3;
        anonymousClass1.$fromTag = str;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(anonymousClass1);
    }
}
