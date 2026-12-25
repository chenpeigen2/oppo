package com.android.systemui.plugins.qs;

import android.content.Context;
import android.graphics.Paint;
import android.util.Pair;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import com.android.systemui.plugins.annotations.Dependencies;
import com.android.systemui.plugins.annotations.DependsOn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.android.systemui.plugins.qs.QSTile;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.LinkedList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Dependencies({@DependsOn(target = QSIconView.class), @DependsOn(target = QSTile.class)})
@ProvidesInterface(version = 3)
/* loaded from: classes2.dex */
public abstract class QSTileView extends LinearLayout {
    public static final int VERSION = 3;
    private int mFakeLayerType;
    protected Pair<List<View>, List<View>> mSplitViews;

    public QSTileView(Context context) {
        super(context);
        this.mFakeLayerType = 0;
        this.mSplitViews = new Pair<>(new LinkedList(), new LinkedList());
    }

    public abstract int getDetailY();

    public abstract QSIconView getIcon();

    public abstract View getIconWithBackground();

    public View getLabel() {
        return null;
    }

    public View getLabelContainer() {
        return null;
    }

    @Override // android.view.View
    public int getLayerType() {
        return this.mFakeLayerType;
    }

    public int getLongPressEffectDuration() {
        return ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout();
    }

    public View getSecondaryIcon() {
        return null;
    }

    public View getSecondaryLabel() {
        return null;
    }

    public abstract void init(QSTile qSTile);

    public void onDrawableUpdate(List<SpanSize> list, boolean z) {
    }

    public void onOutlineUpdate(List<SpanSize> list) {
    }

    public void onQsColorStateChanged(QSTile.State state) {
    }

    public abstract void onStateChanged(QSTile.State state);

    public void onThemeApplied(boolean z) {
    }

    @Override // android.view.View
    public void setLayerType(int i, Paint paint) {
        this.mFakeLayerType = i;
        if (((List) this.mSplitViews.first).isEmpty() && ((List) this.mSplitViews.second).isEmpty()) {
            spiltActionForLayerOrNot();
        }
        if (((List) this.mSplitViews.second).isEmpty()) {
            super.setLayerType(i, paint);
            return;
        }
        for (int i2 = 0; i2 < ((List) this.mSplitViews.second).size(); i2++) {
            View view = (View) ((List) this.mSplitViews.second).get(i2);
            if (view == this) {
                super.setLayerType(i, paint);
            } else if (view != null) {
                view.setLayerType(i, paint);
            }
        }
    }

    public void setListening(boolean z) {
    }

    public abstract void setPosition(int i);

    public void spiltActionForLayerOrNot() {
    }

    public abstract View updateAccessibilityOrder(View view);
}
