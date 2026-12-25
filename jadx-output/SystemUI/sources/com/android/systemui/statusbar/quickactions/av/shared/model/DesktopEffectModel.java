package com.android.systemui.statusbar.quickactions.av.shared.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopEffectModel {
    private final BlurLevel blurLevel;
    public final boolean blurSupported;
    public final boolean cameraFraming;
    public final boolean cameraFramingSupported;
    public final boolean faceRetouch;
    public final boolean faceRetouchSupported;
    public final boolean liveCaptions;
    public final boolean liveCaptionsSupported;
    public final boolean portraitRelight;
    public final boolean portraitRelightSupported;
    public final boolean studioMic;
    public final boolean studioMicSupported;

    public /* synthetic */ DesktopEffectModel(boolean z, boolean z2, boolean z3, BlurLevel blurLevel, boolean z4, boolean z5, int i) {
        this((i & 1) != 0 ? false : z, true, (i & 4) != 0 ? false : z2, true, (i & 16) != 0 ? false : z3, true, (i & 64) != 0 ? BlurLevel.OFF : blurLevel, true, (i & 256) != 0 ? false : z4, true, (i & 1024) != 0 ? false : z5, true);
    }

    public final BlurLevel component7() {
        return this.blurLevel;
    }

    public final DesktopEffectModel copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, BlurLevel blurLevel, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        return new DesktopEffectModel(z, z2, z3, z4, z5, z6, blurLevel, z7, z8, z9, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DesktopEffectModel)) {
            return false;
        }
        DesktopEffectModel desktopEffectModel = (DesktopEffectModel) obj;
        return this.portraitRelight == desktopEffectModel.portraitRelight && this.portraitRelightSupported == desktopEffectModel.portraitRelightSupported && this.faceRetouch == desktopEffectModel.faceRetouch && this.faceRetouchSupported == desktopEffectModel.faceRetouchSupported && this.studioMic == desktopEffectModel.studioMic && this.studioMicSupported == desktopEffectModel.studioMicSupported && this.blurLevel == desktopEffectModel.blurLevel && this.blurSupported == desktopEffectModel.blurSupported && this.cameraFraming == desktopEffectModel.cameraFraming && this.cameraFramingSupported == desktopEffectModel.cameraFramingSupported && this.liveCaptions == desktopEffectModel.liveCaptions && this.liveCaptionsSupported == desktopEffectModel.liveCaptionsSupported;
    }

    public final BlurLevel getBlurLevel() {
        return this.blurLevel;
    }

    public final boolean getBlurSupported() {
        return this.blurSupported;
    }

    public final boolean getCameraFraming() {
        return this.cameraFraming;
    }

    public final boolean getCameraFramingSupported() {
        return this.cameraFramingSupported;
    }

    public final boolean getFaceRetouch() {
        return this.faceRetouch;
    }

    public final boolean getFaceRetouchSupported() {
        return this.faceRetouchSupported;
    }

    public final boolean getLiveCaptions() {
        return this.liveCaptions;
    }

    public final boolean getLiveCaptionsSupported() {
        return this.liveCaptionsSupported;
    }

    public final boolean getPortraitRelight() {
        return this.portraitRelight;
    }

    public final boolean getPortraitRelightSupported() {
        return this.portraitRelightSupported;
    }

    public final boolean getStudioMic() {
        return this.studioMic;
    }

    public final boolean getStudioMicSupported() {
        return this.studioMicSupported;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.liveCaptionsSupported) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.blurLevel.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.portraitRelight) * 31, 31, this.portraitRelightSupported), 31, this.faceRetouch), 31, this.faceRetouchSupported), 31, this.studioMic), 31, this.studioMicSupported)) * 31, 31, this.blurSupported), 31, this.cameraFraming), 31, this.cameraFramingSupported), 31, this.liveCaptions);
    }

    public String toString() {
        BlurLevel blurLevel = this.blurLevel;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("DesktopEffectModel(portraitRelight=", ", portraitRelightSupported=", ", faceRetouch=", this.portraitRelight, this.portraitRelightSupported);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", faceRetouchSupported=", ", studioMic=", sbM, this.faceRetouch, this.faceRetouchSupported);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", studioMicSupported=", ", blurLevel=", sbM, this.studioMic, this.studioMicSupported);
        sbM.append(blurLevel);
        sbM.append(", blurSupported=");
        sbM.append(this.blurSupported);
        sbM.append(", cameraFraming=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", cameraFramingSupported=", ", liveCaptions=", sbM, this.cameraFraming, this.cameraFramingSupported);
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", liveCaptionsSupported=", ")", sbM, this.liveCaptions, this.liveCaptionsSupported);
    }

    public DesktopEffectModel(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, BlurLevel blurLevel, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.portraitRelight = z;
        this.portraitRelightSupported = z2;
        this.faceRetouch = z3;
        this.faceRetouchSupported = z4;
        this.studioMic = z5;
        this.studioMicSupported = z6;
        this.blurLevel = blurLevel;
        this.blurSupported = z7;
        this.cameraFraming = z8;
        this.cameraFramingSupported = z9;
        this.liveCaptions = z10;
        this.liveCaptionsSupported = z11;
    }
}
