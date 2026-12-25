package com.oplus.systemui.qs.base.shareanimation;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class FadeShareTransitionProperty extends ShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FadeShareTransitionProperty";
    public int endVisibility;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public FadeShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, Float.valueOf(0.0f), Float.valueOf(Float.MIN_VALUE));
    }

    private static /* synthetic */ void getEndVisibility$annotations() {
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "FadeShareTransitionProperty-->".concat("[captureValues]" + ShareTransitionProperty.Companion.simpleNameAndHash(this) + " for " + list));
        }
        getValuesOfDiffState().clear();
        for (ViewGroup viewGroup : list) {
            HashMap<WeakReference<ViewGroup>, Object> valuesOfDiffState = getValuesOfDiffState();
            WeakReference<ViewGroup> weakReference = new WeakReference<>(viewGroup);
            View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(viewGroup, getSharedElementId(), false);
            valuesOfDiffState.put(weakReference, Float.valueOf(viewFindViewByIdUseCache != null ? viewFindViewByIdUseCache.getVisibility() == 0 ? 1.0f : 0.0f : ((Number) getInvalidValue()).floatValue()));
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void ensureSharedElementAndInit(ViewGroup viewGroup) throws NoSuchFieldException {
        View viewFindViewByIdUseCache;
        super.ensureSharedElementAndInit(viewGroup);
        ViewGroup targetViewHost = getTargetViewHost();
        this.endVisibility = (targetViewHost == null || (viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(targetViewHost, getSharedElementId(), true)) == null) ? 8 : viewFindViewByIdUseCache.getVisibility();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "FadeShareTransitionProperty-->".concat("[ensureSharedElementInTargetHost]" + ShareTransitionProperty.Companion.simpleNameAndHash(this) + " endVisibility = " + this.endVisibility));
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Float getValue(View view) {
        return Float.valueOf(view.getTransitionAlpha());
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public ShareTransitionProperty moveTo(ViewGroup viewGroup) throws NoSuchFieldException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            ShareTransitionProperty.Companion companion = ShareTransitionProperty.Companion;
            String strSimpleNameAndHash = companion.simpleNameAndHash(this);
            ViewGroup targetViewHost = getTargetViewHost();
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(companion.simpleNameAndHash(viewGroup), "FadeShareTransitionProperty-->", "SystemUi--QuickSettings", ExifInterface$$ExternalSyntheticOutline1.m("[moveTo]", strSimpleNameAndHash, " from ", targetViewHost != null ? companion.simpleNameAndHash(targetViewHost) : null, " to "));
        }
        if (Intrinsics.areEqual(viewGroup, getTargetViewHost())) {
            return this;
        }
        FadeShareTransitionProperty fadeShareTransitionProperty = new FadeShareTransitionProperty(viewGroup, getSharedElementId());
        fadeShareTransitionProperty.getValuesOfDiffState().clear();
        fadeShareTransitionProperty.getValuesOfDiffState().putAll(getValuesOfDiffState());
        fadeShareTransitionProperty.ensureSharedElementAndInit(getExpectedFromHost());
        Float f = (Float) getSavedValueWhenEnd();
        if (f != null) {
            fadeShareTransitionProperty.setValue(Float.valueOf(f.floatValue()));
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("[moveTo]", ShareTransitionProperty.Companion.simpleNameAndHash(this), " continue successfully", "FadeShareTransitionProperty-->", "SystemUi--QuickSettings");
        }
        return fadeShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        View viewFindViewByIdUseCache;
        super.onTransitionEnd(false);
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null && (viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(targetViewHost, getSharedElementId(), true)) != null) {
            viewFindViewByIdUseCache.setTransitionVisibility(this.endVisibility);
            viewFindViewByIdUseCache.setTransitionAlpha(1.0f);
            Object parent = viewFindViewByIdUseCache.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view != null) {
                view.invalidate();
            }
        }
        ViewGroup targetViewHost2 = getTargetViewHost();
        if (targetViewHost2 != null) {
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost2, getSharedElementId());
        }
    }

    public void setProgress(float f, float f2, float f3, float f4) {
        if (((Number) getInvalidValue()).floatValue() == f4) {
            f4 = ((Number) (((Number) getValue()).floatValue() == ((Number) getInvalidValue()).floatValue() ? getDefValue() : getValue())).floatValue();
        }
        if (0.0f > f2 || f2 > 1.0f || 0.0f > f3 || f3 > 1.0f) {
            return;
        }
        setValue(Float.valueOf(((f - f4) * f2 * f3) + f4));
    }

    public void setValue(View view, float f) {
        view.setTransitionVisibility(0);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        view.setTransitionAlpha(f);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).floatValue());
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public /* bridge */ /* synthetic */ void setProgress(float f, float f2, Object obj, Object obj2) {
        setProgress(((Number) obj).floatValue(), f, f2, ((Number) obj2).floatValue());
    }
}
