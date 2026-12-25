package com.oplus.systemui.notification.stackednotification.transformer;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Configuration;
import android.util.MathUtils;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerExt;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationStackedProgressTransformer {
    private final Context context;
    public int fullStackedNotificationMuskColor;
    public int halfStackedNotificationMuskColor;
    private final StackedProgressSpringAnimator progressSpringAnimator;
    public static final Companion Companion = new Companion();
    private static final ArgbEvaluator ARGB_EVALUATOR = new ArgbEvaluator();
    private static final PathInterpolator INTERPOLATOR_HALF_MUSK_COLOR = new PathInterpolator(0.0f, 1.0f, 0.5f, 1.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.stackednotification.transformer.NotificationStackedProgressTransformer$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ NotificationStackedProgressTransformer this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            NotificationStackedProgressTransformer notificationStackedProgressTransformer = this.this$0;
            Companion companion = NotificationStackedProgressTransformer.Companion;
            notificationStackedProgressTransformer.updateStackedMuskColor();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static Unit $r8$lambda$aF4_Rt5w2ZjzIIxTFXam0xtTtw4(NotificationStackedProgressTransformer notificationStackedProgressTransformer, View view, float f) {
        float fConstrainedMap;
        int i;
        int i2;
        NotificationBackgroundView mBackgroundNormal;
        NotificationBackgroundViewExt ext;
        NotificationChildrenContainerExt ext2;
        NotificationBackgroundViewExt ext3;
        ExpandableView expandableView = (ExpandableView) view;
        if (getCurrProgress(expandableView) != f) {
            expandableView.setTag(R.id.stacked_notification_covered_curr_progress, Float.valueOf(f));
            if (f <= 0.5f) {
                fConstrainedMap = INTERPOLATOR_HALF_MUSK_COLOR.getInterpolation(MathUtils.constrainedMap(0.0f, 1.0f, 0.0f, 0.5f, f));
                i2 = notificationStackedProgressTransformer.halfStackedNotificationMuskColor;
                i = 0;
            } else {
                fConstrainedMap = MathUtils.constrainedMap(0.0f, 1.0f, 0.5f, 1.0f, f);
                i = notificationStackedProgressTransformer.halfStackedNotificationMuskColor;
                i2 = notificationStackedProgressTransformer.fullStackedNotificationMuskColor;
            }
            int iIntValue = ((Integer) ARGB_EVALUATOR.evaluate(fConstrainedMap, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
            if (expandableView instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
                NotificationBackgroundView notificationBackgroundView = expandableNotificationRow.mBackgroundNormal;
                if (notificationBackgroundView != null && (ext3 = notificationBackgroundView.getExt()) != null) {
                    ext3.setStackedNotificationMaskColor(iIntValue);
                }
                NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
                if (childrenContainer != null && (ext2 = childrenContainer.getExt()) != null) {
                    ext2.setStackedNotificationMaskColor(iIntValue);
                }
            } else if ((expandableView instanceof OplusCustomRow) && (mBackgroundNormal = ((OplusCustomRow) expandableView).getMBackgroundNormal()) != null && (ext = mBackgroundNormal.getExt()) != null) {
                ext.setStackedNotificationMaskColor(iIntValue);
            }
        }
        return Unit.INSTANCE;
    }

    public NotificationStackedProgressTransformer(Context context, ConfigurationController configurationController) {
        this.context = context;
        this.fullStackedNotificationMuskColor = context.getResources().getColor(R.color.stacked_notification_musk_color, context.getTheme());
        this.halfStackedNotificationMuskColor = context.getResources().getColor(R.color.stacked_notification_musk_color_half, context.getTheme());
        NotificationStackedProgressTransformer$$ExternalSyntheticLambda0 notificationStackedProgressTransformer$$ExternalSyntheticLambda0 = new NotificationStackedProgressTransformer$$ExternalSyntheticLambda0();
        notificationStackedProgressTransformer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.progressSpringAnimator = new StackedProgressSpringAnimator(R.id.stacked_notification_covered_progress_animator_tag, 0.1f, 0.3f, 0.0f, notificationStackedProgressTransformer$$ExternalSyntheticLambda0);
        updateStackedMuskColor();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
    }

    public static float getCurrProgress(ExpandableView expandableView) {
        Object tag = expandableView.getTag(R.id.stacked_notification_covered_curr_progress);
        Float f = tag instanceof Float ? (Float) tag : null;
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public final void animationTo(ExpandableView expandableView, float f, AnimationProperties animationProperties) {
        NotificationBackgroundView notificationBackgroundView;
        NotificationBackgroundViewExt ext;
        this.progressSpringAnimator.animateTo(expandableView, getCurrProgress(expandableView), f, animationProperties);
        if (!(expandableView instanceof ExpandableNotificationRow) || (notificationBackgroundView = ((ExpandableNotificationRow) expandableView).mBackgroundNormal) == null || (ext = notificationBackgroundView.getExt()) == null || ext.getStackedProgress() == f) {
            return;
        }
        ext.setStackedProgress(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void apply(com.android.systemui.statusbar.notification.row.ExpandableView r7, float r8) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L19
            r0 = r7
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r0
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r0.getNotificationParent()
            if (r0 == 0) goto L14
            boolean r0 = r0.isExpanded(r2)
            goto L15
        L14:
            r0 = r2
        L15:
            if (r0 != 0) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = r2
        L1a:
            float r3 = getCurrProgress(r7)
            int r4 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r4 != 0) goto L2c
            com.oplus.systemui.notification.stackednotification.transformer.StackedProgressSpringAnimator r4 = r6.progressSpringAnimator
            boolean r4 = r4.isAnimating(r7)
            if (r4 != 0) goto L2c
            goto L94
        L2c:
            r4 = 0
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 <= 0) goto L39
            r4 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 >= 0) goto L39
            r4 = r1
            goto L3a
        L39:
            r4 = r2
        L3a:
            int r5 = r7.getVisibility()
            if (r5 != 0) goto L58
            boolean r5 = r7.isChildInGroup()
            if (r5 == 0) goto L48
            if (r0 != 0) goto L58
        L48:
            float r3 = r3 - r8
            float r0 = java.lang.Math.abs(r3)
            r3 = 1036831949(0x3dcccccd, float:0.1)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L58
            if (r4 != 0) goto L57
            goto L58
        L57:
            r1 = r2
        L58:
            com.oplusos.systemui.common.feature.NotificationFeatureOption r0 = com.oplusos.systemui.common.feature.NotificationFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.NotificationFeatureOption.isNotificationLightOs
            if (r0 != 0) goto L71
            if (r1 == 0) goto L6c
            com.oplus.systemui.notification.stackednotification.transformer.StackedProgressSpringAnimator r0 = r6.progressSpringAnimator
            boolean r0 = r0.isAnimating(r7)
            if (r0 != 0) goto L6c
            goto L71
        L6c:
            r0 = 0
            r6.animationTo(r7, r8, r0)
            goto L76
        L71:
            com.oplus.systemui.notification.stackednotification.transformer.StackedProgressSpringAnimator r6 = r6.progressSpringAnimator
            r6.cancelAndSet(r7, r8)
        L76:
            boolean r6 = r7 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            if (r6 != 0) goto L7b
            goto L94
        L7b:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r7 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r7
            com.android.systemui.statusbar.notification.row.NotificationBackgroundView r6 = r7.mBackgroundNormal
            if (r6 == 0) goto L94
            com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt r6 = r6.getExt()
            if (r6 != 0) goto L88
            goto L94
        L88:
            float r7 = r6.getStackedProgress()
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto L91
            goto L94
        L91:
            r6.setStackedProgress(r8)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.stackednotification.transformer.NotificationStackedProgressTransformer.apply(com.android.systemui.statusbar.notification.row.ExpandableView, float):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateStackedMuskColor() {
        /*
            r4 = this;
            android.content.Context r0 = r4.context
            r1 = 0
            boolean r0 = com.oplusos.systemui.common.util.ScrimUtil.isLowGaussianLevel(r0, r1)
            if (r0 == 0) goto L26
            com.android.systemui.statusbar.phone.ScrimControllerEx$Companion r0 = com.android.systemui.statusbar.phone.ScrimControllerEx.Companion
            r0.getClass()
            boolean r0 = com.android.systemui.statusbar.phone.ScrimControllerEx.isThirdTheme
            if (r0 != 0) goto L26
            android.content.Context r0 = r4.context
            android.content.res.Resources r0 = r0.getResources()
            android.content.Context r2 = r4.context
            android.content.res.Resources$Theme r2 = r2.getTheme()
            r3 = 2131101860(0x7f0608a4, float:1.7816142E38)
            int r0 = r0.getColor(r3, r2)
            goto L39
        L26:
            android.content.Context r0 = r4.context
            android.content.res.Resources r0 = r0.getResources()
            android.content.Context r2 = r4.context
            android.content.res.Resources$Theme r2 = r2.getTheme()
            r3 = 2131103677(0x7f060fbd, float:1.7819827E38)
            int r0 = r0.getColor(r3, r2)
        L39:
            r4.fullStackedNotificationMuskColor = r0
            android.content.Context r0 = r4.context
            boolean r0 = com.oplusos.systemui.common.util.ScrimUtil.isLowGaussianLevel(r0, r1)
            if (r0 == 0) goto L60
            com.android.systemui.statusbar.phone.ScrimControllerEx$Companion r0 = com.android.systemui.statusbar.phone.ScrimControllerEx.Companion
            r0.getClass()
            boolean r0 = com.android.systemui.statusbar.phone.ScrimControllerEx.isThirdTheme
            if (r0 != 0) goto L60
            android.content.Context r0 = r4.context
            android.content.res.Resources r0 = r0.getResources()
            android.content.Context r1 = r4.context
            android.content.res.Resources$Theme r1 = r1.getTheme()
            r2 = 2131101861(0x7f0608a5, float:1.7816144E38)
            int r0 = r0.getColor(r2, r1)
            goto L73
        L60:
            android.content.Context r0 = r4.context
            android.content.res.Resources r0 = r0.getResources()
            android.content.Context r1 = r4.context
            android.content.res.Resources$Theme r1 = r1.getTheme()
            r2 = 2131103678(0x7f060fbe, float:1.7819829E38)
            int r0 = r0.getColor(r2, r1)
        L73:
            r4.halfStackedNotificationMuskColor = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.stackednotification.transformer.NotificationStackedProgressTransformer.updateStackedMuskColor():void");
    }
}
