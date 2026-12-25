package com.google.android.setupcompat.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.google.android.setupcompat.PartnerCustomizationLayout;
import com.google.android.setupcompat.PartnerCustomizationLayout$$ExternalSyntheticLambda1;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.MetricKey;
import com.google.android.setupcompat.logging.SetupMetricsLogger;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.template.FooterBarMixin;
import com.google.android.setupcompat.template.FooterButton;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupcompat.util.WizardManagerHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class LifecycleFragment extends Fragment {
    static final String KEY_ON_SCREEN_START = "onScreenStart";
    public static final Logger LOG = new Logger("LifecycleFragment");
    public long durationInNanos = 0;
    public OnFragmentLifecycleChangeListener lifecycleChangeListener;
    public MetricKey metricKey;
    public long startInNanos;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnFragmentLifecycleChangeListener {
    }

    public LifecycleFragment() {
        setRetainInstance(true);
    }

    public void logScreenTimestamp(String str) {
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putLong(str, System.nanoTime());
        SetupMetricsLogger.logCustomEvent(getActivity(), CustomEvent.create(MetricKey.get(getActivity(), "ScreenActivity"), persistableBundle));
    }

    @Override // android.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        LOG.atDebug("onAttach host=".concat(getActivity().getClass().getSimpleName()));
        this.metricKey = MetricKey.get(getActivity(), "ScreenDuration");
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        LOG.atDebug("onDetach host=".concat(getActivity().getClass().getSimpleName()));
        Activity activity = getActivity();
        MetricKey metricKey = this.metricKey;
        long j = this.durationInNanos / 1000000;
        Preconditions.checkNotNull(activity, "Context cannot be null.");
        Preconditions.checkNotNull(metricKey, "Timer name cannot be null.");
        Preconditions.checkArgument("Duration cannot be negative.", j >= 0);
        SetupCompatServiceInvoker setupCompatServiceInvoker = SetupCompatServiceInvoker.get(activity);
        Bundle bundle = new Bundle();
        bundle.putParcelable("MetricKey_bundle", MetricKey.fromMetricKey(metricKey));
        bundle.putLong("timeMillis", j);
        setupCompatServiceInvoker.logMetricEvent(2, bundle);
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        LOG.atDebug("onPause host=".concat(getActivity().getClass().getSimpleName()));
        this.durationInNanos = (ClockProvider.ticker.read() - this.startInNanos) + this.durationInNanos;
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        LOG.atDebug("onResume host=" + getActivity().getClass().getSimpleName() + ", startInNanos=" + ClockProvider.ticker.read());
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.startInNanos = ClockProvider.ticker.read();
        LOG.atDebug("onStart host=" + getActivity().getClass().getSimpleName() + ", startInNanos=" + this.startInNanos);
        logScreenTimestamp(KEY_ON_SCREEN_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        long jNanoTime = System.nanoTime();
        LOG.atDebug("onStop host=" + getActivity().getClass().getSimpleName() + ", onStopTimestamp=" + jNanoTime);
        if (this.lifecycleChangeListener != null) {
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putLong("onScreenStop", jNanoTime);
            PartnerCustomizationLayout partnerCustomizationLayout = ((PartnerCustomizationLayout$$ExternalSyntheticLambda1) this.lifecycleChangeListener).f$0;
            Activity activity = partnerCustomizationLayout.activity;
            if (activity != null && WizardManagerHelper.isAnySetupWizard(activity.getIntent()) && PartnerConfigHelper.isEnhancedSetupDesignMetricsEnabled(partnerCustomizationLayout.getContext())) {
                FooterBarMixin footerBarMixin = (FooterBarMixin) partnerCustomizationLayout.getMixin(FooterBarMixin.class);
                if (footerBarMixin == null) {
                    PartnerCustomizationLayout.LOG.w("FooterBarMixin is null");
                    SetupMetricsLogger.logCustomEvent(partnerCustomizationLayout.getContext(), CustomEvent.create(MetricKey.get(partnerCustomizationLayout.activity, "FooterButtonMetrics"), persistableBundle));
                    return;
                }
                footerBarMixin.onDetachedFromWindow();
                FooterButton primaryButton = footerBarMixin.getPrimaryButton();
                FooterButton secondaryButton = footerBarMixin.getSecondaryButton();
                FooterButton tertiaryButton = footerBarMixin.getTertiaryButton();
                SetupMetricsLogger.logCustomEvent(partnerCustomizationLayout.getContext(), CustomEvent.create(MetricKey.get(partnerCustomizationLayout.activity, "FooterButtonMetrics"), PersistableBundles.mergeBundles(footerBarMixin.getLoggingMetrics(), primaryButton != null ? primaryButton.getMetrics("PrimaryFooterButton") : PersistableBundle.EMPTY, secondaryButton != null ? secondaryButton.getMetrics("SecondaryFooterButton") : PersistableBundle.EMPTY, tertiaryButton != null ? tertiaryButton.getMetrics("TertiaryFooterButton") : PersistableBundle.EMPTY, persistableBundle)));
            }
        }
    }

    public void setOnFragmentLifecycleChangeListener(OnFragmentLifecycleChangeListener onFragmentLifecycleChangeListener) {
        if (onFragmentLifecycleChangeListener != null) {
            this.lifecycleChangeListener = onFragmentLifecycleChangeListener;
        }
    }
}
