package com.coui.appcompat.toolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.RenderEffect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.PathSegment$$ExternalSyntheticOutline0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.wm.shell.transition.Transitions;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUIVersionUtil;
import com.google.android.material.appbar.COUIAppBarLayout;
import com.google.android.material.appbar.COUIDividerAppBarLayout;
import com.google.android.material.appbar.COUIFloatingScrollingViewBehavior;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.oplus.graphics.OplusRenderEffect;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppBarBlurHelper {
    private static final int ALPHA_MAX = 255;
    private static final int ALPHA_MIN = 0;
    private static final float FULL_ALPHA_FLOAT = 255.0f;
    private static final float GRADIENT_DARK_ALPHA = 0.4f;
    private static final float NORMAL_BLUR_DARK_ALPHA = 0.6f;
    private static final String TAG = "AppBarBlurHelper";
    private static volatile Integer gradientBlurBgColor;
    public static final AppBarBlurHelper INSTANCE = new AppBarBlurHelper();
    private static final WeakHashMap<View, MaterialBlurWatcher> blurWatchers = new WeakHashMap<>();
    private static final WeakHashMap<View, Drawable> backgroundRestoreSnapshots = new WeakHashMap<>();
    private static final WeakHashMap<COUIAppBarLayout, AppBarAppearanceRestoreState> appBarAppearanceRestoreStates = new WeakHashMap<>();
    private static final WeakHashMap<View, GradientBlurConfig> gradientBlurConfigs = new WeakHashMap<>();
    private static final WeakHashMap<View, NormalBlurConfig> normalBlurConfigs = new WeakHashMap<>();
    private static final WeakHashMap<View, Integer> normalBlurOriginalColors = new WeakHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class AppBarAppearanceRestoreState {
        private final Drawable background;
        private final float targetElevation;

        public AppBarAppearanceRestoreState(Drawable drawable, float f) {
            this.background = drawable;
            this.targetElevation = f;
        }

        public static /* synthetic */ AppBarAppearanceRestoreState copy$default(AppBarAppearanceRestoreState appBarAppearanceRestoreState, Drawable drawable, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                drawable = appBarAppearanceRestoreState.background;
            }
            if ((i & 2) != 0) {
                f = appBarAppearanceRestoreState.targetElevation;
            }
            return appBarAppearanceRestoreState.copy(drawable, f);
        }

        public final Drawable component1() {
            return this.background;
        }

        public final float component2() {
            return this.targetElevation;
        }

        public final AppBarAppearanceRestoreState copy(Drawable drawable, float f) {
            return new AppBarAppearanceRestoreState(drawable, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppBarAppearanceRestoreState)) {
                return false;
            }
            AppBarAppearanceRestoreState appBarAppearanceRestoreState = (AppBarAppearanceRestoreState) obj;
            return Intrinsics.areEqual(this.background, appBarAppearanceRestoreState.background) && Float.compare(this.targetElevation, appBarAppearanceRestoreState.targetElevation) == 0;
        }

        public final Drawable getBackground() {
            return this.background;
        }

        public final float getTargetElevation() {
            return this.targetElevation;
        }

        public int hashCode() {
            Drawable drawable = this.background;
            return Float.hashCode(this.targetElevation) + ((drawable == null ? 0 : drawable.hashCode()) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("AppBarAppearanceRestoreState(background=");
            sb.append(this.background);
            sb.append(", targetElevation=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.targetElevation, ')');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class MaterialBlurWatcher implements OnMaterialStateChangeListener {
        private final WeakReference<View> anchorRef;
        private final View.OnAttachStateChangeListener attachListener;
        private boolean lastProcessedBlurState;
        private final Function1 onMaterialBlurChanged;

        public MaterialBlurWatcher(View view, Function1 function1) {
            this.onMaterialBlurChanged = function1;
            this.anchorRef = new WeakReference<>(view);
            COUIMaterialStateManager.INSTANCE.getClass();
            this.lastProcessedBlurState = COUIMaterialStateManager.MATERIAL_BLUR_ENABLE;
            this.attachListener = new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.toolbar.AppBarBlurHelper$MaterialBlurWatcher$attachListener$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    view2.removeOnAttachStateChangeListener(this);
                    COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this.this$0);
                    AppBarBlurHelper.INSTANCE.removeBlurWatcherIfCurrent(view2, this.this$0);
                }
            };
        }

        public final void dispose() {
            View view = this.anchorRef.get();
            if (view != null) {
                view.removeOnAttachStateChangeListener(this.attachListener);
            }
            COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
            if (view != null) {
                AppBarBlurHelper.INSTANCE.removeBlurWatcherIfCurrent(view, this);
            }
        }

        public final View.OnAttachStateChangeListener getAttachListener() {
            return this.attachListener;
        }

        public final void install() {
            View view = this.anchorRef.get();
            if (view == null) {
                return;
            }
            COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
            cOUIMaterialStateManager.getClass();
            this.lastProcessedBlurState = COUIMaterialStateManager.MATERIAL_BLUR_ENABLE;
            cOUIMaterialStateManager.addOnMaterialStateChangedListener(this);
            view.addOnAttachStateChangeListener(this.attachListener);
        }

        @Override // com.coui.appcompat.OnMaterialStateChangeListener
        public CharSequence onDump() {
            return "AppBarBlurHelper.MaterialBlurWatcher(anchor=" + this.anchorRef.get() + ')';
        }

        @Override // com.coui.appcompat.OnMaterialStateChangeListener
        public void onMaterialStateChange(int i, boolean z) {
            if (i == 2 && z != this.lastProcessedBlurState) {
                this.lastProcessedBlurState = z;
                View view = this.anchorRef.get();
                if (view != null && view.isAttachedToWindow()) {
                    this.onMaterialBlurChanged.invoke(view);
                }
            }
        }
    }

    private AppBarBlurHelper() {
    }

    private final void applyBlurAndGradientBackground(View view, View view2) {
        captureBackgroundBeforeApplyingBlurLayer(view2);
        view2.setBackground(createGradientBackground(view));
        applyGradientBlurRenderEffect(view2, view);
    }

    private final void applyGradientBackgroundFade(View view, float f) {
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn((int) (f * 255.0f), 0, 255);
        Drawable drawableMutate = background.mutate();
        drawableMutate.setAlpha(iCoerceIn);
        if (drawableMutate != background) {
            view.setBackground(drawableMutate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyGradientBlurBackgroundAppBar(COUIAppBarLayout cOUIAppBarLayout) throws Resources.NotFoundException {
        View viewBlurViewForAppBar = blurViewForAppBar(cOUIAppBarLayout);
        if (shouldEnableBlur()) {
            captureAppBarAppearanceBeforeTransparent(cOUIAppBarLayout);
            COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior = findFloatingBehavior(cOUIAppBarLayout);
            if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior != null) {
                cOUIFloatingScrollingViewBehaviorFindFloatingBehavior.setTransparentBg(true, cOUIAppBarLayout);
            }
            applyBlurAndGradientBackground(cOUIAppBarLayout, viewBlurViewForAppBar);
            syncAppBarDividerWithMaterialBlur(cOUIAppBarLayout);
            return;
        }
        COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior2 = findFloatingBehavior(cOUIAppBarLayout);
        if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior2 != null) {
            cOUIFloatingScrollingViewBehaviorFindFloatingBehavior2.setTransparentBg(false);
        }
        clearGradientBlurEffectAndRestoreBackground(viewBlurViewForAppBar);
        restoreAppBarAppearance(cOUIAppBarLayout);
        syncAppBarDividerWithMaterialBlur(cOUIAppBarLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyGradientBlurBackgroundPlain(View view) {
        if (shouldEnableBlur()) {
            applyBlurAndGradientBackground(view, view);
            return;
        }
        if (COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Blur effect skipped: lowAnim or blur settings off");
        }
        clearGradientBlurEffectAndRestoreBackground(view);
    }

    private final void applyGradientBlurRenderEffect(View view, View view2) {
        if (shouldEnableBlur() && supportsOplusViewBackgroundRenderEffect()) {
            AppBarBlurParams appBarBlurParamsMergedParams = mergedParams(view2);
            GradientBlurConfig gradientBlurConfig = gradientBlurConfigs.get(view2);
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(OplusRenderEffect.createGradientBlurEffect(appBarBlurParamsMergedParams.getStartBlurRadius(), appBarBlurParamsMergedParams.getEndBlurRadius(), true, appBarBlurParamsMergedParams.getGradientBlurSpeed(), gradientBlurConfig != null ? gradientBlurConfig.getBlendMode() : 0, gradientBlurConfig != null ? gradientBlurConfig.getBlendC() : 0, gradientBlurConfig != null ? gradientBlurConfig.getMixC() : 0), view);
            if (COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Gradient blur applied to ".concat(view.getClass().getSimpleName()));
            }
        }
    }

    public static /* synthetic */ void applyGradientBlurRenderEffect$default(AppBarBlurHelper appBarBlurHelper, View view, View view2, int i, Object obj) {
        if ((i & 2) != 0) {
            view2 = view;
        }
        appBarBlurHelper.applyGradientBlurRenderEffect(view, view2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyNormalBlurBackground(com.google.android.material.appbar.COUIAppBarLayout r11) {
        /*
            r10 = this;
            com.coui.appcompat.toolbar.AppBarBlurParams r0 = r10.params()
            java.util.WeakHashMap<android.view.View, com.coui.appcompat.toolbar.AppBarBlurHelper$NormalBlurConfig> r1 = com.coui.appcompat.toolbar.AppBarBlurHelper.normalBlurConfigs
            java.lang.Object r1 = r1.get(r11)
            com.coui.appcompat.toolbar.AppBarBlurHelper$NormalBlurConfig r1 = (com.coui.appcompat.toolbar.AppBarBlurHelper.NormalBlurConfig) r1
            android.content.Context r2 = r11.getContext()
            boolean r2 = com.coui.appcompat.darkmode.COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(r2)
            if (r2 == 0) goto L1a
            r2 = 1058642330(0x3f19999a, float:0.6)
            goto L1e
        L1a:
            float r2 = r0.getNormalBackgroundAlphaFraction()
        L1e:
            if (r1 == 0) goto L2a
            java.lang.Float r3 = r1.getBackgroundAlphaFraction()
            if (r3 == 0) goto L2a
            float r2 = r3.floatValue()
        L2a:
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            float r2 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r2, r4, r3)
            r3 = 1132396544(0x437f0000, float:255.0)
            float r2 = r2 * r3
            int r2 = (int) r2
            r3 = 0
            r5 = 255(0xff, float:3.57E-43)
            int r2 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r2, r3, r5)
            if (r1 == 0) goto L43
            java.lang.Integer r3 = r1.getBgColor()
            goto L44
        L43:
            r3 = 0
        L44:
            if (r3 == 0) goto L51
            int r3 = r3.intValue()
            int r5 = android.graphics.Color.alpha(r3)
            if (r5 == 0) goto L51
            goto L6c
        L51:
            java.util.WeakHashMap<android.view.View, java.lang.Integer> r3 = com.coui.appcompat.toolbar.AppBarBlurHelper.normalBlurOriginalColors
            java.lang.Object r5 = r3.get(r11)
            if (r5 != 0) goto L66
            com.coui.appcompat.toolbar.AppBarBlurHelper r5 = com.coui.appcompat.toolbar.AppBarBlurHelper.INSTANCE
            int r5 = r5.resolveSolidBackgroundColorOrPageFallback(r11)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3.put(r11, r5)
        L66:
            java.lang.Number r5 = (java.lang.Number) r5
            int r3 = r5.intValue()
        L6c:
            boolean r5 = com.coui.appcompat.log.COUILog.LOG_DEBUG
            r6 = 3
            java.lang.String r7 = "AppBarBlurHelper"
            if (r5 != 0) goto L79
            boolean r8 = android.util.Log.isLoggable(r7, r6)
            if (r8 == 0) goto L96
        L79:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "applyNormalBlurBackground: baseColor=#"
            r8.<init>(r9)
            java.lang.String r9 = java.lang.Integer.toHexString(r3)
            r8.append(r9)
            java.lang.String r9 = " alpha="
            r8.append(r9)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            android.util.Log.d(r7, r8)
        L96:
            boolean r8 = r10.shouldEnableBlur()
            if (r8 == 0) goto Le2
            int r2 = androidx.core.graphics.ColorUtils.setAlphaComponent(r3, r2)
            r11.setBackgroundColor(r2)
            if (r1 == 0) goto Lb0
            java.lang.Float r1 = r1.getBlurRadiusPx()
            if (r1 == 0) goto Lb0
            float r0 = r1.floatValue()
            goto Lb4
        Lb0:
            float r0 = r0.getNormalBlurRadiusPx()
        Lb4:
            int r1 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r1 >= 0) goto Lb9
            goto Lba
        Lb9:
            r4 = r0
        Lba:
            android.graphics.Shader$TileMode r0 = android.graphics.Shader.TileMode.CLAMP
            android.graphics.RenderEffect r0 = android.graphics.RenderEffect.createBlurEffect(r4, r4, r0)
            com.oplus.view.OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(r0, r11)
            if (r5 != 0) goto Lcb
            boolean r0 = android.util.Log.isLoggable(r7, r6)
            if (r0 == 0) goto Lf5
        Lcb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Normal background blur RenderEffect applied (radius="
            r0.<init>(r1)
            r0.append(r4)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r7, r0)
            goto Lf5
        Le2:
            r11.setBackgroundColor(r3)
            r10.clearNormalRenderEffect(r11)
            if (r5 != 0) goto Lf0
            boolean r0 = android.util.Log.isLoggable(r7, r6)
            if (r0 == 0) goto Lf5
        Lf0:
            java.lang.String r0 = "Normal blur: material blur disabled; solid color on AppBar only"
            android.util.Log.d(r7, r0)
        Lf5:
            r10.syncAppBarDividerWithMaterialBlur(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.toolbar.AppBarBlurHelper.applyNormalBlurBackground(com.google.android.material.appbar.COUIAppBarLayout):void");
    }

    private final void assertMainThread() {
        if (!COUILog.LOG_DEBUG || Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("AppBarBlurHelper must be called on the main thread");
    }

    private final View blurViewForAppBar(COUIAppBarLayout cOUIAppBarLayout) {
        AppBarBlurOverlayView appBarBlurOverlayViewFindOverlayInParent = findOverlayInParent(cOUIAppBarLayout);
        return appBarBlurOverlayViewFindOverlayInParent != null ? appBarBlurOverlayViewFindOverlayInParent : cOUIAppBarLayout;
    }

    private final void captureAppBarAppearanceBeforeTransparent(COUIAppBarLayout cOUIAppBarLayout) {
        assertMainThread();
        WeakHashMap<COUIAppBarLayout, AppBarAppearanceRestoreState> weakHashMap = appBarAppearanceRestoreStates;
        if (weakHashMap.containsKey(cOUIAppBarLayout)) {
            return;
        }
        weakHashMap.put(cOUIAppBarLayout, new AppBarAppearanceRestoreState(cloneDrawableForRestore(cOUIAppBarLayout, cOUIAppBarLayout.getBackground()), cOUIAppBarLayout.getTargetElevation()));
    }

    private final void captureBackgroundBeforeApplyingBlurLayer(View view) {
        assertMainThread();
        Drawable background = view.getBackground();
        if (background instanceof GradientBackgroundDrawable) {
            return;
        }
        WeakHashMap<View, Drawable> weakHashMap = backgroundRestoreSnapshots;
        if (weakHashMap.containsKey(view)) {
            return;
        }
        weakHashMap.put(view, cloneDrawableForRestore(view, background));
    }

    private final void clearBlurDividerSuppression(COUIAppBarLayout cOUIAppBarLayout) {
        assertMainThread();
        COUIDividerAppBarLayout cOUIDividerAppBarLayout = cOUIAppBarLayout instanceof COUIDividerAppBarLayout ? (COUIDividerAppBarLayout) cOUIAppBarLayout : null;
        if (cOUIDividerAppBarLayout != null) {
            cOUIDividerAppBarLayout.setBlurDividerSuppressed(false);
        }
    }

    public static final void clearGradientBlur(View view) {
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.removeMaterialBlurWatcherIfAny(view);
        appBarBlurHelper.clearGradientBlurEffectAndRestoreBackground(view);
    }

    private final void clearGradientBlurEffectAndRestoreBackground(View view) {
        assertMainThread();
        clearGradientBlurEffectOnly(view);
        Drawable drawableRemove = backgroundRestoreSnapshots.remove(view);
        if (drawableRemove == null) {
            return;
        }
        view.setBackground(drawableRemove);
    }

    private final void clearGradientBlurEffectOnly(View view) {
        if (supportsOplusViewBackgroundRenderEffect()) {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, view);
            if (COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Gradient blur cleared on ".concat(view.getClass().getSimpleName()));
            }
        }
    }

    public static final void clearGradientBlurForAppBar(COUIAppBarLayout cOUIAppBarLayout) {
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.removeMaterialBlurWatcherIfAny(cOUIAppBarLayout);
        COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior = appBarBlurHelper.findFloatingBehavior(cOUIAppBarLayout);
        if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior != null) {
            cOUIFloatingScrollingViewBehaviorFindFloatingBehavior.setTransparentBg(false);
        }
        appBarBlurHelper.clearGradientBlurEffectAndRestoreBackground(appBarBlurHelper.blurViewForAppBar(cOUIAppBarLayout));
        appBarBlurHelper.restoreAppBarAppearance(cOUIAppBarLayout);
        appBarBlurHelper.clearBlurDividerSuppression(cOUIAppBarLayout);
    }

    public static final void clearNormalBlurForAppBar(COUIAppBarLayout cOUIAppBarLayout) {
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.removeMaterialBlurWatcherIfAny(cOUIAppBarLayout);
        normalBlurOriginalColors.remove(cOUIAppBarLayout);
        COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior = appBarBlurHelper.findFloatingBehavior(cOUIAppBarLayout);
        if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior != null) {
            cOUIFloatingScrollingViewBehaviorFindFloatingBehavior.setTransparentBg(false);
        }
        appBarBlurHelper.clearNormalRenderEffect(cOUIAppBarLayout);
        appBarBlurHelper.clearBlurDividerSuppression(cOUIAppBarLayout);
        if (COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Normal background blur cleared on AppBarLayout");
        }
    }

    private final void clearNormalRenderEffect(COUIAppBarLayout cOUIAppBarLayout) {
        if (supportsOplusViewBackgroundRenderEffect()) {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, cOUIAppBarLayout);
        }
    }

    private final Drawable cloneDrawableForRestore(View view, Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable.mutate() : constantState.newDrawable(view.getContext().getResources()).mutate();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.graphics.drawable.Drawable createGradientBackground(android.view.View r8) {
        /*
            r7 = this;
            java.lang.Integer r0 = com.coui.appcompat.toolbar.AppBarBlurHelper.gradientBlurBgColor
            if (r0 == 0) goto Lf
            int r0 = r0.intValue()
            int r1 = android.graphics.Color.alpha(r0)
            if (r1 == 0) goto Lf
            goto L15
        Lf:
            com.coui.appcompat.toolbar.AppBarBlurHelper r0 = com.coui.appcompat.toolbar.AppBarBlurHelper.INSTANCE
            int r0 = access$resolveSolidBackgroundColorOrPageFallback(r0, r8)
        L15:
            android.content.Context r1 = r8.getContext()
            com.coui.appcompat.toolbar.AppBarBlurParams r7 = r7.params()
            java.util.WeakHashMap<android.view.View, com.coui.appcompat.toolbar.AppBarBlurHelper$GradientBlurConfig> r2 = com.coui.appcompat.toolbar.AppBarBlurHelper.gradientBlurConfigs
            java.lang.Object r8 = r2.get(r8)
            com.coui.appcompat.toolbar.AppBarBlurHelper$GradientBlurConfig r8 = (com.coui.appcompat.toolbar.AppBarBlurHelper.GradientBlurConfig) r8
            boolean r1 = com.coui.appcompat.darkmode.COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(r1)
            r2 = 1
            r3 = 0
            r4 = 2
            if (r1 == 0) goto L5a
            if (r8 == 0) goto L36
            float[] r1 = r8.getDarkPositions()
            if (r1 != 0) goto L44
        L36:
            float[] r1 = new float[r4]
            float r5 = r7.getGradientPos0()
            r1[r3] = r5
            float r5 = r7.getGradientPos2()
            r1[r2] = r5
        L44:
            if (r8 == 0) goto L4c
            float[] r8 = r8.getDarkAlphas()
            if (r8 != 0) goto L94
        L4c:
            float[] r8 = new float[r4]
            float r7 = r7.getGradientAlpha0()
            r8[r3] = r7
            r7 = 1053609165(0x3ecccccd, float:0.4)
            r8[r2] = r7
            goto L94
        L5a:
            r1 = 3
            if (r8 == 0) goto L63
            float[] r5 = r8.getLightPositions()
            if (r5 != 0) goto L77
        L63:
            float[] r5 = new float[r1]
            float r6 = r7.getGradientPos0()
            r5[r3] = r6
            float r6 = r7.getGradientPos1()
            r5[r2] = r6
            float r6 = r7.getGradientPos2()
            r5[r4] = r6
        L77:
            if (r8 == 0) goto L7f
            float[] r8 = r8.getLightAlphas()
            if (r8 != 0) goto L93
        L7f:
            float[] r8 = new float[r1]
            float r1 = r7.getGradientAlpha0()
            r8[r3] = r1
            float r1 = r7.getGradientAlpha1()
            r8[r2] = r1
            float r7 = r7.getGradientAlpha2()
            r8[r4] = r7
        L93:
            r1 = r5
        L94:
            com.coui.appcompat.toolbar.GradientBackgroundDrawable r7 = new com.coui.appcompat.toolbar.GradientBackgroundDrawable
            r7.<init>(r0, r1, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.toolbar.AppBarBlurHelper.createGradientBackground(android.view.View):android.graphics.drawable.Drawable");
    }

    private final void ensureMaterialBlurWatcher(View view, Function1 function1) {
        assertMainThread();
        WeakHashMap<View, MaterialBlurWatcher> weakHashMap = blurWatchers;
        if (weakHashMap.containsKey(view)) {
            return;
        }
        MaterialBlurWatcher materialBlurWatcher = new MaterialBlurWatcher(view, function1);
        weakHashMap.put(view, materialBlurWatcher);
        materialBlurWatcher.install();
    }

    private final COUIFloatingScrollingViewBehavior findFloatingBehavior(COUIAppBarLayout cOUIAppBarLayout) {
        ViewParent parent = cOUIAppBarLayout.getParent();
        CoordinatorLayout coordinatorLayout = parent instanceof CoordinatorLayout ? (CoordinatorLayout) parent : null;
        if (coordinatorLayout == null) {
            return null;
        }
        int childCount = coordinatorLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if (childAt != cOUIAppBarLayout) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    continue;
                } else {
                    CoordinatorLayout.Behavior behavior = layoutParams2.getBehavior();
                    if (behavior instanceof COUIFloatingScrollingViewBehavior) {
                        return (COUIFloatingScrollingViewBehavior) behavior;
                    }
                }
            }
        }
        return null;
    }

    private final AppBarBlurOverlayView findOverlayInParent(COUIAppBarLayout cOUIAppBarLayout) {
        ViewParent parent = cOUIAppBarLayout.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AppBarBlurOverlayView) {
                return (AppBarBlurOverlayView) childAt;
            }
        }
        return null;
    }

    public static final AppBarBlurOverlayView getOverlayView(COUIAppBarLayout cOUIAppBarLayout) {
        return INSTANCE.findOverlayInParent(cOUIAppBarLayout);
    }

    private final AppBarBlurParams mergedParams(View view) {
        AppBarBlurParams appBarBlurParamsParams = params();
        GradientBlurConfig gradientBlurConfig = gradientBlurConfigs.get(view);
        if (gradientBlurConfig == null) {
            return appBarBlurParamsParams;
        }
        Float startBlurRadius = gradientBlurConfig.getStartBlurRadius();
        float fFloatValue = startBlurRadius != null ? startBlurRadius.floatValue() : appBarBlurParamsParams.getStartBlurRadius();
        Float endBlurRadius = gradientBlurConfig.getEndBlurRadius();
        float fFloatValue2 = endBlurRadius != null ? endBlurRadius.floatValue() : appBarBlurParamsParams.getEndBlurRadius();
        Float gradientBlurSpeed = gradientBlurConfig.getGradientBlurSpeed();
        return AppBarBlurParams.copy$default(appBarBlurParamsParams, fFloatValue, fFloatValue2, gradientBlurSpeed != null ? gradientBlurSpeed.floatValue() : appBarBlurParamsParams.getGradientBlurSpeed(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2040, null);
    }

    private final AppBarBlurParams params() {
        return AppBarBlurParamsExtKt.get(AppBarBlurParams.Companion);
    }

    public static final void refreshGradientBlurConfig(COUIAppBarLayout cOUIAppBarLayout) throws Resources.NotFoundException {
        INSTANCE.applyGradientBlurBackgroundAppBar(cOUIAppBarLayout);
    }

    public static final void refreshNormalBlurConfig(COUIAppBarLayout cOUIAppBarLayout) {
        INSTANCE.applyNormalBlurBackground(cOUIAppBarLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeBlurWatcherIfCurrent(View view, MaterialBlurWatcher materialBlurWatcher) {
        assertMainThread();
        WeakHashMap<View, MaterialBlurWatcher> weakHashMap = blurWatchers;
        if (weakHashMap.get(view) == materialBlurWatcher) {
            weakHashMap.remove(view);
        }
    }

    private final void removeMaterialBlurWatcherIfAny(View view) {
        assertMainThread();
        MaterialBlurWatcher materialBlurWatcherRemove = blurWatchers.remove(view);
        if (materialBlurWatcherRemove == null) {
            return;
        }
        materialBlurWatcherRemove.dispose();
    }

    private final int resolveBaseColor(View view, Integer num, Function0 function0) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (Color.alpha(iIntValue) != 0) {
                return iIntValue;
            }
        }
        return ((Number) function0.invoke()).intValue();
    }

    public static /* synthetic */ int resolveBaseColor$default(AppBarBlurHelper appBarBlurHelper, final View view, Integer num, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.coui.appcompat.toolbar.AppBarBlurHelper.resolveBaseColor.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Integer invoke() {
                    return Integer.valueOf(AppBarBlurHelper.INSTANCE.resolveSolidBackgroundColorOrPageFallback(view));
                }
            };
        }
        if (num != null) {
            int iIntValue = num.intValue();
            if (Color.alpha(iIntValue) != 0) {
                return iIntValue;
            }
        }
        return ((Number) function0.invoke()).intValue();
    }

    private final int resolvePageFallbackBackgroundColor(Context context) {
        Integer numWindowBackgroundOpaqueColor = windowBackgroundOpaqueColor(context);
        return numWindowBackgroundOpaqueColor != null ? numWindowBackgroundOpaqueColor.intValue() : COUIContextUtil.getAttrColor(context, R.attr.couiColorBackgroundWithCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int resolveSolidBackgroundColorOrPageFallback(View view) {
        ColorStateList fillColor;
        Drawable background = view.getBackground();
        if (background == null) {
            return resolvePageFallbackBackgroundColor(view.getContext());
        }
        Integer numTakeIfOpaque = takeIfOpaque(background instanceof ColorDrawable ? Integer.valueOf(((ColorDrawable) background).getColor()) : (!(background instanceof MaterialShapeDrawable) || (fillColor = ((MaterialShapeDrawable) background).getFillColor()) == null) ? null : Integer.valueOf(fillColor.getDefaultColor()));
        return numTakeIfOpaque != null ? numTakeIfOpaque.intValue() : resolvePageFallbackBackgroundColor(view.getContext());
    }

    private final void restoreAppBarAppearance(COUIAppBarLayout cOUIAppBarLayout) throws Resources.NotFoundException {
        assertMainThread();
        AppBarAppearanceRestoreState appBarAppearanceRestoreStateRemove = appBarAppearanceRestoreStates.remove(cOUIAppBarLayout);
        if (appBarAppearanceRestoreStateRemove == null) {
            return;
        }
        cOUIAppBarLayout.setBackground(appBarAppearanceRestoreStateRemove.getBackground());
        cOUIAppBarLayout.setTargetElevation(appBarAppearanceRestoreStateRemove.getTargetElevation());
    }

    public static final void setGradientBlurBgColor(int i) {
        gradientBlurBgColor = Integer.valueOf(i);
    }

    public static final void setGradientBlurConfig(View view, GradientBlurConfig gradientBlurConfig) {
        if (gradientBlurConfig != null) {
            gradientBlurConfigs.put(view, gradientBlurConfig);
        } else {
            gradientBlurConfigs.remove(view);
        }
    }

    public static final void setNormalBlurConfig(View view, NormalBlurConfig normalBlurConfig) {
        if (normalBlurConfig != null) {
            normalBlurConfigs.put(view, normalBlurConfig);
        } else {
            normalBlurConfigs.remove(view);
        }
    }

    public static final void setUpGradientBlurBackground(COUIAppBarLayout cOUIAppBarLayout) {
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.applyGradientBlurBackgroundAppBar(cOUIAppBarLayout);
        appBarBlurHelper.ensureMaterialBlurWatcher(cOUIAppBarLayout, new Function1() { // from class: com.coui.appcompat.toolbar.AppBarBlurHelper.setUpGradientBlurBackground.1
            public final void invoke(View view) throws Resources.NotFoundException {
                COUIAppBarLayout cOUIAppBarLayout2 = view instanceof COUIAppBarLayout ? (COUIAppBarLayout) view : null;
                if (cOUIAppBarLayout2 != null) {
                    AppBarBlurHelper.INSTANCE.applyGradientBlurBackgroundAppBar(cOUIAppBarLayout2);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException {
                invoke((View) obj);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void setUpNormalBlurBackground(COUIAppBarLayout cOUIAppBarLayout) {
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.applyNormalBlurBackground(cOUIAppBarLayout);
        appBarBlurHelper.ensureMaterialBlurWatcher(cOUIAppBarLayout, new Function1() { // from class: com.coui.appcompat.toolbar.AppBarBlurHelper.setUpNormalBlurBackground.1
            public final void invoke(View view) {
                COUIAppBarLayout cOUIAppBarLayout2 = view instanceof COUIAppBarLayout ? (COUIAppBarLayout) view : null;
                if (cOUIAppBarLayout2 != null) {
                    AppBarBlurHelper.INSTANCE.applyNormalBlurBackground(cOUIAppBarLayout2);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return Unit.INSTANCE;
            }
        });
    }

    private final boolean shouldEnableBlur() {
        COUIMaterialStateManager.INSTANCE.getClass();
        boolean z = COUIMaterialStateManager.MATERIAL_BLUR_ENABLE;
        if (!z && (COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3))) {
            Log.d(TAG, "Material blur disabled for lowAnim or blur settings off");
        }
        return z;
    }

    private final boolean supportsOplusViewBackgroundRenderEffect() {
        return COUIVersionUtil.checkOPlusViewSubSDK(33, 34);
    }

    private final void syncAppBarDividerWithMaterialBlur(COUIAppBarLayout cOUIAppBarLayout) {
        assertMainThread();
        COUIDividerAppBarLayout cOUIDividerAppBarLayout = cOUIAppBarLayout instanceof COUIDividerAppBarLayout ? (COUIDividerAppBarLayout) cOUIAppBarLayout : null;
        if (cOUIDividerAppBarLayout == null) {
            return;
        }
        boolean zShouldEnableBlur = shouldEnableBlur();
        cOUIDividerAppBarLayout.setBlurDividerSuppressed(zShouldEnableBlur);
        if (COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3)) {
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("Divider blur suppression=", ", userHasDivider=", zShouldEnableBlur);
            sbM.append(cOUIDividerAppBarLayout.hasDivider());
            sbM.append(" on ");
            sbM.append(cOUIAppBarLayout.getClass().getSimpleName());
            Log.d(TAG, sbM.toString());
        }
    }

    private final Integer takeIfOpaque(Integer num) {
        if (num == null || Color.alpha(num.intValue()) == 0) {
            return null;
        }
        return num;
    }

    public static final void updateGradientBlurFraction(View view, float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        float f2 = 1.0f - fCoerceIn;
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.applyGradientBackgroundFade(view, f2);
        if (appBarBlurHelper.shouldEnableBlur() && appBarBlurHelper.supportsOplusViewBackgroundRenderEffect()) {
            AppBarBlurParams appBarBlurParamsMergedParams = appBarBlurHelper.mergedParams(view);
            GradientBlurConfig gradientBlurConfig = gradientBlurConfigs.get(view);
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(OplusRenderEffect.createGradientBlurEffect(appBarBlurParamsMergedParams.getStartBlurRadius() * f2, appBarBlurParamsMergedParams.getEndBlurRadius() * f2, true, appBarBlurParamsMergedParams.getGradientBlurSpeed(), gradientBlurConfig != null ? gradientBlurConfig.getBlendMode() : 0, gradientBlurConfig != null ? gradientBlurConfig.getBlendC() : 0, gradientBlurConfig != null ? gradientBlurConfig.getMixC() : 0), view);
            if (COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Gradient blur updated: fraction=" + fCoerceIn + ", blurFactor=" + f2);
            }
        }
    }

    private final Integer windowBackgroundOpaqueColor(Context context) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(android.R.attr.windowBackground, typedValue, true)) {
            return null;
        }
        int i = typedValue.type;
        if (28 <= i && i < 32) {
            return takeIfOpaque(Integer.valueOf(typedValue.data));
        }
        int i2 = typedValue.resourceId;
        if (i2 != 0) {
            try {
                Drawable drawable = AppCompatResources.getDrawable(context, i2);
                if (drawable instanceof ColorDrawable) {
                    return takeIfOpaque(Integer.valueOf(((ColorDrawable) drawable).getColor()));
                }
            } catch (Resources.NotFoundException e) {
                Log.w(TAG, "windowBackgroundOpaqueColor: resource not found, resId=" + typedValue.resourceId, e);
            } catch (IllegalArgumentException e2) {
                Log.w(TAG, "windowBackgroundOpaqueColor: illegal argument, resId=" + typedValue.resourceId, e2);
            }
        }
        return null;
    }

    public static final void setUpGradientBlurBackground(View view) {
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.applyGradientBlurBackgroundPlain(view);
        appBarBlurHelper.ensureMaterialBlurWatcher(view, new Function1() { // from class: com.coui.appcompat.toolbar.AppBarBlurHelper.setUpGradientBlurBackground.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(View view2) {
                AppBarBlurHelper.INSTANCE.applyGradientBlurBackgroundPlain(view2);
            }
        });
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NormalBlurConfig {
        private final Float backgroundAlphaFraction;
        private final Integer bgColor;
        private final Float blurRadiusPx;

        public /* synthetic */ NormalBlurConfig(Float f, Float f2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : f, (i & 2) != 0 ? null : f2, (i & 4) != 0 ? null : num);
        }

        public static /* synthetic */ NormalBlurConfig copy$default(NormalBlurConfig normalBlurConfig, Float f, Float f2, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                f = normalBlurConfig.blurRadiusPx;
            }
            if ((i & 2) != 0) {
                f2 = normalBlurConfig.backgroundAlphaFraction;
            }
            if ((i & 4) != 0) {
                num = normalBlurConfig.bgColor;
            }
            return normalBlurConfig.copy(f, f2, num);
        }

        public final Float component1() {
            return this.blurRadiusPx;
        }

        public final Float component2() {
            return this.backgroundAlphaFraction;
        }

        public final Integer component3() {
            return this.bgColor;
        }

        public final NormalBlurConfig copy(Float f, Float f2, Integer num) {
            return new NormalBlurConfig(f, f2, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NormalBlurConfig)) {
                return false;
            }
            NormalBlurConfig normalBlurConfig = (NormalBlurConfig) obj;
            return Intrinsics.areEqual((Object) this.blurRadiusPx, (Object) normalBlurConfig.blurRadiusPx) && Intrinsics.areEqual((Object) this.backgroundAlphaFraction, (Object) normalBlurConfig.backgroundAlphaFraction) && Intrinsics.areEqual(this.bgColor, normalBlurConfig.bgColor);
        }

        public final Float getBackgroundAlphaFraction() {
            return this.backgroundAlphaFraction;
        }

        public final Integer getBgColor() {
            return this.bgColor;
        }

        public final Float getBlurRadiusPx() {
            return this.blurRadiusPx;
        }

        public int hashCode() {
            Float f = this.blurRadiusPx;
            int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
            Float f2 = this.backgroundAlphaFraction;
            int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
            Integer num = this.bgColor;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "NormalBlurConfig(blurRadiusPx=" + this.blurRadiusPx + ", backgroundAlphaFraction=" + this.backgroundAlphaFraction + ", bgColor=" + this.bgColor + ')';
        }

        public NormalBlurConfig(Float f, Float f2, Integer num) {
            this.blurRadiusPx = f;
            this.backgroundAlphaFraction = f2;
            this.bgColor = num;
        }

        public NormalBlurConfig() {
            this(null, null, null, 7, null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GradientBlurConfig {
        private final int blendC;
        private final int blendMode;
        private final float[] darkAlphas;
        private final float[] darkPositions;
        private final Float endBlurRadius;
        private final Float gradientBlurSpeed;
        private final float[] lightAlphas;
        private final float[] lightPositions;
        private final int mixC;
        private final Float startBlurRadius;

        public GradientBlurConfig(Float f, Float f2, Float f3, int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
            this.startBlurRadius = f;
            this.endBlurRadius = f2;
            this.gradientBlurSpeed = f3;
            this.blendMode = i;
            this.blendC = i2;
            this.mixC = i3;
            this.lightPositions = fArr;
            this.lightAlphas = fArr2;
            this.darkPositions = fArr3;
            this.darkAlphas = fArr4;
            if (!(fArr == null && fArr2 == null) && (fArr == null || fArr2 == null || fArr.length != fArr2.length)) {
                Path$$ExternalSyntheticBUOutline0.m("lightPositions and lightAlphas must be both null or both non-null with the same length");
                throw null;
            }
            if (fArr3 == null && fArr4 == null) {
                return;
            }
            if (fArr3 == null || fArr4 == null || fArr3.length != fArr4.length) {
                Path$$ExternalSyntheticBUOutline0.m("darkPositions and darkAlphas must be both null or both non-null with the same length");
                throw null;
            }
        }

        public static /* synthetic */ GradientBlurConfig copy$default(GradientBlurConfig gradientBlurConfig, Float f, Float f2, Float f3, int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                f = gradientBlurConfig.startBlurRadius;
            }
            if ((i4 & 2) != 0) {
                f2 = gradientBlurConfig.endBlurRadius;
            }
            if ((i4 & 4) != 0) {
                f3 = gradientBlurConfig.gradientBlurSpeed;
            }
            if ((i4 & 8) != 0) {
                i = gradientBlurConfig.blendMode;
            }
            if ((i4 & 16) != 0) {
                i2 = gradientBlurConfig.blendC;
            }
            if ((i4 & 32) != 0) {
                i3 = gradientBlurConfig.mixC;
            }
            if ((i4 & 64) != 0) {
                fArr = gradientBlurConfig.lightPositions;
            }
            if ((i4 & 128) != 0) {
                fArr2 = gradientBlurConfig.lightAlphas;
            }
            if ((i4 & 256) != 0) {
                fArr3 = gradientBlurConfig.darkPositions;
            }
            if ((i4 & 512) != 0) {
                fArr4 = gradientBlurConfig.darkAlphas;
            }
            float[] fArr5 = fArr3;
            float[] fArr6 = fArr4;
            float[] fArr7 = fArr;
            float[] fArr8 = fArr2;
            int i5 = i2;
            int i6 = i3;
            return gradientBlurConfig.copy(f, f2, f3, i, i5, i6, fArr7, fArr8, fArr5, fArr6);
        }

        public final Float component1() {
            return this.startBlurRadius;
        }

        public final float[] component10() {
            return this.darkAlphas;
        }

        public final Float component2() {
            return this.endBlurRadius;
        }

        public final Float component3() {
            return this.gradientBlurSpeed;
        }

        public final int component4() {
            return this.blendMode;
        }

        public final int component5() {
            return this.blendC;
        }

        public final int component6() {
            return this.mixC;
        }

        public final float[] component7() {
            return this.lightPositions;
        }

        public final float[] component8() {
            return this.lightAlphas;
        }

        public final float[] component9() {
            return this.darkPositions;
        }

        public final GradientBlurConfig copy(Float f, Float f2, Float f3, int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
            return new GradientBlurConfig(f, f2, f3, i, i2, i3, fArr, fArr2, fArr3, fArr4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GradientBlurConfig)) {
                return false;
            }
            GradientBlurConfig gradientBlurConfig = (GradientBlurConfig) obj;
            return Intrinsics.areEqual((Object) this.startBlurRadius, (Object) gradientBlurConfig.startBlurRadius) && Intrinsics.areEqual((Object) this.endBlurRadius, (Object) gradientBlurConfig.endBlurRadius) && Intrinsics.areEqual((Object) this.gradientBlurSpeed, (Object) gradientBlurConfig.gradientBlurSpeed) && this.blendMode == gradientBlurConfig.blendMode && this.blendC == gradientBlurConfig.blendC && this.mixC == gradientBlurConfig.mixC && Intrinsics.areEqual(this.lightPositions, gradientBlurConfig.lightPositions) && Intrinsics.areEqual(this.lightAlphas, gradientBlurConfig.lightAlphas) && Intrinsics.areEqual(this.darkPositions, gradientBlurConfig.darkPositions) && Intrinsics.areEqual(this.darkAlphas, gradientBlurConfig.darkAlphas);
        }

        public final int getBlendC() {
            return this.blendC;
        }

        public final int getBlendMode() {
            return this.blendMode;
        }

        public final float[] getDarkAlphas() {
            return this.darkAlphas;
        }

        public final float[] getDarkPositions() {
            return this.darkPositions;
        }

        public final Float getEndBlurRadius() {
            return this.endBlurRadius;
        }

        public final Float getGradientBlurSpeed() {
            return this.gradientBlurSpeed;
        }

        public final float[] getLightAlphas() {
            return this.lightAlphas;
        }

        public final float[] getLightPositions() {
            return this.lightPositions;
        }

        public final int getMixC() {
            return this.mixC;
        }

        public final Float getStartBlurRadius() {
            return this.startBlurRadius;
        }

        public int hashCode() {
            Float f = this.startBlurRadius;
            int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
            Float f2 = this.endBlurRadius;
            int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
            Float f3 = this.gradientBlurSpeed;
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.mixC, MonoSpline$$ExternalSyntheticOutline0.m(this.blendC, MonoSpline$$ExternalSyntheticOutline0.m(this.blendMode, (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31, 31), 31), 31);
            float[] fArr = this.lightPositions;
            int iHashCode3 = (iM + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31;
            float[] fArr2 = this.lightAlphas;
            int iHashCode4 = (iHashCode3 + (fArr2 == null ? 0 : Arrays.hashCode(fArr2))) * 31;
            float[] fArr3 = this.darkPositions;
            int iHashCode5 = (iHashCode4 + (fArr3 == null ? 0 : Arrays.hashCode(fArr3))) * 31;
            float[] fArr4 = this.darkAlphas;
            return iHashCode5 + (fArr4 != null ? Arrays.hashCode(fArr4) : 0);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("GradientBlurConfig(startBlurRadius=");
            sb.append(this.startBlurRadius);
            sb.append(", endBlurRadius=");
            sb.append(this.endBlurRadius);
            sb.append(", gradientBlurSpeed=");
            sb.append(this.gradientBlurSpeed);
            sb.append(", blendMode=");
            sb.append(this.blendMode);
            sb.append(", blendC=");
            sb.append(this.blendC);
            sb.append(", mixC=");
            sb.append(this.mixC);
            sb.append(", lightPositions=");
            PathSegment$$ExternalSyntheticOutline0.m(this.lightPositions, sb, ", lightAlphas=");
            PathSegment$$ExternalSyntheticOutline0.m(this.lightAlphas, sb, ", darkPositions=");
            PathSegment$$ExternalSyntheticOutline0.m(this.darkPositions, sb, ", darkAlphas=");
            sb.append(Arrays.toString(this.darkAlphas));
            sb.append(')');
            return sb.toString();
        }

        public GradientBlurConfig() {
            this(null, null, null, 0, 0, 0, null, null, null, null, Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY, null);
        }

        public /* synthetic */ GradientBlurConfig(Float f, Float f2, Float f3, int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? null : f, (i4 & 2) != 0 ? null : f2, (i4 & 4) != 0 ? null : f3, (i4 & 8) != 0 ? 0 : i, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? null : fArr, (i4 & 128) != 0 ? null : fArr2, (i4 & 256) != 0 ? null : fArr3, (i4 & 512) != 0 ? null : fArr4);
        }
    }
}
