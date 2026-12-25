package com.android.systemui.biometrics;

import android.media.AudioAttributes;
import android.os.VibrationEffect;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.oplus.channel.client.data.Action;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UdfpsHapticsSimulator implements Command {
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final AudioAttributes sonificationEffects = new AudioAttributes.Builder().setContentType(4).setUsage(13).build();
    private UdfpsController udfpsController;
    private final VibratorHelper vibrator;

    public UdfpsHapticsSimulator(CommandRegistry commandRegistry, VibratorHelper vibratorHelper, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.vibrator = vibratorHelper;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        UdfpsHapticsSimulator$$ExternalSyntheticLambda0 udfpsHapticsSimulator$$ExternalSyntheticLambda0 = new UdfpsHapticsSimulator$$ExternalSyntheticLambda0();
        udfpsHapticsSimulator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("udfps-haptic", udfpsHapticsSimulator$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void execute(PrintWriter printWriter, List<String> list) {
        if (list.isEmpty()) {
            invalidCommand(printWriter);
            return;
        }
        String str = list.get(0);
        int iHashCode = str.hashCode();
        if (iHashCode != -1867169789) {
            if (iHashCode != 96784904) {
                if (iHashCode == 109757538 && str.equals(Action.LIFE_CIRCLE_VALUE_START)) {
                    UdfpsController udfpsController = this.udfpsController;
                    if (udfpsController != null) {
                        udfpsController.playStartHaptic();
                        return;
                    }
                    return;
                }
            } else if (str.equals(LockScreenStatisticUtil.REPORT_ERROR)) {
                this.vibrator.vibrate(VibrationEffect.get(1), this.sonificationEffects);
                return;
            }
        } else if (str.equals("success")) {
            this.vibrator.vibrate(VibrationEffect.get(0), this.sonificationEffects);
            return;
        }
        invalidCommand(printWriter);
    }

    public final KeyguardUpdateMonitor getKeyguardUpdateMonitor() {
        return this.keyguardUpdateMonitor;
    }

    public final AudioAttributes getSonificationEffects() {
        return this.sonificationEffects;
    }

    public final UdfpsController getUdfpsController() {
        return this.udfpsController;
    }

    public final VibratorHelper getVibrator() {
        return this.vibrator;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void help(PrintWriter printWriter) {
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "Usage: adb shell cmd statusbar udfps-haptic <haptic>", "Available commands:", "  start", "  success, always plays CLICK haptic");
        printWriter.println("  error, always plays DOUBLE_CLICK haptic");
    }

    public final void invalidCommand(PrintWriter printWriter) {
        printWriter.println("invalid command");
        help(printWriter);
    }

    public final void setUdfpsController(UdfpsController udfpsController) {
        this.udfpsController = udfpsController;
    }
}
