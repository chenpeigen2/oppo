package com.oplus.systemui.notification.aod.notification;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import com.android.systemui.R;
import com.coui.appcompat.seekbar.COUISeekBar;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeekbarAodWrapper implements AodViewWrapper {
    public static final Companion Companion = new Companion();
    private final Context context;
    private final Context nightContext;
    public COUISeekBar view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final void access$setCurrentColor(Companion companion, COUISeekBar cOUISeekBar, Pair pair) {
            companion.getClass();
            cOUISeekBar.setProgressColor(ColorStateList.valueOf(((Number) pair.getFirst()).intValue()));
            cOUISeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(((Number) pair.getSecond()).intValue()));
        }
    }

    public SeekbarAodWrapper(Context context) {
        this.context = context;
        Configuration configuration = new Configuration();
        configuration.uiMode = 32;
        this.nightContext = context.createConfigurationContext(configuration);
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public PairAodColor createAodColor(int i) {
        Companion companion = Companion;
        COUISeekBar view = getView();
        companion.getClass();
        Pair pair = TuplesKt.to(Integer.valueOf(view.getContext().getColor(R.color.coui_color_label_secondary)), Integer.valueOf(view.getContext().getColor(R.color.coui_color_container8)));
        COUISeekBar view2 = getView();
        return new PairAodColor(2, pair, TuplesKt.to(Integer.valueOf(view2.getContext().getColor(R.color.coui_color_label_secondary)), Integer.valueOf(view2.getContext().getColor(R.color.coui_color_container8))), TuplesKt.to(Integer.valueOf(this.nightContext.getColor(R.color.coui_color_label_secondary)), Integer.valueOf(this.nightContext.getColor(R.color.coui_color_container8))));
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public /* bridge */ /* synthetic */ AodColor getAodColor() {
        return super.getAodColor();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public COUISeekBar getView() {
        COUISeekBar cOUISeekBar = this.view;
        if (cOUISeekBar != null) {
            return cOUISeekBar;
        }
        return null;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void restoreColor(PairAodColor pairAodColor) {
        Companion.access$setCurrentColor(Companion, getView(), pairAodColor.getStart());
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public /* bridge */ /* synthetic */ void setAodColor(AodColor aodColor) {
        super.setAodColor(aodColor);
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void updateColor(PairAodColor pairAodColor, float f) {
        pairAodColor.setCurr(pairAodColor.getColor(f));
        Companion.access$setCurrentColor(Companion, getView(), pairAodColor.getCurr());
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void setView(COUISeekBar cOUISeekBar) {
        this.view = cOUISeekBar;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public boolean isSame(PairAodColor pairAodColor) {
        return true;
    }
}
