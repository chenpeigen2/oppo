package com.oplus.systemui.statusbar.notification.row;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.app.Notification;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.posteffect.BlurDrawable;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplus.systemui.notification.aod.notification.NotificationAodTransition;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import com.oplus.systemui.notification.blur.NotificationPlatFormBlurParamsManager;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.notification.material.HeadsUpShadowEdgeController;
import com.oplus.systemui.notification.row.NotificationMenuRowProviderKt;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor;
import com.oplus.systemui.notification.row.stacking.KeyguardStackingBackgroundControl;
import com.oplus.systemui.statusbar.notification.OplusRoundImageDrawable;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.DebugToolKt;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.platformblur.MultiPlatformBlurHelper;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationBackgroundViewExtImp extends NotificationBackgroundViewExt {
    public static final Companion Companion = new Companion();
    private final RectF aodBounds;
    public float appearTranslation;
    public int clickAlpha;
    private Drawable clickEffectDrawable;
    public int clipBottom;
    public float clipBottomRadius;
    public int clipLeft;
    public int clipRight;
    public int clipTop;
    public float clipTopRadius;
    private final Path customRowClipPath;
    private NotificationEntry entry;
    private final KeyguardStackingBackgroundControl keyguardStackingBackgroundControl;
    public int lastBlurEffectHeight;
    public int lastBlurEffectWidth;
    private final Paint layerPaint;
    private final Lazy materialColorDrawable$delegate;
    public final MaterialColorManager materialColorManager;
    private final String nameForNormal;
    public final NotificationAodTransition notificationAodTransition;
    private NotificationBlurMode notificationBlurMode;
    private final Lazy notificationMaterialColorEx$delegate;
    private Drawable oplusColorBg;
    private OplusRoundImageDrawable oplusMcsBg;
    public final OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor;
    public final OplusPanoramicAodRepository oplusPanoramicAodRepository;
    public final boolean oplusStyle;
    private Drawable panoramicAodDrawable;
    private HeadsUpShadowEdgeController shadowEdgeController;
    public int stackedNotificationMaskColor;
    public float stackedProgress;
    private Drawable tempDrawable;
    public final ViewBlurManager viewBlurManager;
    private ViewBlurProxy viewBlurProxy;
    private Drawable zoomAppIcon;
    public final int zoomAppIconHeight;
    public final int zoomAppIconWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp$dump$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ IndentingPrintWriter $pw;
        public /* synthetic */ NotificationBackgroundViewExtImp this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.$pw.println("viewBlurProxy: " + this.this$0.getViewBlurProxy());
            NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = this.this$0;
            if (notificationBackgroundViewExtImp.bgView != null) {
                this.$pw.println("bgView.actualHeight: " + notificationBackgroundViewExtImp.getBgView().getActualHeight());
                this.$pw.println("bgView.actualWidth: " + this.this$0.getBgView().getActualWidth());
                this.$pw.println("clipLeft: " + this.this$0.getClipLeft());
                this.$pw.println("clipRight: " + this.this$0.getClipRight());
                this.$pw.println("appearTranslation: " + this.this$0.getAppearTranslation());
                this.$pw.println("bgView.mClipTopAmount: " + this.this$0.getBgView().mClipTopAmount);
                this.$pw.println("bgView.mClipBottomAmount: " + this.this$0.getBgView().mClipBottomAmount);
                ExpandHelper$$ExternalSyntheticOutline0.m("bgView.mExpandAnimationRunning: ", this.this$0.getBgView().mExpandAnimationRunning, this.$pw);
                this.$pw.println("mKeyguardStackingBackgroundControl.targetProgress: " + this.this$0.getKeyguardStackingBackgroundControl().getTargetProgress());
                Drawable panoramicAodDrawable = this.this$0.getPanoramicAodDrawable();
                if (panoramicAodDrawable != null) {
                    this.$pw.println("has aod drawable,alpha=" + panoramicAodDrawable.getAlpha());
                }
                this.$pw.println("notificationBlurMode:" + this.this$0.notificationBlurMode);
            }
        }
    }

    /* renamed from: $r8$lambda$BlTD-Wm-etZMMJD5VgreLhtr3q4, reason: not valid java name */
    public static Unit m10585$r8$lambda$BlTDWmetZMMJD5VgreLhtr3q4(NotificationBackgroundViewExtImp notificationBackgroundViewExtImp) {
        NotificationEntry notificationEntry;
        ExpandableNotificationRow row;
        if (notificationBackgroundViewExtImp.oplusPanoramicAodRepository.getPanoramicAodProgress() == 1.0f && (notificationEntry = notificationBackgroundViewExtImp.entry) != null && (row = notificationEntry.getRow()) != null) {
            notificationBackgroundViewExtImp.notificationAodTransition.notifyDataChanged(row, "aodStateError");
        }
        return Unit.INSTANCE;
    }

    public NotificationBackgroundViewExtImp(Context context) {
        super(context);
        this.nameForNormal = context.getResources().getString(R.string.notification_bg_normal_name);
        this.aodBounds = new RectF();
        this.layerPaint = new Paint();
        OplusPanoramicAodRepository oplusPanoramicAodRepository = (OplusPanoramicAodRepository) DependencyEx.sDependency.getDependency(OplusPanoramicAodRepository.class);
        this.oplusPanoramicAodRepository = oplusPanoramicAodRepository;
        this.notificationAodTransition = (NotificationAodTransition) DependencyEx.sDependency.getDependency(NotificationAodTransition.class);
        this.notificationMaterialColorEx$delegate = LazyKt__LazyJVMKt.lazy(new NotificationBackgroundViewExtImp$$ExternalSyntheticLambda1());
        NotificationBackgroundViewExtImp$$ExternalSyntheticLambda2 notificationBackgroundViewExtImp$$ExternalSyntheticLambda2 = new NotificationBackgroundViewExtImp$$ExternalSyntheticLambda2(0);
        notificationBackgroundViewExtImp$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardStackingBackgroundControl = new KeyguardStackingBackgroundControl(context, oplusPanoramicAodRepository, notificationBackgroundViewExtImp$$ExternalSyntheticLambda2);
        this.oplusStyle = true;
        this.viewBlurManager = (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
        this.materialColorManager = (MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class);
        this.oplusNotificationOverlayInteractor = (OplusNotificationOverlayInteractor) DependencyEx.sDependency.getDependency(OplusNotificationOverlayInteractor.class);
        this.lastBlurEffectWidth = -1;
        this.lastBlurEffectHeight = -1;
        this.zoomAppIconWidth = context.getResources().getDimensionPixelSize(R.dimen.notification_zoom_appicon_width);
        this.zoomAppIconHeight = context.getResources().getDimensionPixelSize(R.dimen.notification_zoom_appicon_height);
        NotificationBackgroundViewExtImp$$ExternalSyntheticLambda2 notificationBackgroundViewExtImp$$ExternalSyntheticLambda22 = new NotificationBackgroundViewExtImp$$ExternalSyntheticLambda2(1);
        notificationBackgroundViewExtImp$$ExternalSyntheticLambda22.f$0 = context;
        VarHandle.storeStoreFence();
        this.materialColorDrawable$delegate = LazyKt__LazyJVMKt.lazy(notificationBackgroundViewExtImp$$ExternalSyntheticLambda22);
        this.customRowClipPath = new Path();
    }

    private final Drawable getMaterialColorDrawable() {
        return (Drawable) this.materialColorDrawable$delegate.getValue();
    }

    private final NotificationMaterialColorEx getNotificationMaterialColorEx() {
        return (NotificationMaterialColorEx) this.notificationMaterialColorEx$delegate.getValue();
    }

    private final void setIconAlpha(float f) {
        Drawable drawable = this.zoomAppIcon;
        if (drawable == null || drawable == null) {
            return;
        }
        drawable.setAlpha(MathKt.roundToInt(f * 255.0f));
    }

    private final void setZoomRadiusForOplusDrawable(Drawable drawable) {
        if (getBgView().getParent() instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getBgView().getParent();
            if (expandableNotificationRow.mRowEx.getIsZoomAnimating() && (drawable instanceof BackgroundBlurDrawable)) {
                ((BackgroundBlurDrawable) drawable).setCornerRadius(expandableNotificationRow.mRowEx.getZoomTopRadius(), expandableNotificationRow.mRowEx.getZoomTopRadius(), expandableNotificationRow.mRowEx.getZoomBottomRadius(), expandableNotificationRow.mRowEx.getZoomBottomRadius());
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void calculateAndDrawIcon(NotificationBackgroundView notificationBackgroundView, Canvas canvas) {
        if (this.zoomAppIcon == null) {
            return;
        }
        NotificationBackgroundView bgView = getBgView();
        int width = (int) ((notificationBackgroundView.getWidth() - notificationBackgroundView.getActualWidth()) / 2.0f);
        int actualWidth = notificationBackgroundView.getActualWidth() + width;
        int actualHeight = notificationBackgroundView.getActualHeight();
        if (bgView.mBottomIsRounded && bgView.mBottomAmountClips && !bgView.mExpandAnimationRunning) {
            actualHeight -= bgView.mClipBottomAmount;
        }
        setIconBounds(notificationBackgroundView, width, 0, actualWidth, actualHeight);
        drawIcon(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ad  */
    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r32, android.graphics.drawable.Drawable r33) {
        /*
            Method dump skipped, instructions count: 1279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp.draw(android.graphics.Canvas, android.graphics.drawable.Drawable):void");
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void drawClickEffectIfNeed(int i, int i2, int i3, int i4, Canvas canvas) {
        Drawable drawable;
        OplusRoundImageDrawable oplusRoundImageDrawable = this.oplusMcsBg;
        if (oplusRoundImageDrawable != null) {
            oplusRoundImageDrawable.setNightMode(getNotificationMaterialColorEx().getCurrentMaterialColor().getValue() != MaterialColorMode.NORMAL_LIGHT);
            oplusRoundImageDrawable.setInitSize(getBgView().getWidth(), getBgView().getActualHeight());
            oplusRoundImageDrawable.setBounds(i, i2, i3, i4);
            if (canvas != null) {
                oplusRoundImageDrawable.draw(canvas);
            }
        }
        Drawable drawable2 = this.clickEffectDrawable;
        if (drawable2 != null) {
            drawable2.setBounds(i, i2, i3, i4);
            drawable2.setAlpha(this.clickAlpha);
            if (canvas == null || (drawable = this.clickEffectDrawable) == null) {
                return;
            }
            drawable.draw(canvas);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void drawIcon(Canvas canvas) {
        Drawable drawable = this.zoomAppIcon;
        if (drawable == null || drawable == null) {
            return;
        }
        drawable.draw(canvas);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$pw = indentingPrintWriterAsIndenting;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, anonymousClass1);
    }

    public final float getAppearTranslation() {
        return this.appearTranslation;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public int getClickEffectAlpha() {
        return this.clickAlpha;
    }

    public final int getClipBottom() {
        return this.clipBottom;
    }

    public final float getClipBottomRadius() {
        return this.clipBottomRadius;
    }

    public final int getClipLeft() {
        return this.clipLeft;
    }

    public final int getClipRight() {
        return this.clipRight;
    }

    public final int getClipTop() {
        return this.clipTop;
    }

    public final float getClipTopRadius() {
        return this.clipTopRadius;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public boolean getGlobalVisibleRect(Rect rect, Point point) {
        int width = getBgView().getWidth();
        int actualHeight = getBgView().getActualHeight();
        if (width <= 0 || actualHeight <= 0) {
            return false;
        }
        rect.set(0, 0, width, actualHeight);
        if (point != null) {
            point.set(-getBgView().getScrollX(), -getBgView().getScrollY());
        }
        return getBgView().getParent() == null || getBgView().getParent().getChildVisibleRect(getBgView(), rect, point);
    }

    public final KeyguardStackingBackgroundControl getKeyguardStackingBackgroundControl() {
        return this.keyguardStackingBackgroundControl;
    }

    public final Drawable getOplusColorBg() {
        return this.oplusColorBg;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public boolean getOplusStyle() {
        return this.oplusStyle;
    }

    public final Drawable getPanoramicAodDrawable() {
        if (this.oplusPanoramicAodRepository.getPanoramicAodProgress() == 0.0f) {
            return null;
        }
        return this.panoramicAodDrawable;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public int getStackedNotificationMaskColor() {
        return this.stackedNotificationMaskColor;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public float getStackedProgress() {
        return this.stackedProgress;
    }

    public final int getStackedType() {
        return this.keyguardStackingBackgroundControl.getTargetType();
    }

    public final Drawable getTempDrawable() {
        return this.tempDrawable;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public ViewBlurProxy getViewBlurProxy() {
        return this.viewBlurProxy;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public final void init() {
        Drawable drawableMutate;
        Drawable drawable = getContext().getDrawable(R.drawable.notification_click_effect_bg);
        Drawable drawable2 = this.clickEffectDrawable;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        getBgView().unscheduleDrawable(this.clickEffectDrawable);
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            drawableMutate = null;
        } else {
            drawableMutate.setCallback(getBgView());
            if (drawableMutate instanceof RippleDrawable) {
                ((RippleDrawable) drawableMutate).setForceSoftware(true);
            }
            Drawable drawable3 = this.clickEffectDrawable;
            if ((drawable3 instanceof LayerDrawable) && !(((LayerDrawable) drawable3).getDrawable(0) instanceof BackgroundBlurDrawable)) {
                Drawable drawable4 = ((LayerDrawable) this.clickEffectDrawable).getDrawable(0);
                GradientDrawable gradientDrawable = drawable4 instanceof GradientDrawable ? (GradientDrawable) drawable4 : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadii(getBgView().mCornerRadii);
                }
            }
        }
        this.clickEffectDrawable = drawableMutate;
        getBgView().invalidate();
        Drawable smoothDrawable = SmoothRoundExKt.getSmoothDrawable(getContext(), R.color.notification_material_background_color_compass);
        this.oplusColorBg = smoothDrawable;
        if (smoothDrawable != null) {
            smoothDrawable.setTint(getStackedNotificationMaskColor());
        }
        setViewBlurProxy(this.viewBlurManager.getBlurProxyForView(getBgView()));
        this.keyguardStackingBackgroundControl.setViewBlurProxy(getViewBlurProxy());
        this.keyguardStackingBackgroundControl.setBackgroundView(getBgView());
        if (this.oplusPanoramicAodRepository.getPanoramicAodProgress() == 0.0f) {
            this.panoramicAodDrawable = null;
        }
    }

    public final void logOnActualSizeSkip(int i, int i2, String str) {
        String name = this.bgView != null ? DebugToolKt.getName(getBgView(), false) : "uninitialized";
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "[onActualSizeChanged] skip: ", str, ", w=", ", h=");
            sbM4621m.append(i2);
            sbM4621m.append(", view=");
            sbM4621m.append(name);
            Log.d("SystemUi--Notification", "NotificationBackgroundViewExt-->".concat(sbM4621m.toString()));
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public final boolean noColorized() {
        NotificationEntry notificationEntry;
        StatusBarNotification sbn;
        Notification notification;
        StatusBarNotification sbn2;
        StatusBarNotification sbn3;
        Notification notification2;
        NotificationEntry notificationEntry2 = this.entry;
        boolean z = false;
        if (notificationEntry2 != null && (sbn3 = notificationEntry2.getSbn()) != null && (notification2 = sbn3.getNotification()) != null && notification2.isColorized()) {
            z = true;
        }
        if (!z || (notificationEntry = this.entry) == null || (sbn = notificationEntry.getSbn()) == null || (notification = sbn.getNotification()) == null || notification.color != 0) {
            return !z;
        }
        NotificationEntry notificationEntry3 = this.entry;
        LogUtil.w$default(LogUtil.TAG_COMMON, NotificationBackgroundViewExt.TAG, FileProvider$$ExternalSyntheticOutline0.m("set background color error packageName:", (notificationEntry3 == null || (sbn2 = notificationEntry3.getSbn()) == null) ? null : sbn2.getPackageName()), null, 8);
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void notifyBlurParamChanged(NotificationBlurMode notificationBlurMode) {
        BlurConfig blurConfig;
        ViewBlurProxy viewBlurProxy;
        BlurConfig blurConfig2;
        BlurConfig blurConfig3;
        ViewBlurProxy viewBlurProxy2 = getViewBlurProxy();
        if (viewBlurProxy2 == null) {
            return;
        }
        ViewBlurProxy viewBlurProxy3 = getViewBlurProxy();
        if (((viewBlurProxy3 == null || (blurConfig3 = viewBlurProxy3.getBlurConfig()) == null) ? null : blurConfig3.getOnBlurDrawableCreated()) == null && (viewBlurProxy = getViewBlurProxy()) != null && (blurConfig2 = viewBlurProxy.getBlurConfig()) != null) {
            NotificationBackgroundViewExtImp$$ExternalSyntheticLambda5 notificationBackgroundViewExtImp$$ExternalSyntheticLambda5 = new NotificationBackgroundViewExtImp$$ExternalSyntheticLambda5();
            notificationBackgroundViewExtImp$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            blurConfig2.setOnBlurDrawableCreated(notificationBackgroundViewExtImp$$ExternalSyntheticLambda5);
        }
        if (!ScrimUtil.isMiddleOrHighAnimLevel(getContext(), false)) {
            this.notificationBlurMode = null;
            return;
        }
        int cardType = viewBlurProxy2.getBlurConfig().getCardType();
        ViewBlurManager.CardType cardType2 = ViewBlurManager.CardType.NOTIFICATION;
        if (cardType != 0) {
            return;
        }
        if (notificationBlurMode.getNoBlur()) {
            this.notificationBlurMode = null;
            return;
        }
        boolean normalDebug = LogUtil.getNormalDebug();
        OplusPanoramicAodRepository oplusPanoramicAodRepository = this.oplusPanoramicAodRepository;
        if (normalDebug && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            NotificationBlurMode notificationBlurMode2 = this.notificationBlurMode;
            float panoramicAodProgress = oplusPanoramicAodRepository.getPanoramicAodProgress();
            NotificationEntry notificationEntry = this.entry;
            Log.d("SystemUi--Notification", "NotificationBackgroundViewExt-->".concat("notifyBlurParamChanged:old=" + notificationBlurMode2 + " new=" + notificationBlurMode + " panoramicAodProgress=" + panoramicAodProgress + " " + (notificationEntry != null ? notificationEntry.getKey() : null)));
        }
        if (notificationBlurMode == NotificationBlurMode.HEADS_UP_MATERIAL_LIGHT || notificationBlurMode == NotificationBlurMode.HEADS_UP_MATERIAL_DARK) {
            this.notificationBlurMode = notificationBlurMode;
            return;
        }
        NotificationBlurMode notificationBlurMode3 = this.notificationBlurMode;
        if (notificationBlurMode3 != notificationBlurMode) {
            boolean z = notificationBlurMode == NotificationBlurMode.WALLPAPER_A;
            boolean z2 = notificationBlurMode == NotificationBlurMode.WALLPAPER_B;
            boolean z3 = notificationBlurMode3 != null && notificationBlurMode3.getShade() == notificationBlurMode.getShade();
            this.notificationBlurMode = notificationBlurMode;
            String string = notificationBlurMode.toString();
            boolean z4 = z || z2;
            BlurConfig blurConfig4 = viewBlurProxy2.getBlurConfig();
            NotificationPlatFormBlurParamsManager notificationPlatFormBlurParamsManager = NotificationPlatFormBlurParamsManager.INSTANCE;
            NotificationEntry notificationEntry2 = this.entry;
            String strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(string, " ", notificationEntry2 != null ? notificationEntry2.getKey() : null);
            ViewBlurManager viewBlurManager = this.viewBlurManager;
            blurConfig4.setPlatformMixConfig(notificationPlatFormBlurParamsManager.normalCardPlatformMixConfig(notificationBlurMode, viewBlurManager.useMotionBlur(), strM));
            if (z4) {
                ViewBlurProxy.updateMultiPlatformMixConfig$default(viewBlurProxy2, 0.0f, 7);
                ViewParent parent = getBgView().getParent();
                ExpandableView expandableView = parent instanceof ExpandableView ? (ExpandableView) parent : null;
                if (expandableView != null) {
                    OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor = this.oplusNotificationOverlayInteractor;
                    if (oplusNotificationOverlayInteractor.isOverlayShowing(expandableView, true)) {
                        ViewBlurProxy overlayBackgroundViewBlurProxy = oplusNotificationOverlayInteractor.getOverlayBackgroundViewBlurProxy();
                        if (overlayBackgroundViewBlurProxy != null) {
                            ViewBlurProxy.updateMultiPlatformMixConfig$default(overlayBackgroundViewBlurProxy, 0.0f, 7);
                        }
                        if (overlayBackgroundViewBlurProxy != null) {
                            float panoramicAodProgress2 = oplusPanoramicAodRepository.getPanoramicAodProgress();
                            if (panoramicAodProgress2 == 1.0f) {
                                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                                MultiPlatformBlurHelper multiPlatformBlurHelper = overlayBackgroundViewBlurProxy.getMultiPlatformBlurHelper();
                                NotificationBackgroundViewExtImp$$ExternalSyntheticLambda6 notificationBackgroundViewExtImp$$ExternalSyntheticLambda6 = new NotificationBackgroundViewExtImp$$ExternalSyntheticLambda6();
                                notificationBackgroundViewExtImp$$ExternalSyntheticLambda6.f$0 = ref$BooleanRef;
                                notificationBackgroundViewExtImp$$ExternalSyntheticLambda6.f$1 = panoramicAodProgress2;
                                notificationBackgroundViewExtImp$$ExternalSyntheticLambda6.f$2 = notificationBlurMode;
                                VarHandle.storeStoreFence();
                                multiPlatformBlurHelper.forEachStackBlurConfig(notificationBackgroundViewExtImp$$ExternalSyntheticLambda6);
                                if (ref$BooleanRef.element) {
                                    overlayBackgroundViewBlurProxy.getMultiPlatformBlurHelper().applyBlurConfig();
                                }
                            }
                        }
                        if (overlayBackgroundViewBlurProxy != null && (blurConfig = overlayBackgroundViewBlurProxy.getBlurConfig()) != null) {
                            NotificationEntry notificationEntry3 = this.entry;
                            blurConfig.setPlatformMixConfig(notificationPlatFormBlurParamsManager.normalCardPlatformMixConfig(notificationBlurMode, viewBlurManager.useMotionBlur(), CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(string, " ", notificationEntry3 != null ? notificationEntry3.getKey() : null)));
                        }
                        if (overlayBackgroundViewBlurProxy != null) {
                            overlayBackgroundViewBlurProxy.applyBlurConfig();
                        }
                    }
                }
            }
            viewBlurProxy2.getBlurConfig().setInnerShadowParams(notificationPlatFormBlurParamsManager.getInnerShadowParams(cardType2, notificationBlurMode));
            viewBlurProxy2.getBlurConfig().setGradientStrokeLineParam(notificationPlatFormBlurParamsManager.getGradientStrokeLineParams(cardType2, notificationBlurMode));
            this.lastBlurEffectWidth = -1;
            this.lastBlurEffectHeight = -1;
            if (oplusPanoramicAodRepository.getPanoramicAodProgress() == 1.0f) {
                notificationPlatFormBlurParamsManager.applyAodProgressToNotificationBlurParams(viewBlurProxy2.getBlurConfig().getGradientStrokeLineParam(), viewBlurProxy2.getBlurConfig().getInnerShadowParams(), 1.0f, notificationBlurMode);
            }
            if (!z3 && notificationBlurMode.getShade()) {
                this.keyguardStackingBackgroundControl.updateKeyguardStackingBackgroundEnable(false);
            }
            viewBlurProxy2.applyBlurConfig();
            updateOverlayColor();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public final void notifyMaterialColorChanged() {
        if (ScrimUtil.isBAnimLevel(false) || (this.viewBlurManager.isSinkFeatureNonShadeState() && ScrimUtil.isBPAnimLevel(false))) {
            setDrawableMaterialColor();
        } else if (ScrimUtil.isBPAnimLevel(false)) {
            getBgView().invalidate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public final void onHeadsUpStateChanged(boolean z) {
        BlurConfig blurConfig;
        HeadsUpShadowEdgeController headsUpShadowEdgeController = this.shadowEdgeController;
        if (!z) {
            if (headsUpShadowEdgeController != null) {
                headsUpShadowEdgeController.release();
            }
            this.shadowEdgeController = null;
            return;
        }
        if (headsUpShadowEdgeController == null) {
            this.shadowEdgeController = HeadsUpShadowEdgeController.Companion.create(getContext());
        }
        HeadsUpShadowEdgeController headsUpShadowEdgeController2 = this.shadowEdgeController;
        if (headsUpShadowEdgeController2 != null) {
            NotificationBackgroundView bgView = getBgView();
            Context context = getContext();
            ViewBlurProxy blurProxyForView = this.viewBlurManager.getBlurProxyForView(getBgView());
            float cornerRadius = (blurProxyForView == null || (blurConfig = blurProxyForView.getBlurConfig()) == null) ? 0.0f : blurConfig.getCornerRadius();
            NotificationMaterialColorEx notificationMaterialColorEx = getNotificationMaterialColorEx();
            NotificationEntry notificationEntry = this.entry;
            NotificationBlurMode blurModeForRow = notificationMaterialColorEx.getBlurModeForRow(notificationEntry != null ? notificationEntry.getRow() : null, false);
            blurModeForRow.getClass();
            HeadsUpShadowEdgeController.show$default(headsUpShadowEdgeController2, bgView, context, cornerRadius, null, blurModeForRow == NotificationBlurMode.HEADS_UP_MATERIAL_DARK, 8);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public final void onVisibilityAggregated(boolean z) {
        ViewBlurProxy viewBlurProxy = getViewBlurProxy();
        if (viewBlurProxy != null) {
            viewBlurProxy.onVisibilityAggregated(z);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public final void refreshHeadsUpShadowUiStyle(boolean z) {
        HeadsUpShadowEdgeController headsUpShadowEdgeController = this.shadowEdgeController;
        if (headsUpShadowEdgeController != null) {
            headsUpShadowEdgeController.refreshUiStyle(z);
        }
    }

    public final void setAppearTranslation(float f) {
        this.appearTranslation = f;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void setClickEffectAlpha(int i) {
        if ((i < 0 ? 0 : i) != this.clickAlpha) {
            this.clickAlpha = i;
            getBgView().invalidate();
        }
    }

    public final void setClipBottom(int i) {
        this.clipBottom = i;
    }

    public final void setClipBottomRadius(float f) {
        this.clipBottomRadius = f;
    }

    public final void setClipLeft(int i) {
        this.clipLeft = i;
    }

    public final void setClipRight(int i) {
        this.clipRight = i;
    }

    public final void setClipTop(int i) {
        this.clipTop = i;
    }

    public final void setClipTopRadius(float f) {
        this.clipTopRadius = f;
    }

    public final void setDrawableMaterialColor() {
        NotificationEntry notificationEntry;
        ExpandableNotificationRow row;
        ExpandableNotificationRow row2;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        boolean zNoColorized = noColorized();
        NotificationEntry notificationEntry2 = this.entry;
        if (notificationEntry2 != null && (row2 = notificationEntry2.getRow()) != null && (oplusExpandableNotificationRowEx = row2.mRowEx) != null && ((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).isHeadsUpView() && zNoColorized) {
            int color = getContext().getColor(R.color.notification_material_background_color_compass);
            if (color != getBgView().mTintColor) {
                getBgView().setTint(color);
                return;
            }
            return;
        }
        boolean z = (ScrimUtil.isBAnimLevel(false) || (this.viewBlurManager.isSinkFeatureNonShadeState() && ScrimUtil.isBPAnimLevel(false))) && !(getBgView().getParent() instanceof OplusCustomRow);
        if (zNoColorized && z) {
            int currentMaterialColor = this.materialColorManager.getCurrentMaterialColor();
            if (currentMaterialColor == getBgView().mTintColor) {
                return;
            }
            if (currentMaterialColor != 0) {
                getBgView().setTint(currentMaterialColor);
                return;
            }
            int color2 = getContext().getColor(R.color.notification_material_background_color_compass);
            if (color2 != getBgView().mTintColor) {
                getBgView().setTint(color2);
                return;
            }
            return;
        }
        if (zNoColorized || !z || (notificationEntry = this.entry) == null || (row = notificationEntry.getRow()) == null) {
            return;
        }
        int currentBackgroundTint = row.getCurrentBackgroundTint();
        if (getBgView().mTintColor == 0 || currentBackgroundTint == getBgView().mTintColor) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(currentBackgroundTint, "NotificationBackgroundViewExt-->", "SystemUi--Notification", ConstraintSet$$ExternalSyntheticOutline0.m4621m(getBgView().mTintColor, "reSetRowTint;key: ", row.getLoggingKey(), ", tintColor:", ", backgroundTint:"));
        }
        getBgView().setTint(currentBackgroundTint);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public boolean setExpandAnimationSize(ExpandableNotificationRow expandableNotificationRow, NotificationBackgroundView notificationBackgroundView, LaunchAnimationParameters launchAnimationParameters, int i) {
        if (!expandableNotificationRow.mRowEx.getIsZoomAnimating() || expandableNotificationRow.getScaleX() == 0.0f) {
            return false;
        }
        int width = (int) (launchAnimationParameters.getWidth() / expandableNotificationRow.getScaleX());
        notificationBackgroundView.mExpandAnimationHeight = i;
        notificationBackgroundView.mExpandAnimationWidth = width;
        notificationBackgroundView.invalidate();
        setIconAlpha(launchAnimationParameters.getIconalpha());
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void setIcon(Drawable drawable) {
        this.zoomAppIcon = drawable;
        setIconAlpha(0.0f);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void setIconBounds(NotificationBackgroundView notificationBackgroundView, int i, int i2, int i3, int i4) {
        if (this.zoomAppIcon != null) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            int scaleX = (int) ((this.zoomAppIconWidth * 1.0f) / (notificationBackgroundView.getParent() instanceof View ? ((View) notificationBackgroundView.getParent()).getScaleX() : 1.0f));
            Drawable drawable = this.zoomAppIcon;
            if (drawable != null) {
                int i7 = this.zoomAppIconHeight;
                drawable.setBounds((int) (ListPopupWindow$$ExternalSyntheticOutline0.m(i5, scaleX, 2, i) * 1.0f), ListPopupWindow$$ExternalSyntheticOutline0.m(i6, i7, 2, i2), (int) ((((i5 + scaleX) / 2) + i) * 1.0f), ((i6 + i7) / 2) + i2);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void setOplusMcsBg(NotificationEntry notificationEntry) {
        OplusRoundImageDrawable oplusMcsBg;
        this.entry = notificationEntry;
        OplusNotificationEntryEx ex = notificationEntry.getEx();
        if (!(ex instanceof OplusNotificationEntryExImpl) || (oplusMcsBg = ((OplusNotificationEntryExImpl) ex).getOplusMcsBg()) == null) {
            return;
        }
        oplusMcsBg.setCornerRadii(getBgView().mCornerRadii);
        this.oplusMcsBg = oplusMcsBg;
        getBgView().invalidate();
    }

    public final void setPanoramicAodDrawable(Drawable drawable) {
        this.panoramicAodDrawable = drawable;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void setStackedNotificationMaskColor(int i) {
        ExpandableNotificationRow row;
        int i2 = this.stackedNotificationMaskColor;
        if (i2 == i) {
            return;
        }
        if (i2 == 0 && this.oplusPanoramicAodRepository.getPanoramicAodProgress() == 1.0f) {
            this.stackedNotificationMaskColor = i;
            NotificationEntry notificationEntry = this.entry;
            if (notificationEntry != null && (row = notificationEntry.getRow()) != null) {
                this.notificationAodTransition.notifyDataChanged(row, "stackColor changed");
            }
        }
        this.stackedNotificationMaskColor = i;
        Drawable drawable = this.oplusColorBg;
        if (drawable != null) {
            drawable.setTint(i);
        }
        getBgView().invalidate();
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public void setStackedProgress(float f) {
        if (this.stackedProgress == f) {
            return;
        }
        this.stackedProgress = f;
        this.keyguardStackingBackgroundControl.setTargetProgress(f);
    }

    public final void setTempDrawable(Drawable drawable) {
        this.tempDrawable = drawable;
    }

    public void setViewBlurProxy(ViewBlurProxy viewBlurProxy) {
        this.viewBlurProxy = viewBlurProxy;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public final boolean shouldInterceptInvalidate() {
        return !(getBgView().mClipTopAmount + getBgView().mClipBottomAmount < getBgView().getActualHeight() || getBgView().mExpandAnimationRunning);
    }

    public String toString() {
        return "NotificationBackgroundViewExtImp(nameForNormal=" + this.nameForNormal + ", " + getViewBlurProxy() + ")";
    }

    public final void updateOverlayColor() {
        Drawable blurDrawable;
        NotificationEntry notificationEntry;
        StatusBarNotification sbn;
        Notification notification;
        BlurConfig blurConfig;
        if (noColorized()) {
            return;
        }
        ViewBlurProxy viewBlurProxy = getViewBlurProxy();
        if (viewBlurProxy != null) {
            ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
            blurDrawable = viewBlurProxy.getBlurDrawable(null);
        } else {
            blurDrawable = null;
        }
        if (!(blurDrawable instanceof PlatformBlurDrawable) || (notificationEntry = this.entry) == null || (sbn = notificationEntry.getSbn()) == null || (notification = sbn.getNotification()) == null) {
            return;
        }
        int i = notification.color;
        ViewBlurProxy viewBlurProxy2 = getViewBlurProxy();
        if (viewBlurProxy2 != null && (blurConfig = viewBlurProxy2.getBlurConfig()) != null) {
            MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(blurDrawable);
            if (metaBallBlurDrawableTryGetMetaBallBlurDrawable != null) {
                metaBallBlurDrawableTryGetMetaBallBlurDrawable.setEnableBlurShader(true);
                metaBallBlurDrawableTryGetMetaBallBlurDrawable.setMetaColor(i);
            }
            blurConfig.setInnerShadowParams(null);
            blurConfig.setGradientStrokeLineParam(null);
        }
        ViewBlurProxy viewBlurProxy3 = getViewBlurProxy();
        if (viewBlurProxy3 != null) {
            viewBlurProxy3.applyBlurConfig();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public final void updateRadius(float f, float f2) {
        ViewBlurProxy viewBlurProxy;
        BlurConfig blurConfig;
        BlurConfig blurConfig2;
        ViewBlurProxy viewBlurProxy2 = getViewBlurProxy();
        Float fValueOf = (viewBlurProxy2 == null || (blurConfig2 = viewBlurProxy2.getBlurConfig()) == null) ? null : Float.valueOf(blurConfig2.getLeftTopCornerRadius());
        ViewBlurProxy viewBlurProxy3 = getViewBlurProxy();
        Float fValueOf2 = (viewBlurProxy3 == null || (blurConfig = viewBlurProxy3.getBlurConfig()) == null) ? null : Float.valueOf(blurConfig.getLeftBottomCornerRadius());
        if (Intrinsics.areEqual(f, fValueOf) && Intrinsics.areEqual(f2, fValueOf2)) {
            return;
        }
        if (f == 0.0f && f2 == 0.0f) {
            return;
        }
        if ((Math.max(Math.abs(f - (fValueOf != null ? fValueOf.floatValue() : 0.0f)), Math.abs(f2 - (fValueOf2 != null ? fValueOf2.floatValue() : 0.0f))) >= 0.5f || f == 0.0f || f2 == 0.0f) && (viewBlurProxy = getViewBlurProxy()) != null) {
            BlurConfig blurConfig3 = viewBlurProxy.getBlurConfig();
            blurConfig3.setLeftTopCornerRadius(f);
            blurConfig3.setRightTopCornerRadius(f);
            blurConfig3.setLeftBottomCornerRadius(f2);
            blurConfig3.setRightBottomCornerRadius(f2);
            blurConfig3.getGradientStrokeCornerParam().setRadius(f);
            HeadsUpShadowEdgeController headsUpShadowEdgeController = this.shadowEdgeController;
            if (headsUpShadowEdgeController != null) {
                headsUpShadowEdgeController.refresh(f);
            }
            MultiPlatformBlurHelper multiPlatformBlurHelper = viewBlurProxy.getMultiPlatformBlurHelper();
            NotificationBackgroundViewExtImp$$ExternalSyntheticLambda4 notificationBackgroundViewExtImp$$ExternalSyntheticLambda4 = new NotificationBackgroundViewExtImp$$ExternalSyntheticLambda4();
            notificationBackgroundViewExtImp$$ExternalSyntheticLambda4.f$0 = f;
            notificationBackgroundViewExtImp$$ExternalSyntheticLambda4.f$1 = f2;
            VarHandle.storeStoreFence();
            multiPlatformBlurHelper.forEachStackBlurConfig(notificationBackgroundViewExtImp$$ExternalSyntheticLambda4);
            Drawable blurDrawable = viewBlurProxy.getBlurDrawable(null);
            PlatformBlurDrawable platformBlurDrawable = blurDrawable instanceof PlatformBlurDrawable ? (PlatformBlurDrawable) blurDrawable : null;
            BlurDrawable blurDrawable2 = platformBlurDrawable != null ? platformBlurDrawable.getBlurDrawable() : null;
            if (blurDrawable2 != null) {
                blurDrawable2.setCornerParams(viewBlurProxy.getBlurConfig().getGradientStrokeCornerParam());
            } else {
                viewBlurProxy.applyBlurConfig();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt
    public boolean verifyDrawablePlus(Drawable drawable) {
        ViewBlurProxy viewBlurProxy = getViewBlurProxy();
        return viewBlurProxy != null && viewBlurProxy.verifyDrawable(drawable);
    }
}
