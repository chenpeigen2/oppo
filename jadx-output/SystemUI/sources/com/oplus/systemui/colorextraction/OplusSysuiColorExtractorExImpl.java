package com.oplus.systemui.colorextraction;

import android.content.Context;
import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.colorextraction.OplusSysuiColorExtractorEx;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSysuiColorExtractorExImpl extends OplusSysuiColorExtractorEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusSysuiColorExtractorExImpl";
    private final Context context;
    public int mMainColor = -16777216;
    public boolean mSupportsDarkText;
    private final OplusSysuiColorExtractorExImpl$mWallpaperColorObserver$1 mWallpaperColorObserver;
    private final SysuiColorExtractor sysuiColorExtractor;
    public boolean triggeringColorsChanged;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusSysuiColorExtractorExImpl(Context context, SysuiColorExtractor sysuiColorExtractor) {
        this.context = context;
        this.sysuiColorExtractor = sysuiColorExtractor;
        OplusSysuiColorExtractorExImpl$mWallpaperColorObserver$1 oplusSysuiColorExtractorExImpl$mWallpaperColorObserver$1 = new OplusSysuiColorExtractorExImpl$mWallpaperColorObserver$1();
        oplusSysuiColorExtractorExImpl$mWallpaperColorObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWallpaperColorObserver = oplusSysuiColorExtractorExImpl$mWallpaperColorObserver$1;
        OplusWallpaperColorManager.INSTANCE.addCallback(context, oplusSysuiColorExtractorExImpl$mWallpaperColorObserver$1);
    }

    public static final void access$applyColors(OplusSysuiColorExtractorExImpl oplusSysuiColorExtractorExImpl, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("applyColors(", "), mSupportsDarkText = ", "OplusSysuiColorExtractorExImpl-->", z, oplusSysuiColorExtractorExImpl.mSupportsDarkText));
        }
        if (oplusSysuiColorExtractorExImpl.mSupportsDarkText != z) {
            oplusSysuiColorExtractorExImpl.mSupportsDarkText = z;
            oplusSysuiColorExtractorExImpl.mMainColor = z ? -1 : -16777216;
            oplusSysuiColorExtractorExImpl.updateNeutralColorsLockColor();
            oplusSysuiColorExtractorExImpl.triggeringColorsChanged = true;
            oplusSysuiColorExtractorExImpl.sysuiColorExtractor.triggerColorsChanged(2);
            oplusSysuiColorExtractorExImpl.triggeringColorsChanged = false;
        }
    }

    @Override // com.android.systemui.colorextraction.OplusSysuiColorExtractorEx
    public final void extractWallpaperColors() {
        updateNeutralColorsLockColor();
    }

    public final int getMMainColor() {
        return this.mMainColor;
    }

    public final boolean getMSupportsDarkText() {
        return this.mSupportsDarkText;
    }

    public final boolean getTriggeringColorsChanged() {
        return this.triggeringColorsChanged;
    }

    @Override // com.android.systemui.colorextraction.OplusSysuiColorExtractorEx
    public final void onColorsChanged() {
        updateNeutralColorsLockColor();
    }

    public final void setMMainColor(int i) {
        this.mMainColor = i;
    }

    public final void setMSupportsDarkText(boolean z) {
        this.mSupportsDarkText = z;
    }

    public final void setTriggeringColorsChanged(boolean z) {
        this.triggeringColorsChanged = z;
    }

    public final void updateNeutralColorsLockColor() {
        this.sysuiColorExtractor.mNeutralColorsLock.setSupportsDarkText(this.mSupportsDarkText);
        this.sysuiColorExtractor.mNeutralColorsLock.setMainColor(this.mMainColor);
    }
}
