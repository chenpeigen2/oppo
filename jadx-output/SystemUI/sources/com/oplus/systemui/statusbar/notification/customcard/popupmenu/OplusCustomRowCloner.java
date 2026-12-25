package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.tracing.Trace;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomRowCloner implements OplusCustomViewCloner {
    public static final Companion Companion = new Companion();
    private static final COUIInEaseInterpolator INTERPOLATOR = new COUIInEaseInterpolator();
    private static final String TAG = "OplusCustomRowCloner";
    private final Context contextInner;
    public int menuContentWidth;
    public int menuHorizontalMargin;
    public final float radius;
    private final Lazy smoothCornerV2OutlineProvider$delegate;
    public final float weight;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusCustomRowCloner(Context context, WindowManager windowManager) throws Resources.NotFoundException {
        this.contextInner = context;
        this.windowManager = windowManager;
        this.menuContentWidth = context.getResources().getDimensionPixelOffset(R.dimen.notification_popup_menu_width);
        this.menuHorizontalMargin = context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_margin_horizontal);
        context.getResources().getColor(R.color.card_background_color_no_blur);
        this.radius = context.getResources().getDimension(R.dimen.round_corner_card_radius);
        this.weight = context.getResources().getFloat(R.dimen.round_corner_card_weight);
        OplusCustomRowCloner$$ExternalSyntheticLambda0 oplusCustomRowCloner$$ExternalSyntheticLambda0 = new OplusCustomRowCloner$$ExternalSyntheticLambda0();
        oplusCustomRowCloner$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.smoothCornerV2OutlineProvider$delegate = LazyKt__LazyJVMKt.lazy(oplusCustomRowCloner$$ExternalSyntheticLambda0);
    }

    public static final int access$cloneBgIfNeeded$lambda$8$windowHeight(OplusCustomRowCloner oplusCustomRowCloner) {
        Rect bounds;
        WindowMetrics currentWindowMetrics = oplusCustomRowCloner.windowManager.getCurrentWindowMetrics();
        if (currentWindowMetrics == null || (bounds = currentWindowMetrics.getBounds()) == null) {
            return 0;
        }
        return bounds.height();
    }

    public static ValueAnimator clipRound(OplusCustomViewRoundClipView oplusCustomViewRoundClipView, int i, int i2, float f, float f2) {
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        int clipTopAmount = oplusCustomViewRoundClipView.getClipTopAmount();
        int clipBottomAmount = oplusCustomViewRoundClipView.getClipBottomAmount();
        float topCornerRadius = oplusCustomViewRoundClipView.getTopCornerRadius();
        float bottomCornerRadius = oplusCustomViewRoundClipView.getBottomCornerRadius();
        OplusCustomRowCloner$clipRound$1$1 oplusCustomRowCloner$clipRound$1$1 = new OplusCustomRowCloner$clipRound$1$1();
        oplusCustomRowCloner$clipRound$1$1.$view = oplusCustomViewRoundClipView;
        oplusCustomRowCloner$clipRound$1$1.$startClipTopAmount = clipTopAmount;
        oplusCustomRowCloner$clipRound$1$1.$clipTopAmount = i;
        oplusCustomRowCloner$clipRound$1$1.$startClipBottomAmount = clipBottomAmount;
        oplusCustomRowCloner$clipRound$1$1.$clipBottomAmount = i2;
        oplusCustomRowCloner$clipRound$1$1.$startTopCornerRadius = topCornerRadius;
        oplusCustomRowCloner$clipRound$1$1.$topCornerRadius = f;
        oplusCustomRowCloner$clipRound$1$1.$startBottomCornerRadius = bottomCornerRadius;
        oplusCustomRowCloner$clipRound$1$1.$bottomCornerRadius = f2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusCustomRowCloner$clipRound$1$1);
        return valueAnimatorOfFloat;
    }

    public static void cloneContent(View view, CloneContentView cloneContentView, String str) {
        Object objM10817constructorimpl;
        try {
            Trace.beginSection("capture view ".concat(str));
            RenderNode renderNode = new RenderNode("Bitmap CloneContent ".concat(str));
            renderNode.setPosition(0, 0, view.getWidth(), view.getHeight());
            RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
            OplusCustomRow oplusCustomRow = view instanceof OplusCustomRow ? (OplusCustomRow) view : null;
            if (oplusCustomRow != null) {
                oplusCustomRow.setSkipNotificationSpotLightForCapture(true);
            }
            try {
                view.draw(recordingCanvasBeginRecording);
                renderNode.endRecording();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Bitmap bitmapCreateHardwareBitmap = HardwareRenderer.createHardwareBitmap(renderNode, view.getWidth(), view.getHeight());
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusCustomRowCloner-->".concat("createHardwareBitmap speed " + jCurrentTimeMillis2 + " ms"));
                }
                cloneContentView.setImageBitmap(bitmapCreateHardwareBitmap);
                android.os.Trace.endSection();
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } finally {
                if (oplusCustomRow != null) {
                    oplusCustomRow.setSkipNotificationSpotLightForCapture(false);
                }
            }
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, str + ".cloneContent: onFailure " + thM10818exceptionOrNullimpl, null, 8);
        }
    }

    public static Pair getLocation(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return new Pair(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewOutlineProvider getSmoothCornerV2OutlineProvider() {
        return (ViewOutlineProvider) this.smoothCornerV2OutlineProvider$delegate.getValue();
    }

    public void animateTo(View view, View view2) {
        float fIntValue;
        float f;
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        int iHeight;
        if (!(view instanceof OplusCustomViewRoundClipView) || !(view2 instanceof OplusCustomRow)) {
            Pair location = getLocation(view2);
            int iIntValue = isRtl() ? ((Number) location.getFirst()).intValue() + view.getMeasuredWidth() + (-windowWidth()) : ((Number) location.getFirst()).intValue();
            if (view2.isAttachedToWindow()) {
                fIntValue = ((Number) location.getSecond()).intValue();
            } else {
                fIntValue = -view.getHeight();
                iIntValue = (int) view.getTranslationX();
            }
            view.animate().setDuration(400L).setInterpolator(INTERPOLATOR).translationX(iIntValue).translationY(fIntValue).alpha(0.88f).start();
            return;
        }
        int iIntValue2 = ((Number) getLocation(view2).component2()).intValue();
        OplusCustomRow oplusCustomRow = (OplusCustomRow) view2;
        if (oplusCustomRow.isAttachedToWindow()) {
            OplusCustomViewRoundClipView oplusCustomViewRoundClipView = (OplusCustomViewRoundClipView) view;
            if (oplusCustomViewRoundClipView.getHeight() == oplusCustomRow.getActualHeight()) {
                f = iIntValue2;
            } else if (iIntValue2 <= oplusCustomViewRoundClipView.getTranslationY() || (currentWindowMetrics = this.windowManager.getCurrentWindowMetrics()) == null || (bounds = currentWindowMetrics.getBounds()) == null) {
                int height = oplusCustomViewRoundClipView.getHeight();
                f = -height;
            } else {
                iHeight = bounds.height();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(400L);
            animatorSet.setInterpolator(INTERPOLATOR);
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f), clipRound((OplusCustomViewRoundClipView) view, oplusCustomRow.getClipTopAmount(), oplusCustomRow.getClipBottomAmount(), oplusCustomRow.getTopCornerRadius(), oplusCustomRow.getBottomCornerRadius()));
            animatorSet.start();
        }
        iHeight = view.getLocationOnScreen()[1];
        f = iHeight;
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(400L);
        animatorSet2.setInterpolator(INTERPOLATOR);
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f), clipRound((OplusCustomViewRoundClipView) view, oplusCustomRow.getClipTopAmount(), oplusCustomRow.getClipBottomAmount(), oplusCustomRow.getTopCornerRadius(), oplusCustomRow.getBottomCornerRadius()));
        animatorSet2.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00fb A[PHI: r8
  0x00fb: PHI (r8v7 float) = (r8v6 float), (r8v9 float) binds: [B:25:0x0102, B:22:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v7, types: [T, android.widget.FrameLayout] */
    @Override // com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomViewCloner
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object clone(android.view.View r20, com.oplusos.systemui.common.blurability.ViewBlurProxy r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomRowCloner.clone(android.view.View, com.oplusos.systemui.common.blurability.ViewBlurProxy, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void clonePosition(OplusCustomViewRoundClipView oplusCustomViewRoundClipView, View view) {
        float measuredWidth;
        float measuredWidth2;
        float scaleX;
        int iIntValue = ((Number) getLocation(view).component1()).intValue();
        oplusCustomViewRoundClipView.setTranslationY(((Number) r0.component2()).intValue() - (((1.0f - view.getScaleY()) * view.getMeasuredHeight()) / 2.0f));
        if (isRtl()) {
            measuredWidth = view.getMeasuredWidth() + (-windowWidth()) + iIntValue;
            measuredWidth2 = view.getMeasuredWidth();
            scaleX = view.getScaleX();
        } else {
            measuredWidth = iIntValue;
            measuredWidth2 = view.getMeasuredWidth();
            scaleX = view.getScaleX();
        }
        oplusCustomViewRoundClipView.setTranslationX(measuredWidth - (((1.0f - scaleX) * measuredWidth2) / 2.0f));
    }

    public final boolean isRtl() {
        Configuration configuration;
        Resources resources = this.contextInner.getResources();
        return (resources == null || (configuration = resources.getConfiguration()) == null || configuration.getLayoutDirection() != 1) ? false : true;
    }

    @Override // com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomViewCloner
    public void onConfigChanged(Configuration configuration) {
        this.menuContentWidth = this.contextInner.getResources().getDimensionPixelOffset(R.dimen.notification_popup_menu_width);
        this.menuHorizontalMargin = this.contextInner.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_margin_horizontal);
    }

    public final int windowWidth() {
        Rect bounds;
        WindowMetrics currentWindowMetrics = this.windowManager.getCurrentWindowMetrics();
        if (currentWindowMetrics == null || (bounds = currentWindowMetrics.getBounds()) == null) {
            return 0;
        }
        return bounds.width();
    }
}
