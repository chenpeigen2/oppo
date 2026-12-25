package com.oplus.systemui.plugins.qs.util;

import android.content.Context;
import android.os.Vibrator;
import android.os.VibratorManager;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VibratorHelper {
    public static final Companion Companion = new Companion();
    private static volatile VibratorHelper instance;
    private final Lazy vibrator$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final VibratorHelper getInstance(Context context) {
            VibratorHelper vibratorHelper;
            VibratorHelper vibratorHelper2 = VibratorHelper.instance;
            if (vibratorHelper2 != null) {
                return vibratorHelper2;
            }
            synchronized (this) {
                vibratorHelper = VibratorHelper.instance;
                if (vibratorHelper == null) {
                    vibratorHelper = new VibratorHelper(context.getApplicationContext());
                    VibratorHelper.instance = vibratorHelper;
                }
            }
            return vibratorHelper;
        }
    }

    public VibratorHelper(Context context) {
        VibratorHelper$$ExternalSyntheticLambda0 vibratorHelper$$ExternalSyntheticLambda0 = new VibratorHelper$$ExternalSyntheticLambda0();
        vibratorHelper$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.vibrator$delegate = LazyKt__LazyJVMKt.lazy(vibratorHelper$$ExternalSyntheticLambda0);
    }

    private final Object getVibrator() {
        return this.vibrator$delegate.getValue();
    }

    public final boolean hasVibrator() {
        Object vibrator = getVibrator();
        if (vibrator == null) {
            return false;
        }
        if (vibrator instanceof VibratorManager) {
            return ((VibratorManager) vibrator).getDefaultVibrator().hasVibrator();
        }
        if (vibrator instanceof Vibrator) {
            return ((Vibrator) vibrator).hasVibrator();
        }
        return false;
    }
}
