package com.coui.appcompat.seekbar.feedback;

import android.content.Context;
import android.view.View;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.os.LinearmotorVibrator;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VibrationFeedbackHandler {
    public static final Companion Companion = new Companion();
    private static final String TAG = "VibrationFeedbackHandler";
    private Context mContext;
    public boolean mHasMotorVibrator;
    public boolean mIsDragging;
    private Object mLinearMotorVibrator;
    public int mMin;
    private ExecutorService mVibratorExecutor;
    private View mView;
    public boolean useSectionStyleFeedback;
    public boolean isEnableVibrator = true;
    public boolean isEnableAdaptiveVibrator = true;
    public int mLastRealProgress = -1;
    public int mMax = 100;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$-3TYwCGKEK0ZPDe09aWC8F466MU, reason: not valid java name */
    public static void m8928$r8$lambda$3TYwCGKEK0ZPDe09aWC8F466MU(VibrationFeedbackHandler vibrationFeedbackHandler, View view) {
        if (!vibrationFeedbackHandler.mIsDragging || vibrationFeedbackHandler.mView == null) {
            return;
        }
        view.performHapticFeedback(305, 0);
    }

    public VibrationFeedbackHandler(Context context) {
        this.mHasMotorVibrator = true;
        this.mContext = context;
        this.mHasMotorVibrator = VibrateUtils.isLinearMotorVersion();
    }

    public final void clearPendingTasks() {
        ExecutorService executorService = this.mVibratorExecutor;
        if (executorService instanceof ThreadPoolExecutor) {
            ((ThreadPoolExecutor) executorService).getQueue().clear();
        }
    }

    public final boolean getUseSectionStyleFeedback() {
        return this.useSectionStyleFeedback;
    }

    public final void performFeedback(int i) {
        Context context;
        int i2;
        int i3;
        int i4;
        if (this.isEnableVibrator && this.mLastRealProgress != i) {
            this.mLastRealProgress = i;
            if (this.mHasMotorVibrator && this.isEnableAdaptiveVibrator && (context = this.mContext) != null) {
                if (this.mLinearMotorVibrator == null) {
                    LinearmotorVibrator linearMotorVibrator = VibrateUtils.getLinearMotorVibrator(context);
                    this.mLinearMotorVibrator = linearMotorVibrator;
                    this.mHasMotorVibrator = linearMotorVibrator != null;
                }
                Object obj = this.mLinearMotorVibrator;
                LinearmotorVibrator linearmotorVibrator = obj instanceof LinearmotorVibrator ? (LinearmotorVibrator) obj : null;
                if (linearmotorVibrator != null && (i4 = (i2 = this.mMax) - (i3 = this.mMin)) > 0) {
                    int i5 = i - i3;
                    try {
                        if (i == i2 || i == i3) {
                            VibrateUtils.setLinearMotorVibratorStrength(linearmotorVibrator, 154, i5, i4, 800, 1200);
                            return;
                        }
                        boolean z = this.useSectionStyleFeedback;
                        if (z || this.mIsDragging) {
                            if (z) {
                                VibrateUtils.setLinearMotorVibratorStrength(linearmotorVibrator, 0, i5, i4, 200, 2000);
                                return;
                            }
                            if (this.mVibratorExecutor == null) {
                                this.mVibratorExecutor = Executors.newSingleThreadExecutor();
                            }
                            ExecutorService executorService = this.mVibratorExecutor;
                            if (executorService != null) {
                                VibrationFeedbackHandler$$ExternalSyntheticLambda1 vibrationFeedbackHandler$$ExternalSyntheticLambda1 = new VibrationFeedbackHandler$$ExternalSyntheticLambda1();
                                vibrationFeedbackHandler$$ExternalSyntheticLambda1.f$0 = this;
                                vibrationFeedbackHandler$$ExternalSyntheticLambda1.f$1 = linearmotorVibrator;
                                vibrationFeedbackHandler$$ExternalSyntheticLambda1.f$2 = i5;
                                vibrationFeedbackHandler$$ExternalSyntheticLambda1.f$3 = i4;
                                VarHandle.storeStoreFence();
                                executorService.execute(vibrationFeedbackHandler$$ExternalSyntheticLambda1);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                    }
                }
            }
            View view = this.mView;
            if (view == null) {
                return;
            }
            try {
                if (i != this.mMax && i != this.mMin) {
                    if (this.mIsDragging || this.useSectionStyleFeedback) {
                        if (this.useSectionStyleFeedback) {
                            if (view.performHapticFeedback(308, 0)) {
                                return;
                            }
                            view.performHapticFeedback(302, 0);
                            return;
                        }
                        if (this.mVibratorExecutor == null) {
                            this.mVibratorExecutor = Executors.newSingleThreadExecutor();
                        }
                        ExecutorService executorService2 = this.mVibratorExecutor;
                        if (executorService2 != null) {
                            VibrationFeedbackHandler$$ExternalSyntheticLambda0 vibrationFeedbackHandler$$ExternalSyntheticLambda0 = new VibrationFeedbackHandler$$ExternalSyntheticLambda0();
                            vibrationFeedbackHandler$$ExternalSyntheticLambda0.f$0 = this;
                            vibrationFeedbackHandler$$ExternalSyntheticLambda0.f$1 = view;
                            VarHandle.storeStoreFence();
                            executorService2.execute(vibrationFeedbackHandler$$ExternalSyntheticLambda0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                view.performHapticFeedback(306, 0);
            } catch (Exception unused2) {
            }
        }
    }

    public final void release() {
        ExecutorService executorService = this.mVibratorExecutor;
        if (executorService != null) {
            executorService.shutdown();
            this.mVibratorExecutor = null;
        }
    }

    public final void setDragging(boolean z) {
        this.mIsDragging = z;
    }

    public final void setEnableAdaptiveVibrator(boolean z) {
        this.isEnableAdaptiveVibrator = z;
    }

    public final void setEnableVibrator(boolean z) {
        this.isEnableVibrator = z;
    }

    public final void setUseSectionStyleFeedback(boolean z) {
        this.useSectionStyleFeedback = z;
    }

    public final void setView(View view) {
        this.mView = view;
    }
}
