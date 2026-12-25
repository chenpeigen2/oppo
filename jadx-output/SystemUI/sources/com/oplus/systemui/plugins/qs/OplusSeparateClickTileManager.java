package com.oplus.systemui.plugins.qs;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.TileTipsData;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSeparateClickTileManager {
    private static final String TAG = "OplusSeparateClickTileManager";
    private Integer clickQSTileState;
    private CharSequence clickQsTileFunctionName;
    public boolean qsListening;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new OplusSeparateClickTileManager$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusSeparateClickTileManager getInstance() {
            return (OplusSeparateClickTileManager) OplusSeparateClickTileManager.instance$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.OplusSeparateClickTileManager$onThreeStageChange$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ View $announceHost;
        public /* synthetic */ String $showMaintext;

        @Override // java.lang.Runnable
        public final void run() {
            this.$announceHost.announceForAccessibility(this.$showMaintext);
        }
    }

    public final void onClickTileStateChange(Context context, QSTile.State state) throws Resources.NotFoundException {
        int i;
        String string;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            boolean z = state.toggleable;
            TileTipsData tileTipsData = state.functionName;
            int i2 = state.state;
            CharSequence charSequence = this.clickQsTileFunctionName;
            Log.d("SystemUi--QuickSettings", "OplusSeparateClickTileManager-->".concat("onClickTileStateChange ,toggleable = " + z + " ,state.functionName = " + tileTipsData + " ,state.state = " + i2 + ",clickQsTileFunctionName = " + ((Object) charSequence) + " ,clickQSTileState = " + this.clickQSTileState + " , qsListening = " + this.qsListening));
        }
        if (this.clickQsTileFunctionName != null && Intrinsics.areEqual(state.functionName.getMainText(), this.clickQsTileFunctionName)) {
            int i3 = state.state;
            Integer num = this.clickQSTileState;
            if ((num == null || i3 != num.intValue()) && (i = state.state) != 0 && state.toggleable && this.qsListening) {
                if (i == 2) {
                    string = context.getResources().getString(R.string.oplus_separate_qs_tile_open_message, state.functionName.getMainText());
                    string.getClass();
                } else {
                    string = context.getResources().getString(R.string.oplus_separate_qs_tile_close_message, state.functionName.getMainText());
                    string.getClass();
                }
                int color = QsColorUtil.isTextNeedUseLightColorWhenLight(context, QsColorUtil.getQsColorState()) ? -1 : context.getColor(R.color.status_bar_qs_tile_label_color);
                TemporarilyInfoManager companion = TemporarilyInfoManager.Companion.getInstance();
                CharSequence subText = state.functionName.getSubText();
                companion.show(string, subText != null ? subText.toString() : null, String.valueOf(state.functionName.getMainText()), new TemporarilyInfoManager.InfoShowStyle(color, 11));
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    CharSequence subText2 = state.functionName.getSubText();
                    int i4 = state.state;
                    StringBuilder sb = new StringBuilder("show temporarily info text = ");
                    sb.append(string);
                    sb.append(",subtext = ");
                    sb.append((Object) subText2);
                    sb.append(",state = ");
                    MobileInputLogger$$ExternalSyntheticOutline0.m(i4, "OplusSeparateClickTileManager-->", "SystemUi--QuickSettings", sb);
                }
            }
        }
        if (Intrinsics.areEqual(state.functionName.getMainText(), this.clickQsTileFunctionName)) {
            this.clickQsTileFunctionName = null;
            this.clickQSTileState = null;
        }
    }

    public final void onQStileClick(CharSequence charSequence, int i) {
        this.clickQsTileFunctionName = charSequence;
        this.clickQSTileState = Integer.valueOf(i);
    }

    public final void onThreeStageChange(Context context, QSTile.State state, View view) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            boolean z = state.toggleable;
            TileTipsData tileTipsData = state.functionName;
            int i = state.state;
            CharSequence charSequence = this.clickQsTileFunctionName;
            Integer num = this.clickQSTileState;
            boolean z2 = this.qsListening;
            int i2 = state.threeStageMode;
            StringBuilder sb = new StringBuilder("onThreeStageChange ,toggleable = ");
            sb.append(z);
            sb.append(" ,state.functionName = ");
            sb.append(tileTipsData);
            sb.append(" ,state.state = ");
            sb.append(i);
            sb.append(",clickQsTileFunctionName = ");
            sb.append((Object) charSequence);
            sb.append(" ,clickQSTileState = ");
            sb.append(num);
            sb.append(" ,qsListening = ");
            sb.append(z2);
            sb.append(" threeStageMode:");
            MobileInputLogger$$ExternalSyntheticOutline0.m(i2, "OplusSeparateClickTileManager-->", "SystemUi--QuickSettings", sb);
        }
        if (state.state != 0 && state.toggleable && this.qsListening) {
            int i3 = state.threeStageMode;
            String string = i3 != 0 ? i3 != 1 ? i3 != 2 ? "" : context.getResources().getString(R.string.oplus_qs_ring_title) : context.getResources().getString(R.string.oplus_qs_vibrate_title) : context.getResources().getString(R.string.oplus_qs_silent_title);
            int color = QsColorUtil.isTextNeedUseLightColorWhenLight(context, QsColorUtil.getQsColorState()) ? -1 : context.getColor(R.color.status_bar_qs_tile_label_color);
            TemporarilyInfoManager companion = TemporarilyInfoManager.Companion.getInstance();
            CharSequence subText = state.functionName.getSubText();
            companion.show(string, subText != null ? subText.toString() : null, String.valueOf(state.functionName.getMainText()), new TemporarilyInfoManager.InfoShowStyle(color, 11));
            if (string.length() > 0 && view != null) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$announceHost = view;
                anonymousClass2.$showMaintext = string;
                VarHandle.storeStoreFence();
                view.post(anonymousClass2);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                int i4 = state.state;
                CharSequence subText2 = state.functionName.getSubText();
                int i5 = state.threeStageMode;
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i4, "show temporarily info text = ", string, ",state = ", ",subtext = ");
                sbM4621m.append((Object) subText2);
                sbM4621m.append(",threeStageMode:");
                sbM4621m.append(i5);
                Log.d("SystemUi--QuickSettings", "OplusSeparateClickTileManager-->".concat(sbM4621m.toString()));
            }
        }
        if (Intrinsics.areEqual(state.functionName.getMainText(), this.clickQsTileFunctionName)) {
            this.clickQsTileFunctionName = null;
            this.clickQSTileState = null;
        }
    }

    public final void setListening(boolean z) {
        this.qsListening = z;
        this.clickQsTileFunctionName = null;
        this.clickQSTileState = null;
    }

    public final void onThreeStageChange(Context context, QSTile.State state) {
        onThreeStageChange(context, state, null);
    }
}
