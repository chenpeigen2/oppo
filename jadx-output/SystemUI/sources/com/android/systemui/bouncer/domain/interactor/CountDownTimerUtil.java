package com.android.systemui.bouncer.domain.interactor;

import android.os.CountDownTimer;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class CountDownTimerUtil {
    private CountDownTimer instance;

    public final void cancelTimer() {
        synchronized (this) {
            try {
                CountDownTimer countDownTimer = this.instance;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                this.instance = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final CountDownTimer startTimer(final long j, final long j2, final CountDownTimerCallback countDownTimerCallback) throws Throwable {
        final CountDownTimerUtil countDownTimerUtil;
        synchronized (this) {
            try {
                if (this.instance == null) {
                    countDownTimerUtil = this;
                    try {
                        countDownTimerUtil.instance = new CountDownTimer(j, j2) { // from class: com.android.systemui.bouncer.domain.interactor.CountDownTimerUtil$startTimer$1$1
                            @Override // android.os.CountDownTimer
                            public final void onFinish() {
                                countDownTimerUtil.instance = null;
                                BouncerMessageInteractor bouncerMessageInteractor = ((BouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1) countDownTimerCallback).this$0;
                                bouncerMessageInteractor.setMessage(bouncerMessageInteractor.getDefaultMessage(), null);
                            }

                            @Override // android.os.CountDownTimer
                            public final void onTick(long j3) {
                                BouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1 bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1 = (BouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1) countDownTimerCallback;
                                bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1.getClass();
                                long jRoundToLong = MathKt.roundToLong(j3 / 1000.0d);
                                BouncerMessageInteractor bouncerMessageInteractor = bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1.this$0;
                                bouncerMessageInteractor.setMessage(BouncerMessageInteractor.access$toMessage(bouncerMessageInteractor, BouncerMessageStrings.INSTANCE.primaryAuthLockedOut(BouncerMessageInteractorKt.toAuthModel(bouncerMessageInteractor.getCurrentSecurityMode()), jRoundToLong)), null);
                            }
                        }.start();
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        throw th2;
                    }
                } else {
                    countDownTimerUtil = this;
                }
                CountDownTimer countDownTimer = countDownTimerUtil.instance;
                countDownTimer.getClass();
                return countDownTimer;
            } catch (Throwable th3) {
                th = th3;
                countDownTimerUtil = this;
            }
        }
    }
}
