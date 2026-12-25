package com.oplus.systemui.qs.base.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface QsViewInfoProvider {
    default Drawable getBackgroundDrawable() {
        return getBackgroundView().getBackground();
    }

    View getBackgroundView();

    QsViewOutlineProvider getBgOutlineProvider();

    Context getContext();

    default String getLogTag() {
        return "";
    }

    default void updateBackground(Drawable drawable) {
        getBackgroundView().setBackground(drawable);
        if (drawable instanceof LightStyleStrokeDrawable) {
            ViewOutlineProvider outlineProvider = getBackgroundView().getOutlineProvider();
            QsViewOutlineProvider qsViewOutlineProvider = outlineProvider instanceof QsViewOutlineProvider ? (QsViewOutlineProvider) outlineProvider : null;
            if (qsViewOutlineProvider != null) {
                qsViewOutlineProvider.refreshSmoothRound();
            }
        }
    }

    default void updateBgOutlineProvider(QsViewOutlineProvider qsViewOutlineProvider) {
        getBackgroundView().setOutlineProvider(qsViewOutlineProvider);
        getBackgroundView().setClipToOutline(qsViewOutlineProvider != null);
        if (qsViewOutlineProvider != null) {
            qsViewOutlineProvider.invalidateOutline();
        }
    }
}
