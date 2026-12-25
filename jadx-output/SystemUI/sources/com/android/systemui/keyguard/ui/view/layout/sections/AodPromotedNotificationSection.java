package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.notification.promoted.AODPromotedNotificationKt;
import com.android.systemui.statusbar.notification.promoted.PromotedNotificationLogger;
import com.android.systemui.statusbar.notification.promoted.ui.viewmodel.AODPromotedNotificationViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AodPromotedNotificationSection extends KeyguardSection {
    public static final Companion Companion = new Companion();
    private final Context context;
    private final PromotedNotificationLogger logger;
    private final ShadeModeInteractor shadeModeInteractor;
    private ComposeView view;
    private final AODPromotedNotificationViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getViewId() {
            return R.id.aod_promoted_notification_frame;
        }
    }

    /* renamed from: $r8$lambda$44bv5ofr9fb8V-NLOqN_eAGrSrs, reason: not valid java name */
    public static Unit m6037$r8$lambda$44bv5ofr9fb8VNLOqN_eAGrSrs(AodPromotedNotificationSection aodPromotedNotificationSection, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1669156464, i, -1, "com.android.systemui.keyguard.ui.view.layout.sections.AodPromotedNotificationSection.addViews.<anonymous>.<anonymous> (AodPromotedNotificationSection.kt:55)");
            }
            AODPromotedNotificationKt.AODPromotedNotification(aodPromotedNotificationSection.viewModelFactory, null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public AodPromotedNotificationSection(Context context, AODPromotedNotificationViewModel.Factory factory, ShadeModeInteractor shadeModeInteractor, PromotedNotificationLogger promotedNotificationLogger) {
        this.context = context;
        this.viewModelFactory = factory;
        this.shadeModeInteractor = shadeModeInteractor;
        this.logger = promotedNotificationLogger;
        promotedNotificationLogger.logSectionCreated(this);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
        if (this.view != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        }
        ComposeView composeView = new ComposeView(constraintLayout.getContext(), null, 0, 6, null);
        AodPromotedNotificationSection$$ExternalSyntheticLambda0 aodPromotedNotificationSection$$ExternalSyntheticLambda0 = new AodPromotedNotificationSection$$ExternalSyntheticLambda0();
        aodPromotedNotificationSection$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1669156464, true, aodPromotedNotificationSection$$ExternalSyntheticLambda0));
        composeView.setId(R.id.aod_promoted_notification_frame);
        constraintLayout.addView(composeView);
        this.view = composeView;
        this.logger.logSectionAddedViews(this);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) throws Resources.NotFoundException {
        ConstraintSet constraintSet2;
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.below_clock_padding_start_icons);
        if (((Boolean) this.shadeModeInteractor.isFullWidthShade().getValue()).booleanValue()) {
            constraintSet.connect(R.id.aod_promoted_notification_frame, 3, R.id.smart_space_barrier_bottom, 4, dimensionPixelSize);
            constraintSet2 = constraintSet;
            constraintSet2.connect(R.id.aod_promoted_notification_frame, 6, 0, 6, 0);
            constraintSet2.connect(R.id.aod_promoted_notification_frame, 7, 0, 7, 0);
        } else {
            constraintSet2 = constraintSet;
            constraintSet2.connect(R.id.aod_promoted_notification_frame, 3, R.id.smart_space_barrier_top, 3, 0);
            int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.notification_panel_margin_horizontal);
            constraintSet2.connect(R.id.aod_promoted_notification_frame, 6, R.id.split_shade_guideline, 6, 0);
            constraintSet2.connect(R.id.aod_promoted_notification_frame, 7, 0, 7, dimensionPixelSize2);
        }
        constraintSet2.constrainWidth(R.id.aod_promoted_notification_frame, 0);
        constraintSet2.constrainHeight(R.id.aod_promoted_notification_frame, -2);
        this.logger.logSectionAppliedConstraints(this);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        if (this.view != null) {
            this.logger.logSectionBoundData(this);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        }
    }

    public final ComposeView getView() {
        return this.view;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        ComposeView composeView = this.view;
        if (composeView == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return;
        }
        constraintLayout.removeView(composeView);
        this.view = null;
        this.logger.logSectionRemovedViews(this);
    }

    public final void setView(ComposeView composeView) {
        this.view = composeView;
    }
}
