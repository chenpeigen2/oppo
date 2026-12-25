package com.oplus.systemui.notification.aod.notification;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.widget.TextView;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TimeDrawableAodWrapper implements AodViewWrapper {
    private final Lazy colorTime$delegate;
    private final Context context;
    private final dagger.Lazy materialColorEx;
    public TextView view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TimeAodColor extends AodColor {
        private Pair<Integer, Integer> curr;
        private final Pair<Integer, Integer> end;
        private final ColorStateList original;
        private final Pair<Integer, Integer> start;
        public int state;

        public TimeAodColor(int i, Pair<Integer, Integer> pair, ColorStateList colorStateList, Pair<Integer, Integer> pair2, Pair<Integer, Integer> pair3) {
            super(i);
            this.state = i;
            this.curr = pair;
            this.original = colorStateList;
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

        public final ColorStateList getOriginal() {
            return this.original;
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

    public TimeDrawableAodWrapper(Context context, dagger.Lazy lazy) {
        this.context = context;
        this.materialColorEx = lazy;
        TimeDrawableAodWrapper$$ExternalSyntheticLambda0 timeDrawableAodWrapper$$ExternalSyntheticLambda0 = new TimeDrawableAodWrapper$$ExternalSyntheticLambda0();
        timeDrawableAodWrapper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.colorTime$delegate = LazyKt__LazyJVMKt.lazy(timeDrawableAodWrapper$$ExternalSyntheticLambda0);
    }

    private final int getColorTime() {
        return ((Number) this.colorTime$delegate.getValue()).intValue();
    }

    private final VectorDrawable getDrawable() {
        Drawable drawable;
        Drawable[] compoundDrawables = getView().getCompoundDrawables();
        int length = compoundDrawables.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                drawable = null;
                break;
            }
            drawable = compoundDrawables[i];
            if (drawable != null) {
                break;
            }
            i++;
        }
        if (drawable instanceof VectorDrawable) {
            return (VectorDrawable) drawable;
        }
        return null;
    }

    private final int getDrawableOriginalColor() {
        return ((Boolean) ((NotificationMaterialColorEx) this.materialColorEx.get()).isMaterialColor().getValue()).booleanValue() ? NotificationColorPalette.Companion.material().getSecondaryColor() : NotificationColorPalette.Companion.from((MaterialColorMode) ((NotificationMaterialColorEx) this.materialColorEx.get()).getCurrentMaterialColor().getValue()).getSecondaryColor();
    }

    private final int getStartColor() {
        return getDrawableOriginalColor();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public TimeAodColor createAodColor(int i) {
        return new TimeAodColor(2, TuplesKt.to(Integer.valueOf(getView().getCurrentTextColor()), Integer.valueOf(getStartColor())), getView().getTextColors(), TuplesKt.to(Integer.valueOf(getView().getCurrentTextColor()), Integer.valueOf(getStartColor())), TuplesKt.to(Integer.valueOf(getColorTime()), Integer.valueOf(getColorTime())));
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public TimeAodColor getAodColor() {
        return (TimeAodColor) super.getAodColor();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public TextView getView() {
        TextView textView = this.view;
        if (textView != null) {
            return textView;
        }
        return null;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public boolean isSame(TimeAodColor timeAodColor) {
        return getView().getCurrentTextColor() == timeAodColor.getCurr().getFirst().intValue();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void restoreColor(TimeAodColor timeAodColor) {
        getView().setTextColor(timeAodColor.getOriginal());
        VectorDrawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(timeAodColor.getStart().getSecond().intValue(), PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void setAodColor(TimeAodColor timeAodColor) {
        VectorDrawable drawable;
        AodViewWrapper.Companion.setAodColor(getView(), timeAodColor);
        if (timeAodColor != null || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(getStartColor(), PorterDuff.Mode.SRC_IN));
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void updateColor(TimeAodColor timeAodColor, float f) {
        timeAodColor.setCurr(timeAodColor.getColor(f));
        getView().setTextColor(timeAodColor.getCurr().getFirst().intValue());
        VectorDrawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(timeAodColor.getCurr().getSecond().intValue(), PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void setView(TextView textView) {
        this.view = textView;
    }
}
