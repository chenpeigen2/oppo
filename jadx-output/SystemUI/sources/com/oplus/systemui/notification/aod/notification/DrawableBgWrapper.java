package com.oplus.systemui.notification.aod.notification;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DrawableBgWrapper implements AodViewWrapper {
    private final Lazy colorCustom$delegate;
    private final Context context;
    public ViewGroup view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OneColorAodColor extends AodColor {
        public int curr;
        public int end;
        public int state;

        public final int getCurr() {
            return this.curr;
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getStart() {
            return 0;
        }

        @Override // com.oplus.systemui.notification.aod.notification.AodColor
        public int getState() {
            return this.state;
        }

        public final void setCurr(int i) {
            this.curr = i;
        }

        @Override // com.oplus.systemui.notification.aod.notification.AodColor
        public void setState(int i) {
            this.state = i;
        }
    }

    public DrawableBgWrapper(Context context) {
        this.context = context;
        DrawableBgWrapper$$ExternalSyntheticLambda0 drawableBgWrapper$$ExternalSyntheticLambda0 = new DrawableBgWrapper$$ExternalSyntheticLambda0();
        drawableBgWrapper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.colorCustom$delegate = LazyKt__LazyJVMKt.lazy(drawableBgWrapper$$ExternalSyntheticLambda0);
    }

    private final int getColorCustom() {
        return ((Number) this.colorCustom$delegate.getValue()).intValue();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public OneColorAodColor createAodColor(int i) {
        int colorCustom = getColorCustom();
        OneColorAodColor oneColorAodColor = new OneColorAodColor(2);
        oneColorAodColor.state = 2;
        oneColorAodColor.end = colorCustom;
        oneColorAodColor.curr = 0;
        VarHandle.storeStoreFence();
        return oneColorAodColor;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public /* bridge */ /* synthetic */ AodColor getAodColor() {
        return super.getAodColor();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public ViewGroup getView() {
        ViewGroup viewGroup = this.view;
        if (viewGroup != null) {
            return viewGroup;
        }
        return null;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void restoreColor(OneColorAodColor oneColorAodColor) {
        Drawable background = getView().getBackground();
        if (background != null) {
            background.setTintList(null);
        }
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public /* bridge */ /* synthetic */ void setAodColor(AodColor aodColor) {
        super.setAodColor(aodColor);
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void updateColor(OneColorAodColor oneColorAodColor, float f) {
        oneColorAodColor.getClass();
        ArgbEvaluatorCompat argbEvaluatorCompat = ArgbEvaluatorCompat.getInstance();
        Integer numValueOf = Integer.valueOf(oneColorAodColor.end);
        argbEvaluatorCompat.getClass();
        oneColorAodColor.setCurr(ArgbEvaluatorCompat.evaluate(f, (Integer) 0, numValueOf).intValue());
        Drawable background = getView().getBackground();
        if (background != null) {
            background.setTintMode(PorterDuff.Mode.SRC_OVER);
        }
        Drawable background2 = getView().getBackground();
        if (background2 != null) {
            background2.setTint(oneColorAodColor.getCurr());
        }
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void setView(ViewGroup viewGroup) {
        this.view = viewGroup;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public boolean isSame(OneColorAodColor oneColorAodColor) {
        return true;
    }
}
