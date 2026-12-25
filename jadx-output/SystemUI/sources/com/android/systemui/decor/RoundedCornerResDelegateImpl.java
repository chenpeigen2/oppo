package com.android.systemui.decor;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemProperties;
import android.util.DisplayUtils;
import android.util.Size;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.ScreenDecorationsEx;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RoundedCornerResDelegateImpl implements RoundedCornerResDelegate, Dumpable {
    public static final Companion Companion = new Companion();
    public static final boolean DEBUG_FORCE_SHOW_SCREEN_DECORATIONS = SystemProperties.getBoolean("debug.force_show_screen_decorations", false);
    private Drawable bottomLeftRoundedDrawable;
    private Drawable bottomRightRoundedDrawable;
    private Drawable bottomRoundedDrawable;
    private Drawable cutoutDrawable;
    private String displayUniqueId;
    public boolean hasBottom;
    public boolean hasTop;
    public int reloadToken;
    private final Resources res;
    private Drawable topLeftRoundedDrawable;
    private Drawable topRightRoundedDrawable;
    private Drawable topRoundedDrawable;
    private Size topRoundedSize = new Size(0, 0);
    private Size bottomRoundedSize = new Size(0, 0);
    public float physicalPixelDisplaySizeRatio = 1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public RoundedCornerResDelegateImpl(Resources resources, String str) {
        this.res = resources;
        this.displayUniqueId = str;
        reloadRes();
        reloadMeasures();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("RoundedCornerResDelegate state:");
        printWriter.println("  hasTop=" + getHasTop());
        printWriter.println("  hasBottom=" + getHasBottom());
        printWriter.println(MutableVectorKt$$ExternalSyntheticOutline0.m("  topRoundedSize(w,h)=(", getTopRoundedSize().getWidth(), getTopRoundedSize().getHeight(), ",", ")"));
        printWriter.println(MutableVectorKt$$ExternalSyntheticOutline0.m("  bottomRoundedSize(w,h)=(", getBottomRoundedSize().getWidth(), getBottomRoundedSize().getHeight(), ",", ")"));
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  physicalPixelDisplaySizeRatio=", getPhysicalPixelDisplaySizeRatio(), printWriter);
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getBottomLeftRoundedDrawable() {
        return this.bottomLeftRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getBottomRightRoundedDrawable() {
        return this.bottomRightRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getBottomRoundedDrawable() {
        return this.bottomRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Size getBottomRoundedSize() {
        return this.bottomRoundedSize;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getCutoutDrawable() {
        return this.cutoutDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public boolean getHasBottom() {
        return this.hasBottom;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public boolean getHasTop() {
        return this.hasTop;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public float getPhysicalPixelDisplaySizeRatio() {
        return this.physicalPixelDisplaySizeRatio;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getTopLeftRoundedDrawable() {
        return this.topLeftRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getTopRightRoundedDrawable() {
        return this.topRightRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getTopRoundedDrawable() {
        return this.topRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Size getTopRoundedSize() {
        return this.topRoundedSize;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public String getUniqueId() {
        return this.displayUniqueId;
    }

    public final void reloadMeasures() {
        Drawable topRoundedDrawable = getTopRoundedDrawable();
        if (topRoundedDrawable != null) {
            this.topRoundedSize = new Size(topRoundedDrawable.getIntrinsicWidth(), topRoundedDrawable.getIntrinsicHeight());
        }
        Drawable bottomRoundedDrawable = getBottomRoundedDrawable();
        if (bottomRoundedDrawable != null) {
            this.bottomRoundedSize = new Size(bottomRoundedDrawable.getIntrinsicWidth(), bottomRoundedDrawable.getIntrinsicHeight());
        }
        if (getPhysicalPixelDisplaySizeRatio() == 1.0f) {
            return;
        }
        if (getTopRoundedSize().getWidth() != 0) {
            this.topRoundedSize = new Size((int) ((getPhysicalPixelDisplaySizeRatio() * getTopRoundedSize().getWidth()) + 0.5f), (int) ((getPhysicalPixelDisplaySizeRatio() * getTopRoundedSize().getHeight()) + 0.5f));
        }
        if (getBottomRoundedSize().getWidth() != 0) {
            this.bottomRoundedSize = new Size((int) ((getPhysicalPixelDisplaySizeRatio() * getBottomRoundedSize().getWidth()) + 0.5f), (int) ((getPhysicalPixelDisplaySizeRatio() * getBottomRoundedSize().getHeight()) + 0.5f));
        }
    }

    public final void reloadRes() {
        int displayUniqueIdConfigIndex = DisplayUtils.getDisplayUniqueIdConfigIndex(this.res, this.displayUniqueId);
        boolean zIsOplusDisplaySoftRoundedCornerEnabled = ScreenDecorations.isOplusDisplaySoftRoundedCornerEnabled(this.res, this.displayUniqueId);
        StatusBarFeatureOption.INSTANCE.getClass();
        boolean zIsRoundCornerSupport = StatusBarFeatureOption.isRoundCornerSupport();
        boolean z = DEBUG_FORCE_SHOW_SCREEN_DECORATIONS;
        this.hasTop = (zIsRoundCornerSupport && zIsOplusDisplaySoftRoundedCornerEnabled) || z;
        this.hasBottom = (StatusBarFeatureOption.isRoundCornerSupport() && zIsOplusDisplaySoftRoundedCornerEnabled) || z;
        ScreenDecorationsEx oplusScreenDecorationsEx = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusScreenDecorationsEx();
        this.topLeftRoundedDrawable = oplusScreenDecorationsEx.getRoundedCornerDrawable(displayUniqueIdConfigIndex, 0);
        this.topRightRoundedDrawable = oplusScreenDecorationsEx.getRoundedCornerDrawable(displayUniqueIdConfigIndex, 1);
        this.bottomLeftRoundedDrawable = oplusScreenDecorationsEx.getRoundedCornerDrawable(displayUniqueIdConfigIndex, 2);
        this.bottomRightRoundedDrawable = oplusScreenDecorationsEx.getRoundedCornerDrawable(displayUniqueIdConfigIndex, 3);
        this.cutoutDrawable = oplusScreenDecorationsEx.getCutoutDrawable(displayUniqueIdConfigIndex);
        this.topRoundedDrawable = getTopLeftRoundedDrawable();
        this.bottomRoundedDrawable = getBottomLeftRoundedDrawable();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("hasTop: ", ", hasBottom: ", " ", getHasTop(), getHasBottom());
        sbM.append(zIsOplusDisplaySoftRoundedCornerEnabled);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "ScreenDecorationsEx", sbM.toString(), null, 8);
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public void setPhysicalPixelDisplaySizeRatio(float f) {
        if (this.physicalPixelDisplaySizeRatio == f) {
            return;
        }
        this.physicalPixelDisplaySizeRatio = f;
        reloadMeasures();
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public void updateDisplayUniqueId(String str, Integer num) {
        if (Intrinsics.areEqual(this.displayUniqueId, str)) {
            if (num == null || this.reloadToken == num.intValue()) {
                return;
            }
            this.reloadToken = num.intValue();
            reloadMeasures();
            return;
        }
        this.displayUniqueId = str;
        if (num != null) {
            this.reloadToken = num.intValue();
        }
        reloadRes();
        reloadMeasures();
    }
}
