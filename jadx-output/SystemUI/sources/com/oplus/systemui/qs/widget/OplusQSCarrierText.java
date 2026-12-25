package com.oplus.systemui.qs.widget;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.connectivity.IconState;
import com.android.systemui.statusbar.connectivity.MobileDataIndicators;
import com.android.systemui.statusbar.connectivity.SignalCallback;
import com.android.systemui.statusbar.connectivity.WifiIndicators;
import com.oplus.systemui.qs.OplusQSCarrierTextController;
import com.oplus.systemui.qs.OplusQSCarrierTextControllerEx;
import com.oplus.systemui.qs.helper.OplusQSFontHelper;
import com.oplus.systemui.qs.observer.DataUsageObserver;
import com.oplus.systemui.qs.observer.DataUsageUsedObserver;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusQSCarrierText extends AppCompatTextView implements SignalCallback, View.OnClickListener {
    public final ActivityStarter mActivityStarter;
    public boolean mAirplaneMode;
    public boolean mAnySimReady;
    public OplusQSCarrierTextController.CarrierTextCallback mCarrierTextCallback;
    public final OplusQSCarrierTextController mCarrierTextController;
    public final AnonymousClass2 mDataUsageObserver;
    public boolean mDataUsageShow;
    public CharSequence mDataUsageString;
    public final AnonymousClass3 mDataUsageUsedObserver;
    public boolean mIsAdaptiveSize;
    public CharSequence mLastText;
    public boolean mListening;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.OplusQSCarrierText$1, reason: invalid class name */
    public final class AnonymousClass1 implements OplusQSCarrierTextController.CarrierTextCallback {
        public /* synthetic */ OplusQSCarrierText this$0;

        @Override // com.oplus.systemui.qs.OplusQSCarrierTextController.CarrierTextCallback
        public /* bridge */ /* synthetic */ void setVisible(boolean z) {
            super.setVisible(z);
        }

        @Override // com.oplus.systemui.qs.OplusQSCarrierTextController.CarrierTextCallback
        public final void updateCarrierInfo(OplusQSCarrierTextController.OplusCarrierTextCallbackInfo oplusCarrierTextCallbackInfo) {
            OplusQSCarrierText oplusQSCarrierText = this.this$0;
            if (oplusQSCarrierText.mListening) {
                oplusQSCarrierText.mAnySimReady = oplusCarrierTextCallbackInfo.anySimReady;
                oplusQSCarrierText.mAirplaneMode = oplusCarrierTextCallbackInfo.airplaneMode;
                oplusQSCarrierText.mDataUsageString = oplusCarrierTextCallbackInfo.dataUsage;
                if (LogUtil.getNormalDebug()) {
                    StringBuilder sb = new StringBuilder("updateCarrierInfo: mDataUsageShow=");
                    sb.append(oplusQSCarrierText.mDataUsageShow);
                    sb.append(";mAnySimReady=");
                    sb.append(oplusQSCarrierText.mAnySimReady);
                    sb.append(";mAirplaneMode=");
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, "OplusQSCarrierText", sb, oplusQSCarrierText.mAirplaneMode);
                }
                boolean zIsSimEnabledShowDataUsage = oplusQSCarrierText.isSimEnabledShowDataUsage();
                CharSequence charSequence = oplusQSCarrierText.mLastText;
                if (zIsSimEnabledShowDataUsage) {
                    if (charSequence.equals(oplusQSCarrierText.mDataUsageString)) {
                        return;
                    }
                    oplusQSCarrierText.setText(oplusQSCarrierText.mDataUsageString);
                    oplusQSCarrierText.setClickable(KeyguardUpdateMonitor.getCurrentUser() == 0);
                    oplusQSCarrierText.mLastText = oplusQSCarrierText.mDataUsageString;
                    return;
                }
                if (charSequence.equals("")) {
                    return;
                }
                oplusQSCarrierText.setText("");
                oplusQSCarrierText.setClickable(false);
                oplusQSCarrierText.mLastText = "";
            }
        }
    }

    /* renamed from: -$$Nest$mupdateDataUsageShow, reason: not valid java name */
    public static void m10451$$Nest$mupdateDataUsageShow(OplusQSCarrierText oplusQSCarrierText) {
        boolean zIsDataUsageShow = QsSettingsValueProxy.isDataUsageShow(((TextView) oplusQSCarrierText).mContext, 0);
        oplusQSCarrierText.mDataUsageShow = zIsDataUsageShow;
        oplusQSCarrierText.mCarrierTextController.setShowDataUsage(zIsDataUsageShow);
        oplusQSCarrierText.updateEverything();
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.oplus.systemui.qs.widget.OplusQSCarrierText$2] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.oplus.systemui.qs.widget.OplusQSCarrierText$3] */
    public OplusQSCarrierText(Context context, AttributeSet attributeSet, ActivityStarter activityStarter) {
        super(context, attributeSet);
        this.mDataUsageShow = false;
        this.mLastText = "";
        this.mIsAdaptiveSize = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCarrierTextCallback = anonymousClass1;
        this.mDataUsageObserver = new DataUsageObserver() { // from class: com.oplus.systemui.qs.widget.OplusQSCarrierText.2
            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                OplusQSCarrierText.m10451$$Nest$mupdateDataUsageShow(OplusQSCarrierText.this);
            }
        };
        this.mDataUsageUsedObserver = new DataUsageUsedObserver() { // from class: com.oplus.systemui.qs.widget.OplusQSCarrierText.3
            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                OplusQSCarrierText.m10451$$Nest$mupdateDataUsageShow(OplusQSCarrierText.this);
            }
        };
        this.mActivityStarter = activityStarter;
        this.mCarrierTextController = (OplusQSCarrierTextController) DependencyEx.sDependency.getDependency(OplusQSCarrierTextController.class);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean hasOverlappingRendering() {
        if (isSimEnabledShowDataUsage()) {
            return false;
        }
        return super.hasOverlappingRendering();
    }

    public final boolean isSimEnabledShowDataUsage() {
        return this.mDataUsageShow && !this.mAirplaneMode && this.mAnySimReady && !TextUtils.isEmpty(this.mDataUsageString) && OplusQSCarrierTextController.isAnySimEnabled();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mAirplaneMode = QsSettingsValueProxy.isAirplaneModeOn(((TextView) this).mContext);
        this.mDataUsageShow = QsSettingsValueProxy.isDataUsageShow(((TextView) this).mContext, 0);
        registerForUserSwitch(((TextView) this).mContext, -1, false);
        registerForUserSwitch(((TextView) this).mContext, -1, false);
        setOnClickListener(this);
        this.mCarrierTextController.setListening(this.mCarrierTextCallback);
        this.mCarrierTextController.setShowDataUsage(this.mDataUsageShow);
        updateEverything();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.mDataUsageShow && !this.mAirplaneMode && this.mAnySimReady && !TextUtils.isEmpty(this.mDataUsageString) && KeyguardUpdateMonitor.getCurrentUser() == 0) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusQSCarrierText", "clicked ------");
            }
            this.mActivityStarter.postStartActivityDismissingKeyguard(new Intent("oplus.datausage.settings.DATA_USAGE_SETTINGS"), 0);
            QsStatisticUtil.collectShortcutsCenterEvent(((TextView) this).mContext, "traffic_click");
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        updateEverything();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCarrierTextController.removeCallback(this.mCarrierTextCallback);
        unregister(((TextView) this).mContext);
        unregister(((TextView) this).mContext);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setCallIndicator(IconState iconState, int i) {
        super.setCallIndicator(iconState, i);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setEthernetIndicators(IconState iconState) {
        super.setEthernetIndicators(iconState);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setHasAnySimReady(boolean z) {
        super.setHasAnySimReady(z);
    }

    public void setIsAdaptiveSize(boolean z) {
        this.mIsAdaptiveSize = z;
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setIsAirplaneMode(IconState iconState) {
        super.setIsAirplaneMode(iconState);
    }

    public void setListening(boolean z) {
        if (z == this.mListening) {
            return;
        }
        this.mListening = z;
        OplusQSCarrierTextControllerEx.getInstance(((TextView) this).mContext).setListening(z);
        if (this.mListening) {
            updateEverything();
        }
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setMobileDataEnabled(boolean z) {
        super.setMobileDataEnabled(z);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setMobileDataIndicators(MobileDataIndicators mobileDataIndicators) {
        super.setMobileDataIndicators(mobileDataIndicators);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setSubs(List list) {
        super.setSubs(list);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setWifiIndicators(WifiIndicators wifiIndicators) {
        super.setWifiIndicators(wifiIndicators);
    }

    public final void updateEverything() {
        OplusQSCarrierTextController oplusQSCarrierTextController = this.mCarrierTextController;
        if (oplusQSCarrierTextController == null) {
            return;
        }
        oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
        setSelected(true);
        if (this.mIsAdaptiveSize) {
            setTextSize(OplusQSFontHelper.getInstance(((TextView) this).mContext).getAdapterTextSizeSp(1));
        }
    }

    public OplusQSCarrierText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, (ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class));
    }
}
