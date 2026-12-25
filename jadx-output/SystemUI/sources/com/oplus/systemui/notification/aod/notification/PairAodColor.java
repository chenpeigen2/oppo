package com.oplus.systemui.notification.aod.notification;

import com.google.android.material.animation.ArgbEvaluatorCompat;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PairAodColor extends AodColor {
    private Pair<Integer, Integer> curr;
    private final Pair<Integer, Integer> end;
    private final Pair<Integer, Integer> start;
    public int state;

    public PairAodColor(int i, Pair<Integer, Integer> pair, Pair<Integer, Integer> pair2, Pair<Integer, Integer> pair3) {
        super(i);
        this.state = i;
        this.curr = pair;
        this.start = pair2;
        this.end = pair3;
    }

    public final Pair<Integer, Integer> getColor(float f) {
        ArgbEvaluatorCompat argbEvaluatorCompat = ArgbEvaluatorCompat.getInstance();
        Integer first = this.start.getFirst();
        Integer first2 = this.end.getFirst();
        argbEvaluatorCompat.getClass();
        return TuplesKt.to(ArgbEvaluatorCompat.evaluate(f, first, first2), ArgbEvaluatorCompat.evaluate(f, this.start.getSecond(), this.end.getSecond()));
    }

    public final Pair<Integer, Integer> getCurr() {
        return this.curr;
    }

    public final Pair<Integer, Integer> getEnd() {
        return this.end;
    }

    public final Pair<Integer, Integer> getStart() {
        return this.start;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodColor
    public int getState() {
        return this.state;
    }

    public final void setCurr(Pair<Integer, Integer> pair) {
        this.curr = pair;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodColor
    public void setState(int i) {
        this.state = i;
    }
}
