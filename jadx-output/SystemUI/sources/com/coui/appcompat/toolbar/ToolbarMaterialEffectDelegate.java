package com.coui.appcompat.toolbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.android.systemui.R;
import com.coui.appcompat.COUIEffectVersionUtil;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.COUIMaterialEffect;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.COUIMaterialStrokeEffect;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUIViewTouchAnimator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.DrawableStateManager;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.COUIAppBarLayout;
import com.oplus.view.material.OplusMaterialCornerParams;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ToolbarMaterialEffectDelegate implements OnMaterialStateChangeListener {
    private static final int BLUR_WINDOW_CORNER_TYPE = 2;
    private static final float BLUR_WINDOW_LINE_ALPHA = 1.0f;
    private static final float BLUR_WINDOW_LINE_ANGLE = 1.0f;
    private static final float BLUR_WINDOW_LINE_WIDTH_DP = 3.0f;
    private static final float BLUR_WINDOW_SHADOW_FADE_IN_DARK = 0.0f;
    private static final float BLUR_WINDOW_SHADOW_FADE_IN_LIGHT = 1.0f;
    private static final float BLUR_WINDOW_SHADOW_FADE_OUT_DARK = 0.5f;
    private static final float BLUR_WINDOW_SHADOW_FADE_OUT_LIGHT = 1.0f;
    private static final float BLUR_WINDOW_SHADOW_FADE_SCALE = 1.0f;
    private static final int BLUR_WINDOW_VIEW_BG_COLOR_DARK = -13421773;
    private static final int BLUR_WINDOW_VIEW_BG_COLOR_IMMERSIVE = 654311423;
    private static final int BLUR_WINDOW_VIEW_BG_COLOR_LIGHT = -986896;
    private static final float BLUR_WINDOW_WEIGHT = 2.0f;
    private static final float COLOR_ALPHA_MAX_F = 255.0f;
    private static final int COLOR_ARGB_OPAQUE = 255;
    private static final int COLOR_CHANNEL_MAX = 255;
    private static final int COLOR_CHANNEL_MIN = 0;
    private static final float CORNER_RADIUS_DIVISOR = 2.0f;
    private static final float CORNER_RADIUS_WEIGHT = 2.0f;
    private static final String LOG_TAG_BLUR_WINDOW = "BlurWindow";
    private static final float MASK_MIN_PROGRESS_TOUCH_ENTER = 0.0f;
    private static final int MATERIAL_EFFECT_FOLLOW_SYSTEM = 0;
    private static final int MATERIAL_EFFECT_FORCE_DISABLE = -1;
    private static final int MATERIAL_EFFECT_FORCE_ENABLE = 1;
    public static final int NO_CUSTOM_NON_BLUR_FALLBACK_COLOR = 0;
    private static final int PANEL_FALLBACK_OVERLAY_COLOR_DARK = 872415231;
    private static final int PANEL_FALLBACK_OVERLAY_COLOR_LIGHT = 436207616;
    private static final ViewOutlineProvider PILL_OUTLINE_PROVIDER = new ViewOutlineProvider() { // from class: com.coui.appcompat.toolbar.ToolbarMaterialEffectDelegate.1
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getHeight() / 2.0f);
        }
    };
    private static final int SHADOW_CLIP_EXPAND = 120;
    private static final String TAG = "MaterialEffectDelegate";
    private View.OnAttachStateChangeListener mAttachStateListener;
    private boolean mBlurAllowed;
    private COUIShadowEdgeDrawable mBlurWindowShadowEdge;
    private ViewCategory mCategory;
    private boolean mCausticShadowAllowed;
    private OplusMaterialCornerParams mCornerParams;
    private COUIMaterialBlurEffect.BaseBlurEffectParams mCustomBlurParams;
    private View.OnTouchListener mExternalTouchListener;
    private View.OnLayoutChangeListener mLayoutChangeListener;
    private boolean mLowAnim;
    private COUIMaskEffectDrawable mMaskEffectDrawable;
    private COUISpotLightEffectDrawable mSpotLight;
    private boolean mSpotLightAllowed;
    private COUIStateEffectDrawable mStateEffectBackground;
    private boolean mStrokeAllowed;
    private COUIViewTouchAnimator mTouchAnimator;
    private View mView;
    private final RectF mItemRect = new RectF();
    private boolean mEnabled = true;
    private boolean mBlurOn = true;
    private boolean mStrokeOn = true;
    private boolean mSpotLightOn = true;
    private boolean mCausticShadowOn = true;
    private boolean mPressAnimOn = true;
    private int mCustomNonBlurFallbackColor = 0;
    private int mMaterialType = 0;
    private boolean mIsDrawableMaterialEffect = false;
    private int mUseMaterialEffectAttr = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class BlendModeColorDrawable extends Drawable {
        private final Paint mPaint;

        public BlendModeColorDrawable(int i, BlendMode blendMode) {
            Paint paint = new Paint(1);
            this.mPaint = paint;
            paint.setColor(i);
            paint.setBlendMode(blendMode);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            canvas.drawRect(getBounds(), this.mPaint);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.mPaint.setAlpha(i);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.mPaint.setColorFilter(colorFilter);
            invalidateSelf();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum ViewCategory {
        MENU_ITEM(false),
        MENU_OVERFLOW_BUTTON(true),
        TOOLBAR_BUTTON(true);

        final boolean mUseOverlay;

        ViewCategory(boolean z) {
            this.mUseOverlay = z;
        }
    }

    private ToolbarMaterialEffectDelegate() {
    }

    private void addCallbackForMenuItem(COUIViewTouchAnimator cOUIViewTouchAnimator) {
        ToolbarMaterialEffectDelegate$$ExternalSyntheticLambda0 toolbarMaterialEffectDelegate$$ExternalSyntheticLambda0 = new ToolbarMaterialEffectDelegate$$ExternalSyntheticLambda0();
        toolbarMaterialEffectDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUIViewTouchAnimator.addOnAnimationUpdateCallback(toolbarMaterialEffectDelegate$$ExternalSyntheticLambda0);
    }

    private void applyBlurEffect() {
        if (this.mView == null) {
            return;
        }
        applyStateEffectBackground(true);
        COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams = this.mCustomBlurParams;
        View view = this.mView;
        if (baseBlurEffectParams != null) {
            COUIMaterialEffect.setViewBlurEffect(view, baseBlurEffectParams);
        } else {
            COUIMaterialEffect.setViewBlurEffect(view, ToolbarMaterialEffectResolver.getBlurEffectType(this.mMaterialType));
        }
    }

    private void applyBlurWindowBackground() {
        View view = this.mView;
        if (view != null) {
            Context context = view.getContext();
            boolean zIsCOUIDarkThemeOrNightMode = COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context);
            if (this.mBlurWindowShadowEdge == null) {
                this.mBlurWindowShadowEdge = new COUIShadowEdgeDrawable();
            }
            COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeParamsByType = COUIMaterialEffect.getStrokeParamsByType(context, ToolbarMaterialEffectResolver.getCircleStrokeEffectTypeInWindow(this.mMaterialType));
            View view2 = this.mView;
            if ((view2 instanceof COUIActionMenuItemView) && ((COUIActionMenuItemView) view2).isTextMenuItem()) {
                strokeParamsByType = COUIMaterialEffect.getStrokeParamsByType(context, ToolbarMaterialEffectResolver.getCapsuleStrokeEffectTypeInWindow(this.mMaterialType));
            }
            COUIShadowEdgeDrawable weight = this.mBlurWindowShadowEdge.setEdgeEnable(true).setShadowEnable(true).setEdgeStyle(IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_0).setShadowStyle(IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_0).setLineAlpha(strokeParamsByType.getEdgeAlpha()).setLineWidth(strokeParamsByType.getEdgeWidth(context)).setLineAngle(strokeParamsByType.getEdgeAngle()).setFadeAlpha(strokeParamsByType.getShadowFadeIn(), strokeParamsByType.getShadowFadeOut()).setFadeWidthScale(strokeParamsByType.getShadowFadeScale()).setIsDarkMode(zIsCOUIDarkThemeOrNightMode).setCornerType(2).setWeight(2.0f);
            BlendMode blendMode = BlendMode.SRC_OVER;
            weight.setPaintBlendMode(blendMode);
            int i = zIsCOUIDarkThemeOrNightMode ? BLUR_WINDOW_VIEW_BG_COLOR_DARK : BLUR_WINDOW_VIEW_BG_COLOR_LIGHT;
            if (this.mMaterialType == 1) {
                i = BLUR_WINDOW_VIEW_BG_COLOR_IMMERSIVE;
            }
            this.mView.setBackground(new LayerDrawable(new Drawable[]{new BlendModeColorDrawable(i, blendMode), this.mBlurWindowShadowEdge}));
            int width = this.mView.getWidth();
            int height = this.mView.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.mBlurWindowShadowEdge.setCornerRadius(height / 2.0f);
        }
    }

    private void applyCausticShadowEffect() throws Resources.NotFoundException {
        if (this.mView == null) {
            return;
        }
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        if (!COUIEffectVersionUtil.checkOPlusViewSubSDK(40, 12)) {
            clearCausticShadowEffectAndApplyOuterShadow();
            return;
        }
        ShadowUtils.setElevationToView(this.mView, 6, 0, 0);
        View view = this.mView;
        COUIMaterialEffect.setOutlineCausticShadowColor(view, view.getResources().getColor(R.color.coui_caustic_color_1));
        View view2 = this.mView;
        COUIMaterialEffect.setOutlineCausticShadowLayout(view2, view2.getResources().getDimensionPixelSize(R.dimen.coui_caustic_layout_l_level2), this.mView.getResources().getDimensionPixelSize(R.dimen.coui_caustic_layout_t_level2), this.mView.getResources().getDimensionPixelSize(R.dimen.coui_caustic_layout_r_level2), this.mView.getResources().getDimensionPixelSize(R.dimen.coui_caustic_layout_b_level2));
        COUIMaterialEffect.setOutlineCausticShadowParams(this.mView, r6.getResources().getDimensionPixelSize(R.dimen.coui_caustic_layout_sdf_level2));
    }

    private void applyPanelBackground() throws Resources.NotFoundException {
        if (this.mView == null) {
            return;
        }
        if (resolvedUseLayerDrawable()) {
            applyBlurWindowBackground();
        } else {
            this.mBlurWindowShadowEdge = null;
            applyStateEffectBackground(false);
        }
        if (wantCausticShadowOn()) {
            applyCausticShadowEffect();
        } else {
            clearCausticShadowEffectAndApplyOuterShadow();
        }
    }

    private void applyShadowClipExpandAlongAncestorChain(ViewParent viewParent, ViewGroup viewGroup) {
        while (viewParent instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) viewParent;
            applyShadowClipExpandForAncestor(viewGroup2);
            if (viewGroup2 == viewGroup) {
                return;
            } else {
                viewParent = viewGroup2.getParent();
            }
        }
    }

    private void applyShadowClipExpandForAncestor(ViewGroup viewGroup) {
        UIUtil.setViewClipExpandSize(viewGroup, 120, 120, 120, 120);
        if (viewGroup.getClipToPadding()) {
            viewGroup.setClipToPadding(false);
        }
    }

    private void applyStateEffectBackground(boolean z) {
        View view = this.mView;
        if (view == null) {
            return;
        }
        view.setDefaultFocusHighlightEnabled(false);
        int width = this.mView.getWidth();
        int height = this.mView.getHeight();
        float fMin = Math.min(width, height) / 2.0f;
        this.mMaskEffectDrawable = new COUIMaskEffectDrawable(this.mView.getContext(), 1);
        this.mItemRect.set(0.0f, 0.0f, width, height);
        this.mMaskEffectDrawable.setMaskRect(this.mItemRect, fMin, fMin);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mMaskEffectDrawable;
        cOUIMaskEffectDrawable.mEnableSelectedState = false;
        cOUIMaskEffectDrawable.setMinProgressForTouchEnterAnimation(0.0f);
        DrawableStateManager drawableStateManager = this.mMaskEffectDrawable.mDrawableStateManager;
        drawableStateManager.getClass();
        drawableStateManager.mNativeStateDisabledFlag |= 16;
        Drawable background = this.mView.getBackground();
        Drawable[] drawableArr = new Drawable[2];
        if (!((background instanceof ColorDrawable) && Color.alpha(((ColorDrawable) background).getColor()) != 0)) {
            background = (z || !this.mEnabled) ? new ColorDrawable(0) : new ColorDrawable(resolveNonBlurFallbackColor());
        }
        drawableArr[0] = background;
        drawableArr[1] = this.mMaskEffectDrawable;
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        this.mView.setBackground(cOUIStateEffectDrawable);
    }

    private void applyStroke() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        int width = view.getWidth();
        int height = this.mView.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        View view2 = this.mView;
        if ((view2 instanceof COUIActionMenuItemView) && ((COUIActionMenuItemView) view2).isTextMenuItem()) {
            COUIMaterialEffect.setViewStrokeEffect(this.mView, ToolbarMaterialEffectResolver.getCapsuleStrokeEffectType(this.mMaterialType));
        } else {
            COUIMaterialEffect.setViewStrokeEffect(this.mView, ToolbarMaterialEffectResolver.getCircleStrokeEffectType(this.mMaterialType));
        }
    }

    private void applyStructural() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        view.setOutlineProvider(PILL_OUTLINE_PROVIDER);
        this.mView.setClipToOutline(true);
    }

    private void attachSpotLightToView() {
        if (!wantSpotLightOn() || this.mView == null) {
            return;
        }
        initSpotLight();
        if (this.mSpotLight == null) {
            return;
        }
        syncSpotLightBounds();
        if (this.mCategory.mUseOverlay) {
            this.mView.getOverlay().add(this.mSpotLight);
        } else {
            this.mSpotLight.setCallback(this.mView);
        }
    }

    private static int blendSrcOver(int i, int i2) {
        float fAlpha = Color.alpha(i) / 255.0f;
        float f = 1.0f - fAlpha;
        return Color.argb(255, clamp255(Math.round((Color.red(i2) * f) + (Color.red(i) * fAlpha))), clamp255(Math.round((Color.green(i2) * f) + (Color.green(i) * fAlpha))), clamp255(Math.round((Color.blue(i2) * f) + (Color.blue(i) * fAlpha))));
    }

    private static int clamp255(int i) {
        if (i < 0) {
            return 0;
        }
        if (i > 255) {
            return 255;
        }
        return i;
    }

    private void clearBlurEffect() {
        if (this.mView == null) {
            return;
        }
        applyStateEffectBackground(false);
        COUIMaterialEffect.setViewBlurEffect(this.mView, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
    }

    private void clearCausticShadowEffectAndApplyOuterShadow() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        ShadowUtils.setElevationToView(view, 5, 0, 0);
        COUIMaterialEffect.clearCausticShadow(this.mView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSpotLight() {
        View view;
        if (this.mSpotLight != null) {
            if (this.mCategory.mUseOverlay && (view = this.mView) != null) {
                view.getOverlay().remove(this.mSpotLight);
            }
            this.mSpotLight.setCallback(null);
            this.mSpotLight.cancel();
            this.mSpotLight = null;
        }
    }

    private void clearStroke() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        COUIMaterialEffect.setViewStrokeEffect(view, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT_BASE_2);
    }

    private static ToolbarMaterialEffectDelegate create(View view, ViewCategory viewCategory) throws Resources.NotFoundException {
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = new ToolbarMaterialEffectDelegate();
        toolbarMaterialEffectDelegate.mCategory = viewCategory;
        toolbarMaterialEffectDelegate.init(view);
        return toolbarMaterialEffectDelegate;
    }

    private void ensureCornerParams(float f) {
        if (this.mCornerParams == null) {
            this.mCornerParams = new OplusMaterialCornerParams(f, 2.0f);
        }
    }

    private void expandClipToToolbar() {
        ViewGroup viewGroupFindToolbarShadowClipUpperBound;
        View view = this.mView;
        if (view == null || (viewGroupFindToolbarShadowClipUpperBound = findToolbarShadowClipUpperBound(view)) == null) {
            return;
        }
        applyShadowClipExpandAlongAncestorChain(this.mView.getParent(), viewGroupFindToolbarShadowClipUpperBound);
    }

    private ViewGroup findToolbarShadowClipUpperBound(View view) {
        ViewParent parent = view.getParent();
        COUIToolbar cOUIToolbar = null;
        ViewGroup viewGroup = null;
        while (parent instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) parent;
            if (cOUIToolbar == null) {
                if (viewGroup2 instanceof COUIToolbar) {
                    cOUIToolbar = (COUIToolbar) viewGroup2;
                }
                parent = viewGroup2.getParent();
            } else {
                if ((viewGroup2 instanceof COUIAppBarLayout) || (viewGroup2 instanceof AppBarLayout)) {
                    return viewGroup2;
                }
                if (viewGroup2 instanceof CoordinatorLayout) {
                    return viewGroup != null ? viewGroup : cOUIToolbar;
                }
                viewGroup = viewGroup2;
                parent = viewGroup2.getParent();
            }
        }
        return cOUIToolbar;
    }

    public static ToolbarMaterialEffectDelegate forMenuItem(View view) {
        return create(view, ViewCategory.MENU_ITEM);
    }

    public static ToolbarMaterialEffectDelegate forMenuOverflowButton(View view) {
        return create(view, ViewCategory.MENU_OVERFLOW_BUTTON);
    }

    public static ToolbarMaterialEffectDelegate forToolbarButton(View view) {
        return create(view, ViewCategory.TOOLBAR_BUTTON);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleTouch(View view, MotionEvent motionEvent) {
        if (!this.mEnabled) {
            View.OnTouchListener onTouchListener = this.mExternalTouchListener;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLight;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.onTouchEvent(motionEvent);
        }
        if (this.mTouchAnimator != null) {
            if (motionEvent.getAction() == 0 && view.getParent() != null) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.mTouchAnimator.handleTouchEvent(motionEvent);
        }
        View.OnTouchListener onTouchListener2 = this.mExternalTouchListener;
        if (onTouchListener2 != null) {
            return onTouchListener2.onTouch(view, motionEvent);
        }
        return false;
    }

    private void handleTouchCallbackForMenuRedDot() {
        View view = this.mView;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof COUIActionMenuView) {
                COUIActionMenuView cOUIActionMenuView = (COUIActionMenuView) parent;
                if (cOUIActionMenuView.isMenuItemHasRedDot(this.mView)) {
                    cOUIActionMenuView.invalidate();
                }
            }
        }
    }

    private void init(View view) throws Resources.NotFoundException {
        this.mView = view;
        view.setForceDarkAllowed(false);
        this.mLowAnim = COUIMaterialStateManager.INSTANCE.isLowAnimationLevel();
        applyStructural();
        initPressAnimation();
        clearCausticShadowEffectAndApplyOuterShadow();
        UIUtil.setViewShadowClippingEnabled(this.mView, true);
        setupListeners();
    }

    private void initPressAnimation() {
        if (this.mView == null || this.mTouchAnimator != null) {
            return;
        }
        COUIViewTouchAnimator cOUIViewTouchAnimator = new COUIViewTouchAnimator(this.mView.getContext(), this.mView);
        this.mTouchAnimator = cOUIViewTouchAnimator;
        cOUIViewTouchAnimator.setDeformationEnable(true).setRubberEnable(true).setPressScaleEnable(true);
        ViewCategory viewCategory = this.mCategory;
        if (viewCategory == ViewCategory.MENU_ITEM || viewCategory == ViewCategory.MENU_OVERFLOW_BUTTON) {
            addCallbackForMenuItem(this.mTouchAnimator);
        }
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    private void initSpotLight() {
        if (this.mView == null || this.mSpotLight != null) {
            return;
        }
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
        this.mSpotLight = cOUISpotLightEffectDrawable;
        cOUISpotLightEffectDrawable.setSpotLightType(this.mView.getContext(), COUISpotLightEffect.SpotLightType.TYPE_OPAQUE_SMALL_2);
        syncSpotLightBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addCallbackForMenuItem$0(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        handleTouchCallbackForMenuRedDot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupListeners$1(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i3 - i;
        int i10 = i4 - i2;
        if (i9 == i7 - i5 && i10 == i8 - i6) {
            return;
        }
        onViewSizeChanged(i9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAttachedSync() throws Resources.NotFoundException {
        if (!this.mEnabled || this.mView == null) {
            return;
        }
        COUIMaterialStateManager.INSTANCE.addOnMaterialStateChangedListener(this);
        syncBlurAndBackground();
        if (wantSpotLightOn()) {
            attachSpotLightToView();
        }
        expandClipToToolbar();
    }

    private void onViewSizeChanged(int i, int i2) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        if (this.mEnabled) {
            COUIViewTouchAnimator cOUIViewTouchAnimator = this.mTouchAnimator;
            if (cOUIViewTouchAnimator != null) {
                cOUIViewTouchAnimator.onSizeChange(i, i2);
            }
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLight;
            if (cOUISpotLightEffectDrawable != null) {
                cOUISpotLightEffectDrawable.setBounds(0, 0, i, i2);
            }
            float fMin = Math.min(i, i2) / 2.0f;
            syncMaterialCornerParamsFromViewBounds();
            if (wantStrokeOn() && i > 0 && i2 > 0) {
                applyStroke();
            }
            if (this.mMaskEffectDrawable != null) {
                this.mItemRect.set(0.0f, 0.0f, i, i2);
                this.mMaskEffectDrawable.setMaskRect(this.mItemRect, fMin, fMin);
            }
            if (!this.mIsDrawableMaterialEffect || !resolvedUseLayerDrawable() || (cOUIShadowEdgeDrawable = this.mBlurWindowShadowEdge) == null || i <= 0 || i2 <= 0) {
                return;
            }
            cOUIShadowEdgeDrawable.setCornerRadius(i2 / 2.0f);
        }
    }

    private void reapplyAll() throws Resources.NotFoundException {
        View view;
        syncBlurAndBackground();
        if (wantStrokeOn()) {
            applyStroke();
        }
        if (wantCausticShadowOn()) {
            applyCausticShadowEffect();
        } else {
            clearCausticShadowEffectAndApplyOuterShadow();
        }
        if (wantSpotLightOn() && (view = this.mView) != null && view.isAttachedToWindow()) {
            attachSpotLightToView();
        }
        if (this.mPressAnimOn && this.mTouchAnimator == null) {
            initPressAnimation();
        }
        UIUtil.setViewShadowClippingEnabled(this.mView, true);
        expandClipToToolbar();
    }

    private void removeAllEffects() {
        clearBlurEffect();
        clearStroke();
        clearSpotLight();
        this.mTouchAnimator = null;
        View view = this.mView;
        if (view != null) {
            ShadowUtils.clearShadow(view);
            COUIMaterialEffect.clearCausticShadow(this.mView);
        }
    }

    private int resolveNonBlurFallbackColor() {
        int i = this.mCustomNonBlurFallbackColor;
        if (i != 0) {
            return i;
        }
        Context context = this.mView.getContext();
        if (!this.mIsDrawableMaterialEffect) {
            return ToolbarMaterialEffectResolver.getToolbarBackgroundColor(context, this.mMaterialType);
        }
        int i2 = this.mUseMaterialEffectAttr;
        int i3 = this.mMaterialType;
        if (i2 == -1) {
            return i3 == 1 ? BLUR_WINDOW_VIEW_BG_COLOR_IMMERSIVE : COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIContextUtil.getAttrColor(context, R.attr.couiColorFillSolid) : COUIContextUtil.getAttrColor(context, R.attr.couiColorBar);
        }
        if (i3 == 1) {
            return BLUR_WINDOW_VIEW_BG_COLOR_IMMERSIVE;
        }
        return blendSrcOver(COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? PANEL_FALLBACK_OVERLAY_COLOR_DARK : PANEL_FALLBACK_OVERLAY_COLOR_LIGHT, COUIContextUtil.getAttrColor(context, R.attr.couiColorSurfaceWithCard));
    }

    private boolean resolvedUseLayerDrawable() {
        int i = this.mUseMaterialEffectAttr;
        if (i == -1) {
            return false;
        }
        if (i != 1) {
            return this.mBlurAllowed;
        }
        return true;
    }

    private void setupListeners() throws Resources.NotFoundException {
        View view = this.mView;
        if (view == null) {
            return;
        }
        ToolbarMaterialEffectDelegate$$ExternalSyntheticLambda1 toolbarMaterialEffectDelegate$$ExternalSyntheticLambda1 = new ToolbarMaterialEffectDelegate$$ExternalSyntheticLambda1();
        toolbarMaterialEffectDelegate$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnTouchListener(toolbarMaterialEffectDelegate$$ExternalSyntheticLambda1);
        ToolbarMaterialEffectDelegate$$ExternalSyntheticLambda2 toolbarMaterialEffectDelegate$$ExternalSyntheticLambda2 = new ToolbarMaterialEffectDelegate$$ExternalSyntheticLambda2();
        toolbarMaterialEffectDelegate$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLayoutChangeListener = toolbarMaterialEffectDelegate$$ExternalSyntheticLambda2;
        this.mView.addOnLayoutChangeListener(toolbarMaterialEffectDelegate$$ExternalSyntheticLambda2);
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.toolbar.ToolbarMaterialEffectDelegate.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) throws Resources.NotFoundException {
                ToolbarMaterialEffectDelegate.this.onAttachedSync();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(ToolbarMaterialEffectDelegate.this);
                ToolbarMaterialEffectDelegate.this.clearSpotLight();
            }
        };
        this.mAttachStateListener = onAttachStateChangeListener;
        this.mView.addOnAttachStateChangeListener(onAttachStateChangeListener);
        if (this.mView.isAttachedToWindow()) {
            onAttachedSync();
        }
    }

    private void syncBlurAndBackground() throws Resources.NotFoundException {
        View view;
        if (!this.mEnabled || (view = this.mView) == null) {
            return;
        }
        if (this.mIsDrawableMaterialEffect) {
            COUIMaterialEffect.setViewBlurEffect(view, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
            COUIMaterialEffect.setViewStrokeEffect(this.mView, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT_BASE_2);
            applyPanelBackground();
        } else if (wantBlurOn()) {
            applyBlurEffect();
        } else {
            clearBlurEffect();
        }
    }

    private void syncMaterialCornerParamsFromViewBounds() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        int width = view.getWidth();
        int height = this.mView.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float fMin = Math.min(width, height) / 2.0f;
        if (wantBlurOn() || wantStrokeOn()) {
            ensureCornerParams(fMin);
            this.mCornerParams.setRadius(fMin);
            COUIMaterialEffect.setCornerParams(this.mView, this.mCornerParams);
        }
    }

    private void syncSpotLightBounds() {
        View view;
        if (this.mSpotLight == null || (view = this.mView) == null) {
            return;
        }
        int width = view.getWidth();
        int height = this.mView.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.mSpotLight.setBounds(0, 0, width, height);
    }

    private boolean wantBlurOn() {
        return !this.mIsDrawableMaterialEffect && this.mBlurOn && this.mBlurAllowed;
    }

    private boolean wantCausticShadowOn() {
        return this.mCausticShadowOn && this.mCausticShadowAllowed;
    }

    private boolean wantSpotLightOn() {
        return this.mSpotLightOn && this.mSpotLightAllowed;
    }

    private boolean wantStrokeOn() {
        return !this.mIsDrawableMaterialEffect && this.mStrokeOn && this.mStrokeAllowed;
    }

    public void detach() {
        View view = this.mView;
        if (view != null) {
            view.setOnTouchListener(null);
            View.OnLayoutChangeListener onLayoutChangeListener = this.mLayoutChangeListener;
            if (onLayoutChangeListener != null) {
                this.mView.removeOnLayoutChangeListener(onLayoutChangeListener);
            }
            View.OnAttachStateChangeListener onAttachStateChangeListener = this.mAttachStateListener;
            if (onAttachStateChangeListener != null) {
                this.mView.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            }
            COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
        }
        removeAllEffects();
        this.mView = null;
        this.mLayoutChangeListener = null;
        this.mAttachStateListener = null;
        this.mExternalTouchListener = null;
    }

    public void drawSpotLight(Canvas canvas) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable;
        if (this.mCategory.mUseOverlay || (cOUISpotLightEffectDrawable = this.mSpotLight) == null || !this.mEnabled || this.mView == null) {
            return;
        }
        cOUISpotLightEffectDrawable.draw(canvas);
    }

    public ViewCategory getCategory() {
        return this.mCategory;
    }

    public COUIMaskEffectDrawable getMaskEffectDrawable() {
        return this.mMaskEffectDrawable;
    }

    public COUIStateEffectDrawable getStateEffectBackground() {
        return this.mStateEffectBackground;
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public CharSequence onDump() {
        View view = this.mView;
        if (view != null) {
            return view.toString();
        }
        return null;
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public void onMaterialStateChange(int i, boolean z) throws Resources.NotFoundException {
        if (!this.mEnabled || this.mView == null) {
            return;
        }
        if (i == 2) {
            boolean zWantBlurOn = wantBlurOn();
            boolean z2 = this.mIsDrawableMaterialEffect && resolvedUseLayerDrawable();
            this.mBlurAllowed = z;
            if (this.mIsDrawableMaterialEffect) {
                if (z2 != resolvedUseLayerDrawable()) {
                    applyPanelBackground();
                }
            } else if (zWantBlurOn != wantBlurOn()) {
                if (wantBlurOn()) {
                    applyBlurEffect();
                } else {
                    clearBlurEffect();
                }
            }
            syncMaterialCornerParamsFromViewBounds();
            return;
        }
        if (i == 1) {
            boolean zWantStrokeOn = wantStrokeOn();
            this.mStrokeAllowed = z;
            if (zWantStrokeOn != wantStrokeOn()) {
                if (wantStrokeOn()) {
                    applyStroke();
                } else {
                    clearStroke();
                }
            }
            syncMaterialCornerParamsFromViewBounds();
            return;
        }
        if (i == 4) {
            boolean zWantSpotLightOn = wantSpotLightOn();
            this.mSpotLightAllowed = z;
            if (zWantSpotLightOn != wantSpotLightOn()) {
                if (wantSpotLightOn()) {
                    attachSpotLightToView();
                    return;
                } else {
                    clearSpotLight();
                    return;
                }
            }
            return;
        }
        if (i == 8) {
            boolean zWantCausticShadowOn = wantCausticShadowOn();
            this.mCausticShadowAllowed = z;
            if (zWantCausticShadowOn != wantCausticShadowOn()) {
                if (wantCausticShadowOn()) {
                    applyCausticShadowEffect();
                } else {
                    clearCausticShadowEffectAndApplyOuterShadow();
                }
            }
        }
    }

    public void refreshRipple(Context context) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            cOUIStateEffectDrawable.refresh(context);
        }
        syncBlurAndBackground();
    }

    public void setBlurOn(boolean z) {
        if (this.mBlurOn == z) {
            return;
        }
        boolean zWantBlurOn = wantBlurOn();
        this.mBlurOn = z;
        if (zWantBlurOn != wantBlurOn()) {
            if (wantBlurOn()) {
                applyBlurEffect();
            } else {
                clearBlurEffect();
            }
        }
    }

    public void setCausticShadowOn(boolean z) throws Resources.NotFoundException {
        if (this.mCausticShadowOn == z) {
            return;
        }
        boolean zWantCausticShadowOn = wantCausticShadowOn();
        this.mCausticShadowOn = z;
        if (zWantCausticShadowOn != wantCausticShadowOn()) {
            if (wantCausticShadowOn()) {
                applyCausticShadowEffect();
            } else {
                clearCausticShadowEffectAndApplyOuterShadow();
            }
        }
    }

    public void setCustomBlurParams(COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams) {
        this.mCustomBlurParams = baseBlurEffectParams;
        if (wantBlurOn()) {
            applyBlurEffect();
        }
    }

    public void setCustomNonBlurFallbackColor(int i) {
        if (this.mCustomNonBlurFallbackColor == i) {
            return;
        }
        this.mCustomNonBlurFallbackColor = i;
        syncBlurAndBackground();
    }

    public void setEnabled(boolean z) throws Resources.NotFoundException {
        if (this.mEnabled == z) {
            return;
        }
        this.mEnabled = z;
        if (z) {
            reapplyAll();
        } else {
            removeAllEffects();
        }
    }

    public void setIsDrawableMaterialEffect(boolean z) {
        if (this.mIsDrawableMaterialEffect == z) {
            return;
        }
        this.mIsDrawableMaterialEffect = z;
        if (this.mView == null) {
            return;
        }
        if (z) {
            syncBlurAndBackground();
            return;
        }
        this.mBlurWindowShadowEdge = null;
        syncBlurAndBackground();
        if (wantStrokeOn()) {
            applyStroke();
        }
        if (wantCausticShadowOn()) {
            applyCausticShadowEffect();
        } else {
            clearCausticShadowEffectAndApplyOuterShadow();
        }
    }

    public void setItemOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mExternalTouchListener = onTouchListener;
    }

    public void setMaterialEffectType(int i) {
        if (this.mMaterialType == i) {
            return;
        }
        this.mMaterialType = i;
        syncBlurAndBackground();
        if (wantStrokeOn()) {
            applyStroke();
        }
    }

    public void setPressAnimationOn(boolean z) {
        if (this.mPressAnimOn == z) {
            return;
        }
        this.mPressAnimOn = z;
        if (!z) {
            this.mTouchAnimator = null;
        } else if (this.mTouchAnimator == null) {
            initPressAnimation();
        }
    }

    public void setSpotLightOn(boolean z) {
        if (this.mSpotLightOn == z) {
            return;
        }
        boolean zWantSpotLightOn = wantSpotLightOn();
        this.mSpotLightOn = z;
        if (zWantSpotLightOn != wantSpotLightOn()) {
            if (wantSpotLightOn()) {
                attachSpotLightToView();
            } else {
                clearSpotLight();
            }
        }
    }

    public void setStrokeOn(boolean z) {
        if (this.mStrokeOn == z) {
            return;
        }
        boolean zWantStrokeOn = wantStrokeOn();
        this.mStrokeOn = z;
        if (zWantStrokeOn != wantStrokeOn()) {
            if (wantStrokeOn()) {
                applyStroke();
            } else {
                clearStroke();
            }
        }
    }

    public void setUseMaterialEffectAttr(int i) {
        if (this.mUseMaterialEffectAttr == i) {
            return;
        }
        this.mUseMaterialEffectAttr = i;
        if (this.mView == null || !this.mIsDrawableMaterialEffect) {
            return;
        }
        applyPanelBackground();
    }
}
