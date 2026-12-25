package com.oplus.systemui.statusbar.notification.power.supersave;

import android.os.CountDownTimer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSuperSaveCountDownTimer {
    private CountDownTimer countDownTimer;
    private Listener listener;
    public final long millisInFuture = 10000;
    public int currentTime = 10;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
        void onTimerCancel();

        void onTimerChange(int i);

        void onTimerStart();

        void onTimerStop();
    }

    public final void addTimerListener(Listener listener) {
        this.listener = listener;
    }

    public final void cancelTimer() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.currentTime = 10;
        Listener listener = this.listener;
        if (listener != null) {
            listener.onTimerCancel();
        }
    }

    public final int getCurrentTimeValue() {
        return this.currentTime;
    }

    public final void startTimer() {
        this.countDownTimer = new CountDownTimer(this.millisInFuture) { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveCountDownTimer.startTimer.1
            @Override // android.os.CountDownTimer
            public final void onFinish() {
                Listener listener = OplusSuperSaveCountDownTimer.this.listener;
                if (listener != null) {
                    listener.onTimerStop();
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer = OplusSuperSaveCountDownTimer.this;
                oplusSuperSaveCountDownTimer.currentTime = ((int) (j / 1000)) + 1;
                Listener listener = oplusSuperSaveCountDownTimer.listener;
                if (listener != null) {
                    listener.onTimerChange(OplusSuperSaveCountDownTimer.this.currentTime);
                }
            }
        }.start();
        Listener listener = this.listener;
        if (listener != null) {
            listener.onTimerStart();
        }
    }
}
