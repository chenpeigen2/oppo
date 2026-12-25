package com.oplus.systemui.qs.base.seek;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView;
import com.oplus.systemui.qs.base.tile.QSLottieAnimationView;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQsVolumeIconView$normalRouteIconState$1 implements OplusQsVolumeIconView.VolumeIconState {
    public Boolean aboveThreshold;
    public QSLottieAnimationView.ColorfulConfig colorfulConfig;
    public String currentAsset;
    public int currentEndFrame;
    public int currentStartFrame;
    public boolean isGlobalTheme;
    public Boolean lastAboveThreshold;
    public final /* synthetic */ OplusQsVolumeIconView this$0;
    public int lastLevel = -1;
    public String lastJsonRes = "";
    public int lastDistanceFromBottom = -1;
    public float currentSpeed = 1.0f;

    public OplusQsVolumeIconView$normalRouteIconState$1(OplusQsVolumeIconView oplusQsVolumeIconView) {
        this.this$0 = oplusQsVolumeIconView;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView.VolumeIconState
    public Float getAlpha() {
        QSLottieAnimationView.ColorfulConfig colorfulConfig = this.colorfulConfig;
        if (colorfulConfig != null) {
            return Float.valueOf(colorfulConfig.getEndAlpha());
        }
        return null;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView.VolumeIconState
    public String getDescription() {
        return "NormalRouteIconState";
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView.VolumeIconState
    public final Boolean isMuted() {
        int i = this.lastLevel;
        if (i == -1) {
            return null;
        }
        return Boolean.valueOf(i == 0);
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView.VolumeIconState
    public final void onStateEnter() {
        OplusQsVolumeIconView oplusQsVolumeIconView = this.this$0;
        String str = oplusQsVolumeIconView.tag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->normalRouteIconState onStateEnter", "SystemUi--QuickSettings");
        }
        this.isGlobalTheme = QsColorUtil.isGlobalThemeApplied(oplusQsVolumeIconView.getContext());
        this.lastLevel = -1;
        this.lastJsonRes = "";
        this.currentAsset = null;
        this.lastDistanceFromBottom = -1;
        this.aboveThreshold = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01ac  */
    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView.VolumeIconState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVolumeStateChanged(com.android.systemui.plugins.qs.QSVolume.VolumeState r23) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView$normalRouteIconState$1.onVolumeStateChanged(com.android.systemui.plugins.qs.QSVolume$VolumeState):void");
    }

    public final void updateAnimation$1(String str, int i, int i2, int i3, float f) {
        OplusQsVolumeIconView oplusQsVolumeIconView = this.this$0;
        String str2 = oplusQsVolumeIconView.tag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
            String str3 = this.currentAsset;
            Boolean boolIsMuted = isMuted();
            Boolean bool = this.aboveThreshold;
            Boolean bool2 = this.lastAboveThreshold;
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "updateAnimation currentAsset:", str3, " startFrame:", ", endFrame:");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, " frame:", " speed:", sbM4621m);
            sbM4621m.append(f);
            sbM4621m.append(" isMuted:");
            sbM4621m.append(boolIsMuted);
            sbM4621m.append(" assetName:");
            sbM4621m.append(str);
            sbM4621m.append(" aboveThreshold:");
            sbM4621m.append(bool);
            sbM4621m.append(" lastAboveThreshold:");
            sbM4621m.append(bool2);
            sbM4621m.append(" ");
            sbM16m.append(sbM4621m.toString());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        this.currentStartFrame = i;
        this.currentEndFrame = i2;
        this.currentSpeed = f;
        if (str.equals(this.currentAsset)) {
            oplusQsVolumeIconView.setTintColorfulConfig(str, this.colorfulConfig);
            oplusQsVolumeIconView.setMinAndMaxFrame(this.currentStartFrame, this.currentEndFrame);
            oplusQsVolumeIconView.setSpeed(this.currentSpeed);
            oplusQsVolumeIconView.setFrame(i3);
            oplusQsVolumeIconView.playAnimation();
            return;
        }
        oplusQsVolumeIconView.removeAllLottieOnCompositionLoadedListener();
        oplusQsVolumeIconView.setImageDrawable(null);
        OplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2 oplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2 = new OplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2(0);
        oplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2.this$0 = oplusQsVolumeIconView;
        oplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2.$assetName = str;
        oplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2.this$1 = this;
        oplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2.$frame = i3;
        oplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2.$startFrame = i;
        oplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2.$endFrame = i2;
        oplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2.$speed = f;
        VarHandle.storeStoreFence();
        oplusQsVolumeIconView.addLottieOnCompositionLoadedListener(oplusQsVolumeIconView$normalRouteIconState$1$updateAnimation$2);
        oplusQsVolumeIconView.setAnimation(str);
        this.currentAsset = str;
    }
}
