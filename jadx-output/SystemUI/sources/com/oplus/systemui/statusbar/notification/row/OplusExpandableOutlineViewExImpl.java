package com.oplus.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.collection.ArrayMap;
import com.android.systemui.R;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.row.ExpandableOutlineView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx;
import com.android.systemui.statusbar.notification.row.OplusExpandableViewEx;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.oplus.systemui.notification.base.radius.OrginPath;
import com.oplus.systemui.notification.base.radius.SmoothRoundEx;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.collection.ArrayMapExtKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusExpandableOutlineViewExImpl extends OplusExpandableViewExImpl implements OplusExpandableOutlineViewEx {
    private final Context context;
    private final Path extButtonClipPath;
    private final float[] extButtonClipRadii;
    public boolean isSkipClipForCapture;

    public OplusExpandableOutlineViewExImpl(Context context) {
        super(context);
        this.context = context;
        this.extButtonClipPath = new Path();
        this.extButtonClipRadii = new float[8];
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    public /* bridge */ /* synthetic */ void bind(View view) {
        super.bind(view);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    public Path getExtButtonClipPath(View view) {
        ExpandableOutlineView expandableOutlineView;
        int clipWidth;
        int iMax;
        int iMin;
        int iMax2;
        if (view.getId() != R.id.notification_ext_button) {
            return null;
        }
        if ((!ScrimUtil.isBPAnimLevel(false) && !ScrimUtil.isBAnimLevel(false)) || (expandableOutlineView = (ExpandableOutlineView) getView()) == null) {
            return null;
        }
        float maxRadius = expandableOutlineView.mAlwaysRoundBothCorners ? expandableOutlineView.getMaxRadius() : expandableOutlineView.getTopCornerRadius();
        float maxRadius2 = expandableOutlineView.mAlwaysRoundBothCorners ? expandableOutlineView.getMaxRadius() : expandableOutlineView.getBottomCornerRadius();
        if (expandableOutlineView.mHasCustomOutline) {
            Rect outlineRect = expandableOutlineView.getOutlineRect();
            clipWidth = outlineRect.left;
            iMax = outlineRect.top;
            iMin = outlineRect.right;
            iMax2 = outlineRect.bottom;
        } else {
            int outlineTranslation = expandableOutlineView.getOutlineTranslation();
            int extraWidthForClipping = (int) (expandableOutlineView.getExtraWidthForClipping() / 2.0f);
            clipWidth = ((getClipWidth() / 2) + Math.max(outlineTranslation, 0)) - extraWidthForClipping;
            iMax = Math.max(expandableOutlineView.getClipTopAmount(), expandableOutlineView.getTopOverlap());
            iMin = (Math.min(outlineTranslation, 0) + (expandableOutlineView.getWidth() + extraWidthForClipping)) - (getClipWidth() / 2);
            iMax2 = Math.max(expandableOutlineView.getMinimumHeightForClipping(), Math.max((expandableOutlineView.getActualHeight() - expandableOutlineView.getClipBottomAmount()) - getActualClipHeight(), (int) (iMax + maxRadius)));
        }
        if (iMax2 - iMax <= 0 || iMin - clipWidth <= 0) {
            return null;
        }
        float[] fArr = this.extButtonClipRadii;
        fArr[0] = maxRadius;
        fArr[1] = maxRadius;
        fArr[2] = maxRadius;
        fArr[3] = maxRadius;
        fArr[4] = maxRadius2;
        fArr[5] = maxRadius2;
        fArr[6] = maxRadius2;
        fArr[7] = maxRadius2;
        this.extButtonClipPath.reset();
        new OrginPath(this.extButtonClipPath).addSmoothRoundRect(new RectF(clipWidth, iMax, iMin, iMax2), this.extButtonClipRadii, Path.Direction.CW, SmoothRoundEx.INSTANCE.getDefaultWeight());
        return this.extButtonClipPath;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public /* bridge */ /* synthetic */ NotificationBackgroundView getNotificationBackgroundView() {
        return super.getNotificationBackgroundView();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    public void getRoundedRectPath(int i, int i2, int i3, int i4, float[] fArr, Path path, boolean z) {
        if (!z) {
            super.getRoundedRectPath(i, i2, i3, i4, fArr, path, z);
            return;
        }
        SmoothRoundExKt.addSmoothRoundRect$default(path, new RectF(i, i2, i3, i4), fArr[0], fArr[4], z, 24);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00f5 A[PHI: r0
  0x00f5: PHI (r0v7 int) = (r0v6 int), (r0v6 int), (r0v6 int), (r0v6 int), (r0v6 int), (r0v6 int), (r0v9 int) binds: [B:21:0x009c, B:23:0x00a0, B:25:0x00aa, B:28:0x00b1, B:31:0x00ba, B:41:0x00cf, B:50:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplus.systemui.notification.material.NotificationSpotLightDelegate.ClipSpec getSpotLightClipSpec(com.android.systemui.statusbar.notification.row.ExpandableOutlineView r12) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl.getSpotLightClipSpec(com.android.systemui.statusbar.notification.row.ExpandableOutlineView):com.oplus.systemui.notification.material.NotificationSpotLightDelegate$ClipSpec");
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    public boolean noChangeClipPath(View view, ExpandableOutlineView expandableOutlineView) {
        OplusExpandableViewEx oplusExpandableViewEx;
        if (!this.isSkipClipForCapture) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isExpRegion() && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState && !ScrimUtil.isBPAnimLevel(false) && !ScrimUtil.isBAnimLevel(false)) {
                ScrimControllerEx.Companion.getClass();
                if (!ScrimControllerEx.isThirdTheme) {
                    ExpandableOutlineView expandableOutlineView2 = (ExpandableOutlineView) getView();
                    boolean zIsLayoutRtl = expandableOutlineView2 != null ? expandableOutlineView2.isLayoutRtl() : false;
                    ExpandableOutlineView expandableOutlineView3 = (ExpandableOutlineView) getView();
                    if (!Intrinsics.areEqual((expandableOutlineView3 == null || (oplusExpandableViewEx = expandableOutlineView3.mExpandableViewEx) == null) ? null : Float.valueOf(oplusExpandableViewEx.getImmersiveProgress()), 1.0f)) {
                        ExpandableOutlineView expandableOutlineView4 = (ExpandableOutlineView) getView();
                        float translation = expandableOutlineView4 != null ? expandableOutlineView4.getTranslation() : 0.0f;
                        if ((translation < 0.0f || zIsLayoutRtl) && ((translation > 0.0f || !zIsLayoutRtl) && !(view instanceof NotificationContentView) && !(view instanceof NotificationChildrenContainer) && view.getId() != R.id.notification_ext_button)) {
                            boolean z = expandableOutlineView instanceof OplusCustomRow;
                            if (z) {
                                OplusCustomRow.Companion companion = OplusCustomRow.Companion;
                                CustomRowEntry entry = ((OplusCustomRow) expandableOutlineView).getEntry();
                                if (!companion.isOplusMediaCustomRow(entry != null ? entry.getServiceId() : null)) {
                                }
                            }
                            if (!z || (view instanceof NotificationBackgroundView)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    public boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        ExpandableOutlineView expandableOutlineView = (ExpandableOutlineView) getView();
        if (expandableOutlineView != null) {
            ArrayMap bottomRoundnessMap = expandableOutlineView.getRoundableState().getBottomRoundnessMap();
            Float f2 = (Float) ArrayMapExtKt.maxOrNull(bottomRoundnessMap);
            float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
            if (f == 0.0f) {
                bottomRoundnessMap.remove(sourceType);
            } else {
                bottomRoundnessMap.put(sourceType, Float.valueOf(f));
            }
            Float f3 = (Float) ArrayMapExtKt.maxOrNull(bottomRoundnessMap);
            float fFloatValue2 = f3 != null ? f3.floatValue() : 0.0f;
            OplusExpandableOutlineViewEx.Companion companion = OplusExpandableOutlineViewEx.Companion;
            if (!Intrinsics.areEqual(sourceType, companion.getForceUpdateSource())) {
                f = fFloatValue2;
            }
            boolean zAreEqual = Intrinsics.areEqual(sourceType, companion.getForceUpdateSource());
            if (fFloatValue != f || zAreEqual) {
                expandableOutlineView.getRoundableState().setBottomRoundness(f, (expandableOutlineView.getRoundableState().isBottomAnimating() && (Math.abs(f - fFloatValue) > 0.5f ? 1 : (Math.abs(f - fFloatValue) == 0.5f ? 0 : -1)) > 0) || z);
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    public boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        ExpandableOutlineView expandableOutlineView = (ExpandableOutlineView) getView();
        if (expandableOutlineView != null) {
            ArrayMap topRoundnessMap = expandableOutlineView.getRoundableState().getTopRoundnessMap();
            Float f2 = (Float) ArrayMapExtKt.maxOrNull(topRoundnessMap);
            float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
            if (f == 0.0f) {
                topRoundnessMap.remove(sourceType);
            } else {
                topRoundnessMap.put(sourceType, Float.valueOf(f));
            }
            Float f3 = (Float) ArrayMapExtKt.maxOrNull(topRoundnessMap);
            float fFloatValue2 = f3 != null ? f3.floatValue() : 0.0f;
            OplusExpandableOutlineViewEx.Companion companion = OplusExpandableOutlineViewEx.Companion;
            if (!Intrinsics.areEqual(sourceType, companion.getForceUpdateSource())) {
                f = fFloatValue2;
            }
            boolean zAreEqual = Intrinsics.areEqual(sourceType, companion.getForceUpdateSource());
            if (fFloatValue != f || zAreEqual) {
                expandableOutlineView.getRoundableState().setTopRoundness(f, (expandableOutlineView.getRoundableState().isTopAnimating() && (Math.abs(f - fFloatValue) > 0.5f ? 1 : (Math.abs(f - fFloatValue) == 0.5f ? 0 : -1)) > 0) || z);
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    public void setSkipClipForCapture(boolean z) {
        this.isSkipClipForCapture = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    public boolean shouldClipBackgroundView(View view) {
        return view instanceof NotificationBackgroundView;
    }
}
