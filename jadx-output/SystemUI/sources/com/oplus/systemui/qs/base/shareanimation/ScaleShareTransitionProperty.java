package com.oplus.systemui.qs.base.shareanimation;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScaleShareTransitionProperty extends ShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ScaleShareTransitionProperty";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScaleShareTransitionProperty(ViewGroup viewGroup, int i, float f) {
        super(viewGroup, i, Float.valueOf(f), Float.valueOf(Float.MIN_VALUE));
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Float getValue(View view) {
        return Float.valueOf(view.getScaleX());
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void initValue(ViewGroup viewGroup, View view, boolean z) {
        super.initValue(viewGroup, view, z);
        view.setPivotX(0.0f);
        view.setPivotY(view.getHeight() / 2.0f);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public ShareTransitionProperty moveTo(ViewGroup viewGroup) throws NoSuchFieldException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            ShareTransitionProperty.Companion companion = ShareTransitionProperty.Companion;
            String strSimpleNameAndHash = companion.simpleNameAndHash(this);
            ViewGroup targetViewHost = getTargetViewHost();
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(companion.simpleNameAndHash(viewGroup), "ScaleShareTransitionProperty-->", "SystemUi--QuickSettings", ExifInterface$$ExternalSyntheticOutline1.m("[moveTo]", strSimpleNameAndHash, " from ", targetViewHost != null ? companion.simpleNameAndHash(targetViewHost) : null, " to "));
        }
        if (Intrinsics.areEqual(viewGroup, getTargetViewHost())) {
            return this;
        }
        ScaleShareTransitionProperty scaleShareTransitionProperty = new ScaleShareTransitionProperty(viewGroup, getSharedElementId(), ((Number) getDefValue()).floatValue());
        scaleShareTransitionProperty.getValuesOfDiffState().clear();
        scaleShareTransitionProperty.getValuesOfDiffState().putAll(getValuesOfDiffState());
        scaleShareTransitionProperty.ensureSharedElementAndInit(getExpectedFromHost());
        Float f = (Float) getSavedValueWhenEnd();
        if (f != null) {
            scaleShareTransitionProperty.setValue(Float.valueOf(f.floatValue()));
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("[moveTo]", ShareTransitionProperty.Companion.simpleNameAndHash(this), " continue successfully", "ScaleShareTransitionProperty-->", "SystemUi--QuickSettings");
        }
        return scaleShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        View viewFindViewByIdUseCache;
        super.onTransitionEnd(false);
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null && (viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(targetViewHost, getSharedElementId(), true)) != null) {
            viewFindViewByIdUseCache.setScaleX(1.0f);
            viewFindViewByIdUseCache.setScaleY(1.0f);
        }
        ViewGroup targetViewHost2 = getTargetViewHost();
        if (targetViewHost2 != null) {
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost2, getSharedElementId());
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void setProgress(float f, float f2, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        if (f < 0.0f || f > 1.0f) {
            return;
        }
        if (((Number) getInvalidValue()).floatValue() == fFloatValue2) {
            fFloatValue2 = ((Number) (((Number) getValue()).floatValue() == ((Number) getInvalidValue()).floatValue() ? getDefValue() : getValue())).floatValue();
        }
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fFloatValue, fFloatValue2, f, fFloatValue2);
        Float fValueOf = Float.valueOf(fM);
        StringBuilder sbM = ConstraintSet$$ExternalSyntheticOutline0.m("[setProgress]", ShareTransitionProperty.Companion.simpleNameAndHash(this), " [", fFloatValue2, "~");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, fFloatValue, "], progress=", f, ", value=");
        sbM.append(fM);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
        setValue(fValueOf);
    }

    public void setValue(View view, float f) {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("height:", view.getHeight(), view.getWidth(), ", width:", " ratio:");
        sbM.append(f);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
        view.setScaleX(f);
        view.setScaleY(f);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).floatValue());
    }
}
