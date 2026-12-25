package com.oplus.systemui.qs.slider.temporarilytips;

import android.util.Log;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.TileTipsData;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.slider.OplusQsDetailColorUtil;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailClickTileManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsDetailClickTileManager";
    private Integer clickQSTileState;
    private Integer clickQSTileThreeStageMode;
    private CharSequence clickQsTileFunctionName;
    private final RelativeLayout temporarilyTipsContainer;
    private final OplusQsDetailTemporarilyTipsManager temporarilyTipsManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsDetailClickTileManager(RelativeLayout relativeLayout, int i) {
        this.temporarilyTipsContainer = relativeLayout;
        this.temporarilyTipsManager = new OplusQsDetailTemporarilyTipsManager(relativeLayout, i);
    }

    public final void destroy() {
        this.clickQsTileFunctionName = null;
        this.clickQSTileState = null;
        this.clickQSTileThreeStageMode = null;
        this.temporarilyTipsManager.destroy();
    }

    public final String getSegmentStateTips(QSTile.State state) {
        return this.temporarilyTipsContainer.getResources().getString(R.string.qs_audio_ear_mode_switch, state.label, state.secondaryLabel);
    }

    public final void onClickTile(QSTile.State state) {
        this.clickQsTileFunctionName = state.label;
        this.clickQSTileState = Integer.valueOf(state.state);
        this.clickQSTileThreeStageMode = Integer.valueOf(state.threeStageMode);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            CharSequence charSequence = this.clickQsTileFunctionName;
            Log.d("SystemUi--QuickSettings", "OplusQsDetailClickTileManager-->".concat("handleClickTile: functionName = " + ((Object) charSequence) + ", tileState = " + this.clickQSTileState + ",  threeStageMode = " + this.clickQSTileThreeStageMode));
        }
    }

    public final void onClickTileSegmentStateChange(QSTile.State state) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            boolean z = state.toggleable;
            TileTipsData tileTipsData = state.functionName;
            int i = state.threeStageMode;
            CharSequence charSequence = state.secondaryLabel;
            CharSequence charSequence2 = this.clickQsTileFunctionName;
            Log.d("SystemUi--QuickSettings", "OplusQsDetailClickTileManager-->".concat("onClickTileSegmentStateChange, toggleable = " + z + ", functionName = " + tileTipsData + ", threeStageMode = " + i + ", secondaryLabel = " + ((Object) charSequence) + ", clickQsTileFunctionName = " + ((Object) charSequence2) + ", clickQSTileThreeStageMode = " + this.clickQSTileThreeStageMode));
        }
        CharSequence charSequence3 = this.clickQsTileFunctionName;
        if (charSequence3 != null && Intrinsics.areEqual(state.label, charSequence3)) {
            int i2 = state.threeStageMode;
            Integer num = this.clickQSTileThreeStageMode;
            if (num == null || i2 != num.intValue()) {
                String segmentStateTips = getSegmentStateTips(state);
                this.temporarilyTipsManager.show(segmentStateTips, OplusQsDetailColorUtil.INSTANCE.getCurrentColor(this.temporarilyTipsContainer.getContext()), state.label.toString());
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    int i3 = state.state;
                    CharSequence subText = state.functionName.getSubText();
                    int i4 = state.threeStageMode;
                    StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i3, "show temporarily info tips = ", segmentStateTips, ",state = ", ",subtext = ");
                    sbM4621m.append((Object) subText);
                    sbM4621m.append(",threeStageMode:");
                    sbM4621m.append(i4);
                    Log.d("SystemUi--QuickSettings", "OplusQsDetailClickTileManager-->".concat(sbM4621m.toString()));
                }
            }
        }
        if (Intrinsics.areEqual(state.functionName.getMainText(), this.clickQsTileFunctionName)) {
            this.clickQsTileFunctionName = null;
            this.clickQSTileState = null;
            this.clickQSTileThreeStageMode = null;
        }
    }

    public final void onClickTileSwitchStateChange(QSTile.State state) {
        int i;
        String string;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            boolean z = state.toggleable;
            TileTipsData tileTipsData = state.functionName;
            int i2 = state.state;
            CharSequence charSequence = this.clickQsTileFunctionName;
            Log.d("SystemUi--QuickSettings", "OplusQsDetailClickTileManager-->".concat("onClickTileSwitchStateChange, toggleable = " + z + ", functionName = " + tileTipsData + ", state = " + i2 + ", clickQsTileFunctionName = " + ((Object) charSequence) + ", clickQSTileState = " + this.clickQSTileState));
        }
        CharSequence charSequence2 = this.clickQsTileFunctionName;
        if (charSequence2 != null && Intrinsics.areEqual(state.label, charSequence2)) {
            int i3 = state.state;
            Integer num = this.clickQSTileState;
            if ((num == null || i3 != num.intValue()) && (i = state.state) != 0) {
                RelativeLayout relativeLayout = this.temporarilyTipsContainer;
                if (i == 2) {
                    string = relativeLayout.getResources().getString(R.string.oplus_separate_qs_tile_open_message, state.label);
                    string.getClass();
                } else {
                    string = relativeLayout.getResources().getString(R.string.oplus_separate_qs_tile_close_message, state.label);
                    string.getClass();
                }
                this.temporarilyTipsManager.show(string, OplusQsDetailColorUtil.INSTANCE.getCurrentColor(this.temporarilyTipsContainer.getContext()), state.label.toString());
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    CharSequence subText = state.functionName.getSubText();
                    int i4 = state.state;
                    StringBuilder sb = new StringBuilder("show temporarily info tips = ");
                    sb.append(string);
                    sb.append(", subtext = ");
                    sb.append((Object) subText);
                    sb.append(", state = ");
                    MobileInputLogger$$ExternalSyntheticOutline0.m(i4, "OplusQsDetailClickTileManager-->", "SystemUi--QuickSettings", sb);
                }
            }
        }
        if (Intrinsics.areEqual(state.functionName.getMainText(), this.clickQsTileFunctionName)) {
            this.clickQsTileFunctionName = null;
            this.clickQSTileState = null;
            this.clickQSTileThreeStageMode = null;
        }
    }
}
