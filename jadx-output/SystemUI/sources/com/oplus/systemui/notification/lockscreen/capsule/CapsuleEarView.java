package com.oplus.systemui.notification.lockscreen.capsule;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.util.kotlin.UtilsKt;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleEarView;
import com.oplus.systemui.notification.lockscreen.capsule.utils.CapsuleBlurHelper;
import com.oplus.systemui.notification.lockscreen.capsule.utils.CapsuleScrimAlphaHelper;
import com.oplus.systemui.notification.lockscreen.capsule.utils.ResourceUtils;
import com.oplus.systemui.notification.lockscreen.config.CapsuleConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CapsuleEarView extends AppCompatImageView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CapsuleEarView";
    private final Paint clearPaint;
    private final Paint defaultBgPaint;
    private Rect drawBound;
    private final Matrix drawableMatrix;
    private Rect earConfigBound;
    private Path earPath;
    private Path inversePath;
    public final boolean isLeftEar;
    private MaterialColorManager.MaterialColorChangeCallback materialColorChangeCallback;
    private final Lazy materialColorManager$delegate;
    private final Lazy oplusPanoramicAodRepository$delegate;
    private final Lazy originContext$delegate;
    private final Paint scrimPaint;
    private String vectorPathData;
    public final ViewBlurManager viewBlurManager;
    private ViewBlurProxy viewBlurProxy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public CapsuleEarView(Context context, AttributeSet attributeSet, boolean z) {
        super(context, attributeSet);
        this.isLeftEar = z;
        ViewBlurManager viewBlurManager = (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
        this.viewBlurManager = viewBlurManager;
        final int i = 0;
        this.materialColorManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.lockscreen.capsule.CapsuleEarView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        CapsuleEarView.Companion companion = CapsuleEarView.Companion;
                        return (MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class);
                    case 1:
                        CapsuleEarView.Companion companion2 = CapsuleEarView.Companion;
                        return (OplusPanoramicAodRepository) DependencyEx.sDependency.getDependency(OplusPanoramicAodRepository.class);
                    default:
                        CapsuleEarView.Companion companion3 = CapsuleEarView.Companion;
                        return (Context) DependencyEx.sDependency.getDependency(Context.class);
                }
            }
        });
        final int i2 = 1;
        this.oplusPanoramicAodRepository$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.lockscreen.capsule.CapsuleEarView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        CapsuleEarView.Companion companion = CapsuleEarView.Companion;
                        return (MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class);
                    case 1:
                        CapsuleEarView.Companion companion2 = CapsuleEarView.Companion;
                        return (OplusPanoramicAodRepository) DependencyEx.sDependency.getDependency(OplusPanoramicAodRepository.class);
                    default:
                        CapsuleEarView.Companion companion3 = CapsuleEarView.Companion;
                        return (Context) DependencyEx.sDependency.getDependency(Context.class);
                }
            }
        });
        final int i3 = 2;
        this.originContext$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.lockscreen.capsule.CapsuleEarView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        CapsuleEarView.Companion companion = CapsuleEarView.Companion;
                        return (MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class);
                    case 1:
                        CapsuleEarView.Companion companion2 = CapsuleEarView.Companion;
                        return (OplusPanoramicAodRepository) DependencyEx.sDependency.getDependency(OplusPanoramicAodRepository.class);
                    default:
                        CapsuleEarView.Companion companion3 = CapsuleEarView.Companion;
                        return (Context) DependencyEx.sDependency.getDependency(Context.class);
                }
            }
        });
        CapsuleConfig capsuleConfig = CapsuleConfig.INSTANCE;
        this.earConfigBound = new Rect(0, 0, capsuleConfig.getEarWidth(), capsuleConfig.getItemHeight());
        this.drawBound = new Rect(0, 0, capsuleConfig.getEarWidth(), capsuleConfig.getItemHeight());
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.clearPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-16777216);
        paint2.setStyle(style);
        paint2.setAlpha(0);
        this.scrimPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(getOriginContext().getColor(R.color.notification_material_background_color_compass));
        paint3.setStyle(style);
        this.defaultBgPaint = paint3;
        this.drawableMatrix = new Matrix();
        ViewBlurProxy viewBlurProxyRequireBlurProxyForView$default = ViewBlurManager.requireBlurProxyForView$default(viewBlurManager, this, ViewBlurManager.CardType.CAPSULE_EAR, 0.0f, null, 8);
        viewBlurProxyRequireBlurProxyForView$default.getBlurConfig().setRadiusWeight(null);
        viewBlurProxyRequireBlurProxyForView$default.getBlurConfig().setCornerRadius(capsuleConfig.getDefaultRadius());
        viewBlurProxyRequireBlurProxyForView$default.setBlurType(ScrimUtil.isMiddleOrHighAnimLevel(getContext(), false) ? ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE : ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE);
        this.viewBlurProxy = viewBlurProxyRequireBlurProxyForView$default;
        viewBlurProxyRequireBlurProxyForView$default.applyBlurConfig();
        this.vectorPathData = ResourceUtils.Companion.getVectorDrawablePathData(z ? R.drawable.oplus_capsule_indicator_left : R.drawable.oplus_capsule_indicator_right, context);
        paint3.setColor(getBackgroundColor(getOriginContext()));
    }

    public static final void access$updateBackgroundDrawableTint(CapsuleEarView capsuleEarView) {
        capsuleEarView.defaultBgPaint.setColor(capsuleEarView.getBackgroundColor(capsuleEarView.getOriginContext()));
        capsuleEarView.invalidate();
    }

    private final MaterialColorManager getMaterialColorManager() {
        return (MaterialColorManager) this.materialColorManager$delegate.getValue();
    }

    private final OplusPanoramicAodRepository getOplusPanoramicAodRepository() {
        return (OplusPanoramicAodRepository) this.oplusPanoramicAodRepository$delegate.getValue();
    }

    private final Context getOriginContext() {
        return (Context) this.originContext$delegate.getValue();
    }

    public final int getBackgroundColor(Context context) {
        return getMaterialColorManager().getCurrentCapsuleMaterialColor() != 0 ? getMaterialColorManager().getCurrentCapsuleMaterialColor() : context.getColor(R.color.notification_material_background_color_compass);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final boolean isInTouchArea(float f, float f2) {
        float px = UtilsKt.toPx(8, getContext());
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        Pair pair = TuplesKt.to(Integer.valueOf(getWidth() + i), Integer.valueOf(getHeight() + i2));
        return f >= ((float) i) - px && f <= ((float) ((Number) pair.component1()).intValue()) + px && f2 >= ((float) i2) - px && f2 <= ((float) ((Number) pair.component2()).intValue()) + px;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        if (!ScrimUtil.isMiddleOrHighAnimLevel(getContext(), false)) {
            if (this.materialColorChangeCallback == null) {
                CapsuleEarView$registerMaterialColorChangeCallback$1 capsuleEarView$registerMaterialColorChangeCallback$1 = new CapsuleEarView$registerMaterialColorChangeCallback$1();
                capsuleEarView$registerMaterialColorChangeCallback$1.this$0 = this;
                VarHandle.storeStoreFence();
                this.materialColorChangeCallback = capsuleEarView$registerMaterialColorChangeCallback$1;
            }
            MaterialColorManager.MaterialColorChangeCallback materialColorChangeCallback = this.materialColorChangeCallback;
            if (materialColorChangeCallback != null) {
                getMaterialColorManager().addMaterialColorCallback(materialColorChangeCallback);
            }
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "registerMaterialColorChangeCallback: register", null, 8);
        }
        super.onAttachedToWindow();
        reloadResource();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.viewBlurManager.releaseBlurProxyForView(this, true, "capsule ear remove");
        MaterialColorManager.MaterialColorChangeCallback materialColorChangeCallback = this.materialColorChangeCallback;
        if (materialColorChangeCallback != null) {
            getMaterialColorManager().removeMaterialColorCallback(materialColorChangeCallback);
        }
        this.materialColorChangeCallback = null;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "unRegisterMaterialColorChangeCallback: unRegister", null, 8);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        ViewBlurProxy viewBlurProxy;
        if (this.earPath == null) {
            updatePathTransform(this.vectorPathData);
            if (this.earPath == null) {
                super.onDraw(canvas);
                return;
            }
        }
        Path path = this.inversePath;
        if (path == null) {
            super.onDraw(canvas);
            return;
        }
        Drawable blurDrawable = null;
        if (CapsuleBlurHelper.INSTANCE.userNormalDrawable(getContext())) {
            ViewBlurProxy viewBlurProxy2 = this.viewBlurProxy;
            ViewBlurProxy.BlurType blurType = viewBlurProxy2 != null ? viewBlurProxy2.getBlurType() : null;
            ViewBlurProxy.BlurType.BlurTypeNon blurTypeNon = ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE;
            if (!Intrinsics.areEqual(blurType, blurTypeNon) && (viewBlurProxy = this.viewBlurProxy) != null) {
                viewBlurProxy.setBlurType(blurTypeNon);
            }
        }
        int iSaveLayer = canvas.saveLayer(new RectF(this.drawBound), null);
        ViewBlurProxy viewBlurProxy3 = this.viewBlurProxy;
        if (viewBlurProxy3 != null) {
            ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
            blurDrawable = viewBlurProxy3.getBlurDrawable(null);
        }
        Path path2 = this.earPath;
        if (blurDrawable != null) {
            if (path2 != null) {
                canvas.clipPath(path2);
            }
            blurDrawable.setBounds(this.drawBound);
            blurDrawable.draw(canvas);
        } else if (path2 != null) {
            canvas.drawPath(path2, this.defaultBgPaint);
        } else {
            super.onDraw(canvas);
        }
        Path path3 = this.earPath;
        if (path3 != null) {
            canvas.drawPath(path3, this.scrimPaint);
        }
        if (blurDrawable != null) {
            canvas.drawPath(path, this.clearPaint);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy != null) {
            viewBlurProxy.onVisibilityAggregated(z);
        }
    }

    public final void reloadResource() {
        CapsuleConfig capsuleConfig = CapsuleConfig.INSTANCE;
        this.earConfigBound = new Rect(0, 0, capsuleConfig.getEarWidth(), capsuleConfig.getItemHeight());
        this.drawBound = new Rect(0, 0, capsuleConfig.getEarWidth(), capsuleConfig.getItemHeight());
        this.defaultBgPaint.setColor(getBackgroundColor(getOriginContext()));
        updatePathTransform(this.vectorPathData);
    }

    public final void setScrimAlpha(float f) {
        int iComputeScrimAlphaBase = (int) (CapsuleScrimAlphaHelper.INSTANCE.computeScrimAlphaBase(CapsuleScrimAlphaHelper.ScrimAlphaType.EAR, f) * f);
        if (iComputeScrimAlphaBase != this.scrimPaint.getAlpha()) {
            this.scrimPaint.setAlpha(iComputeScrimAlphaBase);
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePathTransform(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.capsule.CapsuleEarView.updatePathTransform(java.lang.String):void");
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        ViewBlurProxy viewBlurProxy;
        return super.verifyDrawable(drawable) || ((viewBlurProxy = this.viewBlurProxy) != null && viewBlurProxy.verifyDrawable(drawable));
    }

    public CapsuleEarView(Context context, AttributeSet attributeSet) {
        this(4, context, attributeSet, false);
    }

    public /* synthetic */ CapsuleEarView(int i, Context context, AttributeSet attributeSet, boolean z) {
        this(context, (i & 2) != 0 ? null : attributeSet, (i & 4) != 0 ? false : z);
    }

    public CapsuleEarView(Context context) {
        this(6, context, null, false);
    }
}
