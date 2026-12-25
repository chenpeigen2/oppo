package com.oplus.systemui.notification.aod.notification;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.R;
import com.oplus.systemui.media.PageIndicator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PageIndicatorAodWrapper implements AodViewWrapper {
    public static final Companion Companion = new Companion();
    private final Context context;
    private final Context nightContext;
    public PageIndicator view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final Pair access$getCurrentColor(Companion companion, PageIndicator pageIndicator) {
            companion.getClass();
            return TuplesKt.to(Integer.valueOf(pageIndicator.getActiveColor()), Integer.valueOf(pageIndicator.getInActiveColor()));
        }
    }

    public PageIndicatorAodWrapper(Context context) {
        this.context = context;
        Configuration configuration = new Configuration();
        configuration.uiMode = 32;
        this.nightContext = context.createConfigurationContext(configuration);
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public PairAodColor createAodColor(int i) {
        Companion companion = Companion;
        return new PairAodColor(2, Companion.access$getCurrentColor(companion, getView()), Companion.access$getCurrentColor(companion, getView()), TuplesKt.to(Integer.valueOf(this.nightContext.getColor(R.color.media_indicator_active_color)), Integer.valueOf(this.nightContext.getColor(R.color.media_indicator_color))));
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public /* bridge */ /* synthetic */ AodColor getAodColor() {
        return super.getAodColor();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public PageIndicator getView() {
        PageIndicator pageIndicator = this.view;
        if (pageIndicator != null) {
            return pageIndicator;
        }
        return null;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public boolean isSame(PairAodColor pairAodColor) {
        return Intrinsics.areEqual(Companion.access$getCurrentColor(Companion, getView()), pairAodColor.getCurr());
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void restoreColor(PairAodColor pairAodColor) {
        Companion companion = Companion;
        PageIndicator view = getView();
        Pair<Integer, Integer> start = pairAodColor.getStart();
        companion.getClass();
        view.setActiveColor(start.getFirst().intValue());
        view.setInActiveColor(start.getSecond().intValue());
        getView().invalidate();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public /* bridge */ /* synthetic */ void setAodColor(AodColor aodColor) {
        super.setAodColor(aodColor);
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void updateColor(PairAodColor pairAodColor, float f) {
        pairAodColor.setCurr(pairAodColor.getColor(f));
        Companion companion = Companion;
        PageIndicator view = getView();
        Pair<Integer, Integer> curr = pairAodColor.getCurr();
        companion.getClass();
        view.setActiveColor(curr.getFirst().intValue());
        view.setInActiveColor(curr.getSecond().intValue());
        getView().invalidate();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void setView(PageIndicator pageIndicator) {
        this.view = pageIndicator;
    }
}
