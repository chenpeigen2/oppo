package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.flashlight.effect.FlashlightEffectAnchorHelper;
import com.oplus.systemui.qs.detail.flashlight.FlashlightSwipeGeometryHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusFlashlightFullEffectView extends View {
    private static final String ANIM_HORIZONTAL = "horizontal";
    private static final String ANIM_VERTICAL = "vertical";
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusFlashlightFullEffectView";
    private static final String U_CORNER_RADIUS = "uCorner";
    private static final String U_CORNER_WEIGHT = "uWeight";
    private static final String U_DENSITY = "u_density";
    private static final String U_FLASH_ENABLE = "uFlashEnable";
    private static final String U_FLASH_POS = "uFlashPos";
    private OplusFlashlightDashedArcView dashedArcView;
    private COENeedShadowDrawable effectDrawable;
    public float factor;
    private final View.OnLayoutChangeListener iconAnchorLayoutListener;
    private View iconAnchorView;
    public float uFlashPosY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CoeEffectBackgroundDrawable extends DrawableWrapper {
        public CoeEffectBackgroundDrawable(Drawable drawable) {
            super(drawable);
        }

        @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            canvas.drawColor(0);
            Drawable drawable = getDrawable();
            if (drawable != null) {
                drawable.setBounds(getBounds());
            }
            super.draw(canvas);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.flashlight.OplusFlashlightFullEffectView$setIconAnchorView$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusFlashlightFullEffectView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusFlashlightFullEffectView oplusFlashlightFullEffectView = this.this$0;
            Companion companion = OplusFlashlightFullEffectView.Companion;
            oplusFlashlightFullEffectView.updateEffectAndArcPosition();
        }
    }

    public OplusFlashlightFullEffectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        OplusFlashlightFullEffectView$iconAnchorLayoutListener$1 oplusFlashlightFullEffectView$iconAnchorLayoutListener$1 = new OplusFlashlightFullEffectView$iconAnchorLayoutListener$1();
        oplusFlashlightFullEffectView$iconAnchorLayoutListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.iconAnchorLayoutListener = oplusFlashlightFullEffectView$iconAnchorLayoutListener$1;
    }

    public final void bindDashedArcView(OplusFlashlightDashedArcView oplusFlashlightDashedArcView) {
        this.dashedArcView = oplusFlashlightDashedArcView;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
        FlashlightAssetCache.INSTANCE.getClass();
        FlashlightAssetCache.scheduleAutoClear();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 > 0) {
            if (i2 == i4 && i == i3) {
                return;
            }
            updateEffectAndArcPosition();
        }
    }

    public final void release() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            COENeedShadowDrawable cOENeedShadowDrawable = this.effectDrawable;
            Log.d("SystemUi--QuickSettings", "OplusFlashlightFullEffectView-->".concat("release " + (cOENeedShadowDrawable != null ? cOENeedShadowDrawable.getRunningStatus() : null)));
        }
        setIconAnchorView(null);
        COENeedShadowDrawable cOENeedShadowDrawable2 = this.effectDrawable;
        if (cOENeedShadowDrawable2 != null) {
            cOENeedShadowDrawable2.unbind();
        }
        setBackground(null);
    }

    public final void setIconAnchorView(View view) {
        View view2 = this.iconAnchorView;
        if (view2 != null) {
            view2.removeOnLayoutChangeListener(this.iconAnchorLayoutListener);
        }
        this.iconAnchorView = view;
        if (view != null) {
            view.addOnLayoutChangeListener(this.iconAnchorLayoutListener);
        }
        if (view != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            post(anonymousClass1);
        }
    }

    public final void start() {
        FlashlightAssetCache flashlightAssetCache = FlashlightAssetCache.INSTANCE;
        flashlightAssetCache.getClass();
        FlashlightAssetCache.cancelAutoClear();
        COENeedShadowDrawable fullEffectDrawable = flashlightAssetCache.getFullEffectDrawable(getContext());
        this.effectDrawable = fullEffectDrawable;
        fullEffectDrawable.getPaint().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        fullEffectDrawable.bind(this);
        setBackground(new CoeEffectBackgroundDrawable(fullEffectDrawable));
        updateEffectAndArcPosition();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusFlashlightFullEffectView-->".concat("start " + fullEffectDrawable.getRunningStatus()));
        }
    }

    public final void updateEffectAndArcPosition() {
        if (getHeight() <= 0) {
            return;
        }
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_flashlight_card_height);
        FlashlightSwipeGeometryHelper.Companion companion = FlashlightSwipeGeometryHelper.Companion;
        this.factor = companion.computeCoeScaleFactor(getContext(), getHeight(), dimensionPixelSize, getResources().getDisplayMetrics().density);
        updateParameter(U_DENSITY, Float.valueOf(companion.computeUDensity(getContext(), getResources().getDisplayMetrics().density, getHeight(), dimensionPixelSize)));
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(getContext(), getContext().getResources().getDimensionPixelSize(R.dimen.qs_detail_bg_corner_radius));
        if (roundParams != null) {
            updateParameter(U_CORNER_RADIUS, Float.valueOf(roundParams.getRadius()));
            updateParameter(U_CORNER_WEIGHT, Float.valueOf(roundParams.getWeight()));
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("applyCorner Smooth radius = ", roundParams.getRadius(), ", weight = ", roundParams.getWeight(), "OplusFlashlightFullEffectView-->"));
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(getHeight(), "OplusFlashlightFullEffectView-->", "SystemUi--QuickSettings", MonoSpline$$ExternalSyntheticOutline0.m("density = ", getResources().getDisplayMetrics().density, ", factor = ", this.factor, ", height ="));
        }
        this.uFlashPosY = FlashlightEffectAnchorHelper.INSTANCE.computeUFlashPosY(this.iconAnchorView, this);
        updateParameter(U_FLASH_POS, Float.valueOf(0.0f), Float.valueOf(this.uFlashPosY));
        OplusFlashlightDashedArcView oplusFlashlightDashedArcView = this.dashedArcView;
        if (oplusFlashlightDashedArcView == null) {
            return;
        }
        FlashlightArcGeometryHelper.INSTANCE.applyToDashedArcView(oplusFlashlightDashedArcView, getWidth(), getHeight(), getResources().getDisplayMetrics().density, getResources().getDimensionPixelSize(R.dimen.qs_flashlight_card_height), 0.0f, this.uFlashPosY);
    }

    public final void updateEffectProgress(float f, float f2) {
        COENeedShadowDrawable cOENeedShadowDrawable = this.effectDrawable;
        if (cOENeedShadowDrawable != null) {
            cOENeedShadowDrawable.seekAnimTo(ANIM_HORIZONTAL, f);
        }
        COENeedShadowDrawable cOENeedShadowDrawable2 = this.effectDrawable;
        if (cOENeedShadowDrawable2 != null) {
            cOENeedShadowDrawable2.seekAnimTo(ANIM_VERTICAL, f2);
        }
    }

    public final void updateParameter(String str, Object... objArr) {
        COENeedShadowDrawable cOENeedShadowDrawable = this.effectDrawable;
        if (cOENeedShadowDrawable != null) {
            cOENeedShadowDrawable.updateParameter(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public OplusFlashlightFullEffectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ OplusFlashlightFullEffectView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public OplusFlashlightFullEffectView(Context context) {
        this(context, null, 0, 6, null);
    }
}
