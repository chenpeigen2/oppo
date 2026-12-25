package com.oplusos.systemui.aod.mediapanel.viewstate;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.oplus.systemui.notification.mediapanel.widget.AodMediaPanelView;
import com.oplusos.systemui.aod.mediapanel.AodMediaControlPanel;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ViewState {
    public static final Companion Companion = new Companion();
    public static final String PROP_ALPHA = "PROP_ALPHA";
    public static final String PROP_BRIGHT_NESS = "PROP_BRIGHT_NESS";
    public static final String PROP_HEIGHT = "PROP_HEIGHT";
    public static final String PROP_MARGIN_BOTTOM = "PROP_MARGIN_BOTTOM";
    public static final String PROP_MARGIN_TOP = "PROP_MARGIN_TOP";
    public static final String PROP_SCALE_X = "PROP_SCALE_X";
    public static final String PROP_SCALE_Y = "PROP_SCALE_Y";
    public static final String PROP_VISIBLE = "PROP_VISIBLE";
    public static final String PROP_WIDTH = "PROP_WIDTH";
    public static final String TAG = "ViewState";
    private View extraView;
    private final Map<String, Float> propMap = new LinkedHashMap();
    public final int resId;
    private View view;
    public boolean viewInit;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ViewState(int i) {
        this.resId = i;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void applyStateToView(AodMediaControlPanel aodMediaControlPanel) {
        View view;
        if (checkViewIsUnSafety(aodMediaControlPanel) || (view = this.view) == null) {
            return;
        }
        if (!view.isEnabled() && view.getTag(R.id.force_showing_tag) == null) {
            view.setVisibility(8);
            return;
        }
        Iterator<T> it = this.propMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            switch (str.hashCode()) {
                case -1543591050:
                    if (!str.equals(PROP_VISIBLE)) {
                        break;
                    } else {
                        view.setVisibility((int) ((Number) entry.getValue()).floatValue());
                        break;
                    }
                case -99440217:
                    if (!str.equals(PROP_SCALE_X)) {
                        break;
                    } else {
                        view.setScaleX(((Number) entry.getValue()).floatValue());
                        break;
                    }
                case -99440216:
                    if (!str.equals(PROP_SCALE_Y)) {
                        break;
                    } else {
                        view.setScaleY(((Number) entry.getValue()).floatValue());
                        break;
                    }
                case 287465826:
                    if (!str.equals(PROP_ALPHA)) {
                        break;
                    } else {
                        view.setAlpha(((Number) entry.getValue()).floatValue());
                        break;
                    }
                case 307682762:
                    if (!str.equals(PROP_WIDTH)) {
                        break;
                    } else {
                        view.getLayoutParams().width = (int) ((Number) entry.getValue()).floatValue();
                        break;
                    }
                case 515236227:
                    if (!str.equals(PROP_HEIGHT)) {
                        break;
                    } else {
                        view.getLayoutParams().height = (int) ((Number) entry.getValue()).floatValue();
                        break;
                    }
                case 1122514304:
                    if (!str.equals(PROP_MARGIN_TOP) || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                        break;
                    } else {
                        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = (int) ((Number) entry.getValue()).floatValue();
                        break;
                    }
                    break;
            }
        }
        view.invalidate();
    }

    public final boolean checkViewIsUnSafety(AodMediaControlPanel aodMediaControlPanel) {
        if ((aodMediaControlPanel != null ? aodMediaControlPanel.getPlayerView() : null) == null) {
            OplusNotificationLogger.logAodMediaPanel(TAG, "ERROR: applyStateToView: getPlayerView = null");
            return true;
        }
        AodMediaPanelView playerView = aodMediaControlPanel.getPlayerView();
        playerView.getClass();
        if (playerView.isAttachedToWindow()) {
            AodMediaPanelView playerView2 = aodMediaControlPanel.getPlayerView();
            playerView2.getClass();
            if (playerView2.getParent() != null) {
                View view = this.view;
                if (view != null && !view.isAttachedToWindow()) {
                    OplusNotificationLogger.logAodMediaPanel(TAG, "applyStateToView: " + this.view + " need reInit");
                    this.view = null;
                    this.viewInit = false;
                }
                boolean z = this.viewInit;
                int i = this.resId;
                if (z && this.view == null) {
                    OplusNotificationLogger.logAodMediaPanel(TAG, "ERROR:applyStateToView: view is null, id = " + i);
                    return true;
                }
                if (!z) {
                    AodMediaPanelView playerView3 = aodMediaControlPanel.getPlayerView();
                    playerView3.getClass();
                    this.view = playerView3.findViewById(i);
                    this.viewInit = true;
                }
                return false;
            }
        }
        OplusNotificationLogger.logAodMediaPanel(TAG, "ERROR: getPlayerView not attach to parent !!");
        return true;
    }

    public final View getExtraView() {
        return this.extraView;
    }

    public final Map<String, Float> getPropAll() {
        return this.propMap;
    }

    public final int getResId() {
        return this.resId;
    }

    public final boolean isSameElement(ViewState viewState) {
        return this.resId == viewState.resId;
    }

    public final void setExtraView(View view) {
        this.extraView = view;
    }

    public final ViewState setProp(String str, float f) {
        this.propMap.put(str, Float.valueOf(f));
        return this;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void transitionStateTo(com.oplusos.systemui.aod.mediapanel.AodMediaControlPanel r9, com.oplusos.systemui.aod.mediapanel.viewstate.ViewState r10, float r11) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.aod.mediapanel.viewstate.ViewState.transitionStateTo(com.oplusos.systemui.aod.mediapanel.AodMediaControlPanel, com.oplusos.systemui.aod.mediapanel.viewstate.ViewState, float):void");
    }
}
