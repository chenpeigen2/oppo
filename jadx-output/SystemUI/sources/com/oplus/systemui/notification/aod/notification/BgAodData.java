package com.oplus.systemui.notification.aod.notification;

import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BgAodData {
    private final BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader;
    private final MixColor mixColor;
    private final BlurMixConfig origin;
    public final int type;

    public BgAodData(int i, MixColor mixColor, BlurMixConfig blurMixConfig, BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader) {
        this.type = i;
        this.mixColor = mixColor;
        this.origin = blurMixConfig;
        this.blurMixMultiWithShader = blurMixMultiWithShader;
    }

    public static /* synthetic */ BgAodData copy$default(BgAodData bgAodData, int i, MixColor mixColor, BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader, int i2) {
        if ((i2 & 1) != 0) {
            i = bgAodData.type;
        }
        if ((i2 & 2) != 0) {
            mixColor = bgAodData.mixColor;
        }
        BlurMixConfig blurMixConfig = bgAodData.origin;
        if ((i2 & 8) != 0) {
            blurMixMultiWithShader = bgAodData.blurMixMultiWithShader;
        }
        return bgAodData.copy(i, mixColor, blurMixConfig, blurMixMultiWithShader);
    }

    public final MixColor component2() {
        return this.mixColor;
    }

    public final BlurMixConfig component3() {
        return this.origin;
    }

    public final BlurMixConfig.BlurMixMultiWithShader component4() {
        return this.blurMixMultiWithShader;
    }

    public final BgAodData copy(int i, MixColor mixColor, BlurMixConfig blurMixConfig, BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader) {
        return new BgAodData(i, mixColor, blurMixConfig, blurMixMultiWithShader);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BgAodData)) {
            return false;
        }
        BgAodData bgAodData = (BgAodData) obj;
        return this.type == bgAodData.type && Intrinsics.areEqual(this.mixColor, bgAodData.mixColor) && Intrinsics.areEqual(this.origin, bgAodData.origin) && Intrinsics.areEqual(this.blurMixMultiWithShader, bgAodData.blurMixMultiWithShader);
    }

    public final BlurMixConfig.BlurMixMultiWithShader getBlurMixMultiWithShader() {
        return this.blurMixMultiWithShader;
    }

    public final MixColor getMixColor() {
        return this.mixColor;
    }

    public final BlurMixConfig getOrigin() {
        return this.origin;
    }

    public final int getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.blurMixMultiWithShader.hashCode() + ((this.origin.hashCode() + ((this.mixColor.hashCode() + (Integer.hashCode(this.type) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "BgAodData(type=" + this.type + ", mixColor=" + this.mixColor + ", origin=" + this.origin + ", blurMixMultiWithShader=" + this.blurMixMultiWithShader + ")";
    }

    public /* synthetic */ BgAodData(int i, MixColor mixColor, BlurMixConfig blurMixConfig) {
        this(i, mixColor, blurMixConfig, BlurMixConfig.BlurMixMultiWithShader.Companion.getEMPTY());
    }
}
