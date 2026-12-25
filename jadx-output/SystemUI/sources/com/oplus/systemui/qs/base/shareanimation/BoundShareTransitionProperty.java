package com.oplus.systemui.qs.base.shareanimation;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.core.view.OneShotPreDrawListener;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BoundShareTransitionProperty extends ShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BoundShareTransitionProperty";
    private final Rect endRect;
    private final Rect getRectHost;
    public final boolean isNestedBoundShare;
    private final RectLost rectLost;
    private final Rect targetValueHost;
    private final Rect targetValueTransferredHost;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class RectLost {
        public float bottom;
        public float left;
        public float right;
        public float top;

        public RectLost(float f, float f2, float f3, float f4) {
            this.left = f;
            this.top = f2;
            this.right = f3;
            this.bottom = f4;
        }

        public final int apply(float f, int i) {
            if (i == 1) {
                float f2 = this.left + f;
                int i2 = (int) f2;
                this.left = f2 - i2;
                return i2;
            }
            if (i == 2) {
                float f3 = this.top + f;
                int i3 = (int) f3;
                this.top = f3 - i3;
                return i3;
            }
            if (i == 3) {
                float f4 = this.right + f;
                int i4 = (int) f4;
                this.right = f4 - i4;
                return i4;
            }
            if (i != 4) {
                return (int) f;
            }
            float f5 = this.bottom + f;
            int i5 = (int) f5;
            this.bottom = f5 - i5;
            return i5;
        }

        public final RectLost copy(float f, float f2, float f3, float f4) {
            return new RectLost(f, f2, f3, f4);
        }

        public final void copyTo(RectLost rectLost) {
            rectLost.left = this.left;
            rectLost.top = this.top;
            rectLost.right = this.right;
            rectLost.bottom = this.bottom;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RectLost)) {
                return false;
            }
            RectLost rectLost = (RectLost) obj;
            return Float.compare(this.left, rectLost.left) == 0 && Float.compare(this.top, rectLost.top) == 0 && Float.compare(this.right, rectLost.right) == 0 && Float.compare(this.bottom, rectLost.bottom) == 0;
        }

        public final float getBottom() {
            return this.bottom;
        }

        public final float getLeft() {
            return this.left;
        }

        public final float getRight() {
            return this.right;
        }

        public final float getTop() {
            return this.top;
        }

        public final int hashCode() {
            return Float.hashCode(this.bottom) + ChangeSize$$ExternalSyntheticOutline0.m(this.right, ChangeSize$$ExternalSyntheticOutline0.m(this.top, Float.hashCode(this.left) * 31, 31), 31);
        }

        public final void setBottom(float f) {
            this.bottom = f;
        }

        public final void setLeft(float f) {
            this.left = f;
        }

        public final void setRight(float f) {
            this.right = f;
        }

        public final void setTop(float f) {
            this.top = f;
        }

        public String toString() {
            float f = this.left;
            float f2 = this.top;
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("RectLost(left=", f, ", top=", f2, ", right="), this.right, ", bottom=", this.bottom, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.shareanimation.BoundShareTransitionProperty$captureValues$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements BiFunction {
        public /* synthetic */ BoundShareTransitionProperty this$0;

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) throws NoSuchFieldException {
            Rect rectApplyBoundsDiff;
            Rect rect = (Rect) obj2;
            ViewGroup viewGroup = (ViewGroup) ((WeakReference) obj).get();
            if (viewGroup != null) {
                View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(viewGroup, this.this$0.getSharedElementId(), false);
                if (viewFindViewByIdUseCache != null) {
                    ViewOverlayManager.INSTANCE.captureBoundsInHost(viewFindViewByIdUseCache, viewGroup);
                    rectApplyBoundsDiff = ViewOverlayManagerKt.applyBoundsDiff(viewFindViewByIdUseCache, rect);
                } else {
                    rectApplyBoundsDiff = rect;
                }
                if (rectApplyBoundsDiff != null) {
                    return rectApplyBoundsDiff;
                }
            }
            return rect;
        }
    }

    public BoundShareTransitionProperty(ViewGroup viewGroup, int i, boolean z) {
        super(viewGroup, i, new Rect(), new Rect());
        this.isNestedBoundShare = z;
        this.targetValueHost = new Rect();
        this.targetValueTransferredHost = new Rect();
        this.getRectHost = new Rect();
        this.endRect = new Rect();
        this.rectLost = new RectLost(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ViewGroup) obj).isLaidOut()) {
                arrayList.add(obj);
            }
        }
        super.captureValues(arrayList);
        if (!this.isNestedBoundShare) {
            HashMap<WeakReference<ViewGroup>, Object> valuesOfDiffState = getValuesOfDiffState();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            valuesOfDiffState.replaceAll(anonymousClass2);
        }
        for (Map.Entry<WeakReference<ViewGroup>, Object> entry : getValuesOfDiffState().entrySet()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sb = new StringBuilder("BoundShareTransitionProperty-->");
                ShareTransitionProperty.Companion companion = ShareTransitionProperty.Companion;
                String strSimpleNameAndHash = companion.simpleNameAndHash(this);
                ViewGroup viewGroup = entry.getKey().get();
                String strSimpleNameAndHash2 = viewGroup != null ? companion.simpleNameAndHash(viewGroup) : null;
                Object value = entry.getValue();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[captureValues]", strSimpleNameAndHash, " for ", strSimpleNameAndHash2, " = ");
                sbM.append(value);
                sb.append(sbM.toString());
                Log.d("SystemUi--QuickSettings", sb.toString());
            }
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Rect getValue(View view) {
        Rect rect = new Rect();
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        return rect;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void initValue(ViewGroup viewGroup, View view, boolean z) throws NoSuchFieldException {
        this.endRect.set((Rect) getValue());
        super.initValue(viewGroup, view, z);
        this.targetValueHost.set((Rect) getValue());
        tryApplyBoundsDiff(viewGroup, this.targetValueHost);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public ShareTransitionProperty moveTo(ViewGroup viewGroup) throws NoSuchFieldException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "BoundShareTransitionProperty-->".concat("[moveTo]" + ShareTransitionProperty.Companion.simpleNameAndHash(this) + " from " + getTargetViewHost() + " to " + viewGroup));
        }
        if (Intrinsics.areEqual(viewGroup, getTargetViewHost())) {
            return this;
        }
        BoundShareTransitionProperty boundShareTransitionProperty = new BoundShareTransitionProperty(viewGroup, getSharedElementId(), false);
        boundShareTransitionProperty.getValuesOfDiffState().clear();
        boundShareTransitionProperty.getValuesOfDiffState().putAll(getValuesOfDiffState());
        this.rectLost.copyTo(boundShareTransitionProperty.rectLost);
        boundShareTransitionProperty.ensureSharedElementAndInit(getExpectedFromHost());
        BoundShareTransitionProperty$moveTo$$inlined$doOnPreDraw$1 boundShareTransitionProperty$moveTo$$inlined$doOnPreDraw$1 = new BoundShareTransitionProperty$moveTo$$inlined$doOnPreDraw$1();
        boundShareTransitionProperty$moveTo$$inlined$doOnPreDraw$1.this$0 = this;
        boundShareTransitionProperty$moveTo$$inlined$doOnPreDraw$1.$copied$inlined = boundShareTransitionProperty;
        boundShareTransitionProperty$moveTo$$inlined$doOnPreDraw$1.$newTargetViewHost$inlined = viewGroup;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(viewGroup, boundShareTransitionProperty$moveTo$$inlined$doOnPreDraw$1);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("[moveTo]", ShareTransitionProperty.Companion.simpleNameAndHash(this), " continue successfully", "BoundShareTransitionProperty-->", "SystemUi--QuickSettings");
        }
        return boundShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        Rect rectTryApplyBoundsDiff;
        super.onTransitionEnd(false);
        Rect rect = (Rect) getSavedValueWhenEnd();
        if (rect == null) {
            return;
        }
        if (!rect.isEmpty()) {
            ViewGroup targetViewHost = getTargetViewHost();
            if (targetViewHost != null && (rectTryApplyBoundsDiff = tryApplyBoundsDiff(targetViewHost, rect)) != null) {
                rect = rectTryApplyBoundsDiff;
            }
            setSavedValueWhenEnd(rect);
        }
        ViewGroup targetViewHost2 = getTargetViewHost();
        if (targetViewHost2 != null) {
            ShareTransitionProperty.Companion companion = ShareTransitionProperty.Companion;
            View viewFindViewByIdUseCache = companion.findViewByIdUseCache(targetViewHost2, getSharedElementId(), true);
            Object tag = targetViewHost2.getTag(getSharedElementId());
            WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
            if ((weakReference != null ? (View) weakReference.get() : null) == null && viewFindViewByIdUseCache != null) {
                ViewOverlayManagerKt.minusBoundsDiff(viewFindViewByIdUseCache, this.endRect);
            }
            if (viewFindViewByIdUseCache != null) {
                Rect rect2 = this.endRect;
                viewFindViewByIdUseCache.setLeftTopRightBottom(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "BoundShareTransitionProperty-->".concat("[onTransitionEnd]" + companion.simpleNameAndHash(this) + " reset to " + this.endRect));
            }
            companion.clearIdCache(targetViewHost2, getSharedElementId());
        }
        RectLost rectLost = this.rectLost;
        rectLost.left = 0.0f;
        rectLost.top = 0.0f;
        rectLost.right = 0.0f;
        rectLost.bottom = 0.0f;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "BoundShareTransitionProperty-->".concat("[onTransitionEnd]" + ShareTransitionProperty.Companion.simpleNameAndHash(this) + " savedValueWhenEnd=" + getSavedValueWhenEnd()));
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void setProgress(Rect rect, float f, float f2, Rect rect2) throws NoSuchFieldException {
        int iApply;
        int iApply2;
        int iApply3;
        int iApply4;
        int i;
        float f3;
        int i2;
        int iApply5;
        int iApply6;
        int i3;
        float f4;
        int i4;
        int iApply7;
        int iApply8;
        boolean z = false;
        boolean z2 = 0.0f <= f && f <= 1.0f;
        if (0.0f <= f2 && f2 <= 1.0f) {
            z = true;
        }
        if (z2 || z) {
            Rect rect3 = rect2;
            if (Intrinsics.areEqual(getInvalidValue(), rect3)) {
                ViewGroup targetViewHost = getTargetViewHost();
                if (targetViewHost != null) {
                    View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(targetViewHost, getSharedElementId(), true);
                    if (viewFindViewByIdUseCache != null) {
                        this.getRectHost.set(viewFindViewByIdUseCache.getLeft(), viewFindViewByIdUseCache.getTop(), viewFindViewByIdUseCache.getRight(), viewFindViewByIdUseCache.getBottom());
                    }
                    tryApplyBoundsDiff(targetViewHost, this.getRectHost);
                }
                rect3 = this.getRectHost;
            }
            ShareTransitionProperty.Companion companion = ShareTransitionProperty.Companion;
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "[setProgress]" + companion.simpleNameAndHash(this) + " [" + rect3 + "~" + rect + "], xProgress=" + f + ",yProgress=" + f2, null, 8);
            if (rect3.isEmpty() && rect.isEmpty()) {
                this.targetValueHost.setEmpty();
            } else if (rect3.equals(getDefValue())) {
                Rect rect4 = this.targetValueHost;
                if (z2) {
                    i3 = rect.left;
                    f4 = 0.0f;
                    this.rectLost.setLeft(0.0f);
                } else {
                    i3 = rect4.left;
                    f4 = 0.0f;
                }
                if (z) {
                    i4 = rect.top;
                    this.rectLost.setTop(f4);
                } else {
                    i4 = this.targetValueHost.top;
                }
                if (!z2) {
                    iApply7 = this.targetValueHost.right;
                } else if (0.0f == f) {
                    iApply7 = rect.right;
                    this.rectLost.setRight(f4);
                } else {
                    iApply7 = this.rectLost.apply((rect.width() * f) + rect.left, 3);
                }
                if (!z) {
                    iApply8 = this.targetValueHost.bottom;
                } else if (0.0f != f && 0.0f == f2) {
                    iApply8 = rect.bottom;
                    this.rectLost.setBottom(0.0f);
                } else {
                    iApply8 = this.rectLost.apply((rect.height() * f2) + rect.top, 4);
                }
                rect4.set(i3, i4, iApply7, iApply8);
            } else {
                boolean zAreEqual = Intrinsics.areEqual(rect, getDefValue());
                Rect rect5 = this.targetValueHost;
                if (zAreEqual) {
                    if (z2) {
                        i = rect3.left;
                        f3 = 0.0f;
                        this.rectLost.setLeft(0.0f);
                    } else {
                        i = rect5.left;
                        f3 = 0.0f;
                    }
                    if (z) {
                        i2 = rect3.top;
                        this.rectLost.setTop(f3);
                    } else {
                        i2 = this.targetValueHost.top;
                    }
                    if (!z2) {
                        iApply5 = this.targetValueHost.right;
                    } else if (0.0f == f) {
                        iApply5 = rect3.right;
                        this.rectLost.setRight(f3);
                    } else {
                        iApply5 = this.rectLost.apply(rect3.right - (rect3.width() * f), 3);
                    }
                    if (!z) {
                        iApply6 = this.targetValueHost.bottom;
                    } else if (0.0f != f && 0.0f == f2) {
                        iApply6 = rect3.bottom;
                        this.rectLost.setBottom(0.0f);
                    } else {
                        iApply6 = this.rectLost.apply(rect3.bottom - (rect3.height() * f2), 4);
                    }
                    rect5.set(i, i2, iApply5, iApply6);
                } else {
                    if (z2) {
                        iApply = this.rectLost.apply(((rect.left - r5) * f) + rect3.left, 1);
                    } else {
                        iApply = rect5.left;
                    }
                    if (z) {
                        iApply2 = this.rectLost.apply(((rect.top - r7) * f2) + rect3.top, 2);
                    } else {
                        iApply2 = this.targetValueHost.top;
                    }
                    if (z2) {
                        iApply3 = this.rectLost.apply(((rect.right - r9) * f) + rect3.right, 3);
                    } else {
                        iApply3 = this.targetValueHost.right;
                    }
                    if (z) {
                        iApply4 = this.rectLost.apply(((rect.bottom - r9) * f2) + rect3.bottom, 4);
                    } else {
                        iApply4 = this.targetValueHost.bottom;
                    }
                    rect5.set(iApply, iApply2, iApply3, iApply4);
                }
            }
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "[setProgress]" + companion.simpleNameAndHash(this) + " " + this.targetValueHost, null, 8);
            ViewGroup targetViewHost2 = getTargetViewHost();
            if (targetViewHost2 != null) {
                this.targetValueTransferredHost.set(this.targetValueHost);
                tryMinusBoundsDiff(targetViewHost2, this.targetValueTransferredHost);
            }
            setValue(this.targetValueTransferredHost);
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void setValue(View view, Rect rect) {
        view.setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final Rect tryApplyBoundsDiff(ViewGroup viewGroup, Rect rect) throws NoSuchFieldException {
        Rect rectApplyBoundsDiff;
        if (!this.isNestedBoundShare) {
            View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(viewGroup, getSharedElementId(), true);
            Object tag = viewGroup.getTag(getSharedElementId());
            WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
            if ((weakReference != null ? (View) weakReference.get() : null) != null && viewFindViewByIdUseCache != null && (rectApplyBoundsDiff = ViewOverlayManagerKt.applyBoundsDiff(viewFindViewByIdUseCache, rect)) != null) {
                return rectApplyBoundsDiff;
            }
        }
        return rect;
    }

    public final Rect tryMinusBoundsDiff(ViewGroup viewGroup, Rect rect) throws NoSuchFieldException {
        Rect rectMinusBoundsDiff;
        if (!this.isNestedBoundShare) {
            View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(viewGroup, getSharedElementId(), true);
            Object tag = viewGroup.getTag(getSharedElementId());
            WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
            if ((weakReference != null ? (View) weakReference.get() : null) != null && viewFindViewByIdUseCache != null && (rectMinusBoundsDiff = ViewOverlayManagerKt.minusBoundsDiff(viewFindViewByIdUseCache, rect)) != null) {
                return rectMinusBoundsDiff;
            }
        }
        return rect;
    }
}
