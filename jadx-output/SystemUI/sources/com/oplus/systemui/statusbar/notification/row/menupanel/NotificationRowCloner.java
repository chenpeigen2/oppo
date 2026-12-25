package com.oplus.systemui.statusbar.notification.row.menupanel;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.animation.PathInterpolator;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationRowCloner implements NotificationViewCloner {
    public static final Companion Companion = new Companion();
    private static final PathInterpolator INTERPOLATOR = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    private static final String TAG = "NotificationRowCloner";
    private final Context context;
    public int menuContentWidth;
    public int menuHorizontalMargin;
    private final ViewBlurManager viewBlurManager;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void captureCanvas(Canvas canvas, ExpandableNotificationRow expandableNotificationRow) {
            float translation = expandableNotificationRow.getTranslation();
            canvas.save();
            if (translation != 0.0f) {
                canvas.translate(-translation, 0.0f);
            }
            expandableNotificationRow.mOutlineViewEx.setSkipClipForCapture(true);
            expandableNotificationRow.mActivatableViewEx.setSkipNotificationSpotLightForCapture(true);
            try {
                expandableNotificationRow.draw(canvas);
            } finally {
                expandableNotificationRow.mActivatableViewEx.setSkipNotificationSpotLightForCapture(false);
                expandableNotificationRow.mOutlineViewEx.setSkipClipForCapture(false);
                canvas.restore();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner$clone$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationRowCloner.this.clone((ExpandableNotificationRow) null, (ViewBlurProxy) null, (Continuation) this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner$cloneContent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C22671 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C22671(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            NotificationRowCloner notificationRowCloner = NotificationRowCloner.this;
            Companion companion = NotificationRowCloner.Companion;
            return notificationRowCloner.cloneContent(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner$withEffect$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C22681 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        float F$3;
        float F$4;
        float F$5;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C22681(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            NotificationRowCloner notificationRowCloner = NotificationRowCloner.this;
            Companion companion = NotificationRowCloner.Companion;
            return notificationRowCloner.withEffect(null, false, false, null, this);
        }
    }

    public NotificationRowCloner(Context context, WindowManager windowManager, ViewBlurManager viewBlurManager) {
        this.context = context;
        this.windowManager = windowManager;
        this.viewBlurManager = viewBlurManager;
        this.menuContentWidth = context.getResources().getDimensionPixelOffset(R.dimen.notification_popup_menu_width);
        this.menuHorizontalMargin = context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_margin_horizontal);
    }

    public static ValueAnimator clipRound(RoundClipView roundClipView, int i, int i2, float f, float f2) {
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        int clipTopAmount = roundClipView.getClipTopAmount();
        int clipBottomAmount = roundClipView.getClipBottomAmount();
        float topCornerRadius = roundClipView.getTopCornerRadius();
        float bottomCornerRadius = roundClipView.getBottomCornerRadius();
        NotificationRowCloner$clipRound$1$1 notificationRowCloner$clipRound$1$1 = new NotificationRowCloner$clipRound$1$1();
        notificationRowCloner$clipRound$1$1.$view = roundClipView;
        notificationRowCloner$clipRound$1$1.$startClipTopAmount = clipTopAmount;
        notificationRowCloner$clipRound$1$1.$clipTopAmount = i;
        notificationRowCloner$clipRound$1$1.$startClipBottomAmount = clipBottomAmount;
        notificationRowCloner$clipRound$1$1.$clipBottomAmount = i2;
        notificationRowCloner$clipRound$1$1.$startTopCornerRadius = topCornerRadius;
        notificationRowCloner$clipRound$1$1.$topCornerRadius = f;
        notificationRowCloner$clipRound$1$1.$startBottomCornerRadius = bottomCornerRadius;
        notificationRowCloner$clipRound$1$1.$bottomCornerRadius = f2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(notificationRowCloner$clipRound$1$1);
        return valueAnimatorOfFloat;
    }

    public static Pair getLocation(ExpandableNotificationRow expandableNotificationRow) {
        int[] iArr = new int[2];
        expandableNotificationRow.getLocationOnScreen(iArr);
        return new Pair(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
    }

    public static int getRealClipTopAmount(ExpandableNotificationRow expandableNotificationRow) {
        ExpandableNotificationRow notificationParent = expandableNotificationRow.getNotificationParent();
        return (!expandableNotificationRow.isChildInGroup() || notificationParent == null || ((float) notificationParent.getClipTopAmount()) - expandableNotificationRow.getTranslationY() <= 0.0f) ? expandableNotificationRow.getClipTopAmount() : notificationParent.getClipTopAmount() - ((int) expandableNotificationRow.getTranslationY());
    }

    public static Pair getTopAndBottomRoundness(ExpandableNotificationRow expandableNotificationRow) {
        ExpandableNotificationRow notificationParent = expandableNotificationRow.getNotificationParent();
        boolean z = false;
        boolean z2 = (!expandableNotificationRow.isChildInGroup() || notificationParent == null || getRealClipTopAmount(expandableNotificationRow) == 0) ? false : true;
        if (expandableNotificationRow.isChildInGroup() && notificationParent != null && expandableNotificationRow.getClipBottomAmount() != 0) {
            z = true;
        }
        return new Pair(Float.valueOf(z2 ? notificationParent.getTopRoundness() : expandableNotificationRow.getTopRoundness()), Float.valueOf(z ? notificationParent.getBottomRoundness() : expandableNotificationRow.getBottomRoundness()));
    }

    public void animateTo(RoundClipView roundClipView, ExpandableNotificationRow expandableNotificationRow) {
        int height;
        Rect bounds;
        float f;
        WindowMetrics currentWindowMetrics;
        Rect bounds2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationRowCloner-->animateTo");
        }
        Pair topAndBottomRoundness = getTopAndBottomRoundness(expandableNotificationRow);
        Pair location = getLocation(expandableNotificationRow);
        int iIntValue = ((Number) location.component1()).intValue();
        int iIntValue2 = ((Number) location.component2()).intValue();
        if (expandableNotificationRow.mDismissed || !expandableNotificationRow.isAttachedToWindow()) {
            WindowMetrics currentWindowMetrics2 = this.windowManager.getCurrentWindowMetrics();
            if (currentWindowMetrics2 == null || (bounds = currentWindowMetrics2.getBounds()) == null) {
                height = roundClipView.getHeight();
                f = -height;
            } else {
                iIntValue2 = bounds.height();
                f = iIntValue2;
            }
        } else {
            if (expandableNotificationRow.mHeadsupDisappearRunning) {
                height = roundClipView.getHeight();
            } else if (!roundClipView.isHeadsUp || expandableNotificationRow.mIsHeadsUp) {
                if (roundClipView.getHeight() != expandableNotificationRow.getActualHeight()) {
                    if (iIntValue2 <= roundClipView.getTranslationY() || (currentWindowMetrics = this.windowManager.getCurrentWindowMetrics()) == null || (bounds2 = currentWindowMetrics.getBounds()) == null) {
                        height = roundClipView.getHeight();
                    } else {
                        iIntValue2 = bounds2.height();
                    }
                }
                f = iIntValue2;
            } else {
                height = roundClipView.getHeight();
            }
            f = -height;
        }
        float measuredWidth = (!roundClipView.isHeadsUp || expandableNotificationRow.mIsHeadsUp) ? isRtl() ? roundClipView.getMeasuredWidth() + (-windowWidth()) + iIntValue : iIntValue : roundClipView.getTranslationX();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(INTERPOLATOR);
        Property property = View.TRANSLATION_Y;
        float[] fArr = {f};
        Property property2 = View.TRANSLATION_X;
        float[] fArr2 = {measuredWidth};
        Property property3 = View.SCALE_X;
        float[] fArr3 = {expandableNotificationRow.getScaleX()};
        Property property4 = View.SCALE_Y;
        float[] fArr4 = {expandableNotificationRow.getScaleY()};
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(roundClipView, (Property<RoundClipView, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setStartDelay(200L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(roundClipView, (Property<RoundClipView, Float>) property, fArr), ObjectAnimator.ofFloat(roundClipView, (Property<RoundClipView, Float>) property2, fArr2), ObjectAnimator.ofFloat(roundClipView, (Property<RoundClipView, Float>) property3, fArr3), ObjectAnimator.ofFloat(roundClipView, (Property<RoundClipView, Float>) property4, fArr4), objectAnimatorOfFloat, clipRound(roundClipView, getRealClipTopAmount(expandableNotificationRow), expandableNotificationRow.getClipBottomAmount(), expandableNotificationRow.getMaxRadius() * ((Number) topAndBottomRoundness.getFirst()).floatValue(), expandableNotificationRow.getMaxRadius() * ((Number) topAndBottomRoundness.getSecond()).floatValue()));
        animatorSet.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, android.graphics.Rect] */
    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.NotificationViewCloner
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object clone(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r20, com.oplusos.systemui.common.blurability.ViewBlurProxy r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner.clone(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, com.oplusos.systemui.common.blurability.ViewBlurProxy, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cloneContent(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r8, android.widget.ImageView r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner.C22671
            if (r0 == 0) goto L14
            r0 = r10
            com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner$cloneContent$1 r0 = (com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner.C22671) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner$cloneContent$1 r0 = new com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner$cloneContent$1
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 != r3) goto L34
            java.lang.Object r7 = r6.L$1
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            java.lang.Object r7 = r6.L$0
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r7 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r7
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L65
            goto L5e
        L34:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r2
        L3a:
            kotlin.ResultKt.throwOnFailure(r10)
            com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner$cloneContent$2$1 r5 = new com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner$cloneContent$2$1     // Catch: java.lang.Throwable -> L65
            r5.<init>(r8, r9, r2)     // Catch: java.lang.Throwable -> L65
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> L65
            r6.L$0 = r10     // Catch: java.lang.Throwable -> L65
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.lang.Throwable -> L65
            r6.L$1 = r9     // Catch: java.lang.Throwable -> L65
            r9 = 0
            r6.I$0 = r9     // Catch: java.lang.Throwable -> L65
            r6.label = r3     // Catch: java.lang.Throwable -> L65
            r3 = 1
            r4 = 1
            r1 = r7
            r2 = r8
            java.lang.Object r7 = r1.withEffect(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L65
            if (r7 != r0) goto L5e
            return r0
        L5e:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L65
            java.lang.Object r7 = kotlin.Result.m10817constructorimpl(r7)     // Catch: java.lang.Throwable -> L65
            goto L6f
        L65:
            r0 = move-exception
            r7 = r0
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m10817constructorimpl(r7)
        L6f:
            java.lang.Throwable r7 = kotlin.Result.m10818exceptionOrNullimpl(r7)
            if (r7 == 0) goto L9c
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r8 == 0) goto L9c
            java.lang.String r8 = "Notification"
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r8)
            if (r8 == 0) goto L9c
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "cloneContent fail! "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "NotificationRowCloner-->"
            java.lang.String r7 = r8.concat(r7)
            java.lang.String r8 = "SystemUi--Notification"
            android.util.Log.d(r8, r7)
        L9c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner.cloneContent(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, android.widget.ImageView, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final int getViewScreenPositionY(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr[1];
    }

    public final boolean isRtl() {
        Configuration configuration;
        Resources resources = this.context.getResources();
        return (resources == null || (configuration = resources.getConfiguration()) == null || configuration.getLayoutDirection() != 1) ? false : true;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.NotificationViewCloner
    public void onConfigChanged(Configuration configuration) {
        this.menuContentWidth = this.context.getResources().getDimensionPixelOffset(R.dimen.notification_popup_menu_width);
        this.menuHorizontalMargin = this.context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_margin_horizontal);
    }

    public final int windowWidth() {
        Rect bounds;
        WindowMetrics currentWindowMetrics = this.windowManager.getCurrentWindowMetrics();
        if (currentWindowMetrics == null || (bounds = currentWindowMetrics.getBounds()) == null) {
            return 0;
        }
        return bounds.width();
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object withEffect(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r36, boolean r37, boolean r38, kotlin.jvm.functions.Function2 r39, kotlin.coroutines.jvm.internal.ContinuationImpl r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner.withEffect(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
