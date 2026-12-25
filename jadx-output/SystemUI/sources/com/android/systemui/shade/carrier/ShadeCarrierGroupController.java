package com.android.systemui.shade.carrier;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.SubscriptionManager;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.CarrierTextManager;
import com.android.settingslib.AccessibilityContentDescriptions;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.systemui.R;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.connectivity.IconState;
import com.android.systemui.statusbar.connectivity.MobileDataIndicators;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.android.systemui.statusbar.connectivity.SignalCallback;
import com.android.systemui.statusbar.connectivity.WifiIndicators;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.StatusBarPipelineFlags;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileUiAdapter;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconsBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernShadeCarrierGroupMobileView;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.ShadeCarrierGroupMobileIconViewModel;
import com.android.systemui.util.CarrierConfigTracker;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeCarrierGroupController {
    public ActivityStarter mActivityStarter;
    public Handler mBgHandler;
    public Callback mCallback;
    public View[] mCarrierDividers;
    public ShadeCarrier[] mCarrierGroups;
    public CarrierTextManager mCarrierTextManager;
    public Context mContext;
    public CellSignalState[] mInfos;
    public boolean mIsSingleCarrier;
    public int[] mLastSignalLevel;
    public String[] mLastSignalLevelDescription;
    public boolean mListening;
    public ShadeCarrierGroupControllerLogger mLogger;
    public H mMainHandler;
    public MobileContextProvider mMobileContextProvider;
    public Lazy mMobileIconsViewModel;
    public NetworkController mNetworkController;
    public TextView mNoSimTextView;
    public OnSingleCarrierChangedListener mOnSingleCarrierChangedListener;
    public AnonymousClass1 mSignalCallback;
    public SlotIndexResolver mSlotIndexResolver;
    public StatusBarPipelineFlags mStatusBarPipelineFlags;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.carrier.ShadeCarrierGroupController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements SignalCallback {
        public /* synthetic */ ShadeCarrierGroupController this$0;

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

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setIsAirplaneMode(IconState iconState) {
            super.setIsAirplaneMode(iconState);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setMobileDataEnabled(boolean z) {
            super.setMobileDataEnabled(z);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public void setMobileDataIndicators(@NonNull MobileDataIndicators mobileDataIndicators) {
            ShadeCarrierGroupController shadeCarrierGroupController = this.this$0;
            H h = shadeCarrierGroupController.mMainHandler;
            int slotIndex = shadeCarrierGroupController.getSlotIndex(mobileDataIndicators.subId);
            if (slotIndex >= 3) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(slotIndex, "setMobileDataIndicators - slot: ", "ShadeCarrierGroup");
                return;
            }
            if (slotIndex == -1) {
                ListPopupWindow$$ExternalSyntheticOutline0.m(mobileDataIndicators.subId, "ShadeCarrierGroup", new StringBuilder("Invalid SIM slot index for subscription: "));
                return;
            }
            CellSignalState[] cellSignalStateArr = shadeCarrierGroupController.mInfos;
            IconState iconState = mobileDataIndicators.statusIcon;
            cellSignalStateArr[slotIndex] = new CellSignalState(iconState.visible, iconState.icon, iconState.contentDescription, mobileDataIndicators.typeContentDescription.toString(), mobileDataIndicators.roaming);
            if (h.hasMessages(1)) {
                return;
            }
            h.obtainMessage(1).sendToTarget();
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public final void setNoSims(boolean z, boolean z2) {
            ShadeCarrierGroupController shadeCarrierGroupController = this.this$0;
            H h = shadeCarrierGroupController.mMainHandler;
            if (z) {
                for (int i = 0; i < 3; i++) {
                    CellSignalState[] cellSignalStateArr = shadeCarrierGroupController.mInfos;
                    cellSignalStateArr[i] = cellSignalStateArr[i].changeVisibility(false);
                }
            }
            if (h.hasMessages(1)) {
                return;
            }
            h.obtainMessage(1).sendToTarget();
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setSubs(List list) {
            super.setSubs(list);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setWifiIndicators(WifiIndicators wifiIndicators) {
            super.setWifiIndicators(wifiIndicators);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.carrier.ShadeCarrierGroupController$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public /* synthetic */ ShadeCarrierGroupController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.this$0.setListening(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public class Builder {
        public final ActivityStarter mActivityStarter;
        public final CoroutineScope mAppScope;
        public final CarrierTextManager.Builder mCarrierTextControllerBuilder;
        public final Context mContext;
        public final Handler mHandler;
        public final KairosNetwork mKairosNetwork;
        public final ShadeCarrierGroupControllerLogger mLogger;
        public final Looper mLooper;
        public final MobileContextProvider mMobileContextProvider;
        public final MobileUiAdapter mMobileUiAdapter;
        public final Lazy mMobileUiAdapterKairos;
        public final NetworkController mNetworkController;
        public final SlotIndexResolver mSlotIndexResolver;
        public final StatusBarPipelineFlags mStatusBarPipelineFlags;
        public ShadeCarrierGroup mView;

        public Builder(ActivityStarter activityStarter, Handler handler, Looper looper, ShadeCarrierGroupControllerLogger shadeCarrierGroupControllerLogger, NetworkController networkController, CarrierTextManager.Builder builder, Context context, CarrierConfigTracker carrierConfigTracker, SlotIndexResolver slotIndexResolver, MobileUiAdapter mobileUiAdapter, MobileContextProvider mobileContextProvider, StatusBarPipelineFlags statusBarPipelineFlags, CoroutineScope coroutineScope, KairosNetwork kairosNetwork, Lazy lazy) {
            this.mActivityStarter = activityStarter;
            this.mHandler = handler;
            this.mLooper = looper;
            this.mLogger = shadeCarrierGroupControllerLogger;
            this.mNetworkController = networkController;
            this.mCarrierTextControllerBuilder = builder;
            this.mContext = context;
            this.mSlotIndexResolver = slotIndexResolver;
            this.mMobileUiAdapter = mobileUiAdapter;
            this.mMobileContextProvider = mobileContextProvider;
            this.mStatusBarPipelineFlags = statusBarPipelineFlags;
            this.mAppScope = coroutineScope;
            this.mKairosNetwork = kairosNetwork;
            this.mMobileUiAdapterKairos = lazy;
        }

        public final ShadeCarrierGroupController build() {
            ShadeCarrierGroup shadeCarrierGroup = this.mView;
            Looper looper = this.mLooper;
            Context context = this.mContext;
            ShadeCarrierGroupController shadeCarrierGroupController = new ShadeCarrierGroupController();
            shadeCarrierGroupController.mInfos = new CellSignalState[3];
            View[] viewArr = new View[2];
            shadeCarrierGroupController.mCarrierDividers = viewArr;
            shadeCarrierGroupController.mCarrierGroups = new ShadeCarrier[]{shadeCarrierGroup.getCarrier1View(), shadeCarrierGroup.getCarrier2View(), shadeCarrierGroup.getCarrier3View()};
            shadeCarrierGroupController.mLastSignalLevel = new int[3];
            shadeCarrierGroupController.mLastSignalLevelDescription = new String[3];
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = shadeCarrierGroupController;
            VarHandle.storeStoreFence();
            shadeCarrierGroupController.mSignalCallback = anonymousClass1;
            new ArrayList();
            shadeCarrierGroupController.mContext = context;
            shadeCarrierGroupController.mActivityStarter = this.mActivityStarter;
            shadeCarrierGroupController.mBgHandler = this.mHandler;
            shadeCarrierGroupController.mLogger = this.mLogger;
            shadeCarrierGroupController.mNetworkController = this.mNetworkController;
            StatusBarPipelineFlags statusBarPipelineFlags = this.mStatusBarPipelineFlags;
            shadeCarrierGroupController.mStatusBarPipelineFlags = statusBarPipelineFlags;
            shadeCarrierGroupController.mCarrierTextManager = this.mCarrierTextControllerBuilder.setShowAirplaneMode(false).setShowMissingSim(false).setDebugLocationString("Shade").build();
            shadeCarrierGroupController.mSlotIndexResolver = this.mSlotIndexResolver;
            ShadeCarrierGroupController$$ExternalSyntheticLambda3 shadeCarrierGroupController$$ExternalSyntheticLambda3 = new ShadeCarrierGroupController$$ExternalSyntheticLambda3();
            shadeCarrierGroupController$$ExternalSyntheticLambda3.f$0 = shadeCarrierGroupController;
            VarHandle.storeStoreFence();
            TextView noSimTextView = shadeCarrierGroup.getNoSimTextView();
            shadeCarrierGroupController.mNoSimTextView = noSimTextView;
            noSimTextView.setOnClickListener(shadeCarrierGroupController$$ExternalSyntheticLambda3);
            ShadeCarrierGroupController$$ExternalSyntheticLambda4 shadeCarrierGroupController$$ExternalSyntheticLambda4 = new ShadeCarrierGroupController$$ExternalSyntheticLambda4();
            shadeCarrierGroupController$$ExternalSyntheticLambda4.f$0 = shadeCarrierGroupController;
            VarHandle.storeStoreFence();
            ShadeCarrierGroupController$$ExternalSyntheticLambda5 shadeCarrierGroupController$$ExternalSyntheticLambda5 = new ShadeCarrierGroupController$$ExternalSyntheticLambda5();
            shadeCarrierGroupController$$ExternalSyntheticLambda5.f$0 = shadeCarrierGroupController;
            VarHandle.storeStoreFence();
            H h = new H(looper);
            h.mUpdateCarrierInfo = shadeCarrierGroupController$$ExternalSyntheticLambda4;
            h.mUpdateState = shadeCarrierGroupController$$ExternalSyntheticLambda5;
            shadeCarrierGroupController.mMainHandler = h;
            shadeCarrierGroupController.mCallback = new Callback();
            shadeCarrierGroupController.mMobileContextProvider = this.mMobileContextProvider;
            MobileUiAdapter mobileUiAdapter = this.mMobileUiAdapter;
            Lazy mobileIconsViewModel = mobileUiAdapter.getMobileIconsViewModel();
            shadeCarrierGroupController.mMobileIconsViewModel = mobileIconsViewModel;
            if (statusBarPipelineFlags.useNewShadeCarrierGroupMobileIcons()) {
                mobileUiAdapter.setShadeCarrierGroupController(shadeCarrierGroupController);
                MobileIconsBinder.bind(shadeCarrierGroup, (MobileIconsViewModel) mobileIconsViewModel.get());
            }
            viewArr[0] = shadeCarrierGroup.getCarrierDivider1();
            viewArr[1] = shadeCarrierGroup.getCarrierDivider2();
            for (int i = 0; i < 3; i++) {
                shadeCarrierGroupController.mInfos[i] = new CellSignalState(false, R.drawable.ic_shade_no_calling_sms, context.getText(R.string.accessibility_no_calling).toString(), "", false);
                shadeCarrierGroupController.mLastSignalLevel[i] = TelephonyIcons.MOBILE_CALL_STRENGTH_ICONS[0];
                shadeCarrierGroupController.mLastSignalLevelDescription[i] = context.getText(AccessibilityContentDescriptions.PHONE_SIGNAL_STRENGTH[0]).toString();
                shadeCarrierGroupController.mCarrierGroups[i].setOnClickListener(shadeCarrierGroupController$$ExternalSyntheticLambda3);
            }
            int i2 = 0;
            for (int i3 = 0; i3 < 3; i3++) {
                if (shadeCarrierGroupController.mInfos[i3].visible) {
                    i2++;
                }
            }
            shadeCarrierGroupController.mIsSingleCarrier = i2 == 1;
            shadeCarrierGroup.setImportantForAccessibility(1);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = shadeCarrierGroupController;
            VarHandle.storeStoreFence();
            shadeCarrierGroup.addOnAttachStateChangeListener(anonymousClass2);
            VarHandle.storeStoreFence();
            return shadeCarrierGroupController;
        }

        public Builder setShadeCarrierGroup(ShadeCarrierGroup shadeCarrierGroup) {
            this.mView = shadeCarrierGroup;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Callback implements CarrierTextManager.CarrierTextCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class H extends Handler {
        public CarrierTextManager.CarrierTextCallbackInfo mCarrierInfo;
        public ShadeCarrierGroupController$$ExternalSyntheticLambda4 mUpdateCarrierInfo;
        public ShadeCarrierGroupController$$ExternalSyntheticLambda5 mUpdateState;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                this.mUpdateCarrierInfo.accept(this.mCarrierInfo);
            } else if (i != 1) {
                super.handleMessage(message);
            } else {
                this.mUpdateState.run();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    class IconData {
        public int slotIndex;
        public int subId;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnSingleCarrierChangedListener {
        void onSingleCarrierChanged(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface SlotIndexResolver {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public class SubscriptionManagerSlotIndexResolver implements SlotIndexResolver {
    }

    public int getShadeCarrierVisibility(int i) {
        return this.mCarrierGroups[i].getVisibility();
    }

    public int getSlotIndex(int i) {
        ((SubscriptionManagerSlotIndexResolver) this.mSlotIndexResolver).getClass();
        return SubscriptionManager.getSlotIndex(i);
    }

    public final void handleUpdateState() {
        CellSignalState[] cellSignalStateArr = this.mInfos;
        H h = this.mMainHandler;
        if (!h.getLooper().isCurrentThread()) {
            if (h.hasMessages(1)) {
                return;
            }
            h.obtainMessage(1).sendToTarget();
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 3; i3++) {
            if (cellSignalStateArr[i3].visible) {
                i2++;
            }
        }
        boolean z = i2 == 1;
        if (z) {
            for (int i4 = 0; i4 < 3; i4++) {
                CellSignalState cellSignalState = cellSignalStateArr[i4];
                if (cellSignalState.visible && cellSignalState.mobileSignalIconId == R.drawable.ic_shade_sim_card) {
                    cellSignalStateArr[i4] = new CellSignalState(true, R.drawable.ic_blank, "", "", false);
                }
            }
        }
        if (!this.mStatusBarPipelineFlags.useNewShadeCarrierGroupMobileIcons()) {
            for (int i5 = 0; i5 < 3; i5++) {
                this.mCarrierGroups[i5].updateState(cellSignalStateArr[i5], z);
            }
        }
        this.mCarrierDividers[0].setVisibility((cellSignalStateArr[0].visible && cellSignalStateArr[1].visible) ? 0 : 8);
        View view = this.mCarrierDividers[1];
        if ((!cellSignalStateArr[1].visible || !cellSignalStateArr[2].visible) && (!cellSignalStateArr[0].visible || !cellSignalStateArr[2].visible)) {
            i = 8;
        }
        view.setVisibility(i);
        if (this.mIsSingleCarrier != z) {
            this.mIsSingleCarrier = z;
            OnSingleCarrierChangedListener onSingleCarrierChangedListener = this.mOnSingleCarrierChangedListener;
            if (onSingleCarrierChangedListener != null) {
                onSingleCarrierChangedListener.onSingleCarrierChanged(z);
            }
        }
    }

    public List<IconData> processSubIdList(List<Integer> list) {
        Stream<Integer> streamLimit = list.stream().limit(3L);
        ShadeCarrierGroupController$$ExternalSyntheticLambda1 shadeCarrierGroupController$$ExternalSyntheticLambda1 = new ShadeCarrierGroupController$$ExternalSyntheticLambda1();
        shadeCarrierGroupController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return streamLimit.map(shadeCarrierGroupController$$ExternalSyntheticLambda1).filter(new ShadeCarrierGroupController$$ExternalSyntheticLambda2()).toList();
    }

    public void setListening(boolean z) {
        if (z == this.mListening) {
            return;
        }
        this.mListening = z;
        Handler handler = this.mBgHandler;
        ShadeCarrierGroupController$$ExternalSyntheticLambda0 shadeCarrierGroupController$$ExternalSyntheticLambda0 = new ShadeCarrierGroupController$$ExternalSyntheticLambda0();
        shadeCarrierGroupController$$ExternalSyntheticLambda0.f$0 = this;
        shadeCarrierGroupController$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        handler.post(shadeCarrierGroupController$$ExternalSyntheticLambda0);
    }

    public void setOnSingleCarrierChangedListener(@Nullable OnSingleCarrierChangedListener onSingleCarrierChangedListener) {
        this.mOnSingleCarrierChangedListener = onSingleCarrierChangedListener;
    }

    public final void updateModernMobileIcons(List list) {
        Lazy lazy = this.mMobileIconsViewModel;
        ShadeCarrier[] shadeCarrierArr = this.mCarrierGroups;
        if (!this.mStatusBarPipelineFlags.useNewShadeCarrierGroupMobileIcons()) {
            Log.d("ShadeCarrierGroup", "ignoring new pipeline callback because new mobile icon is disabled");
            return;
        }
        for (ShadeCarrier shadeCarrier : shadeCarrierArr) {
            ModernShadeCarrierGroupMobileView modernShadeCarrierGroupMobileView = shadeCarrier.mModernMobileView;
            if (modernShadeCarrierGroupMobileView != null) {
                shadeCarrier.removeView(modernShadeCarrierGroupMobileView);
                shadeCarrier.mModernMobileView = null;
            }
        }
        for (IconData iconData : processSubIdList(list)) {
            int i = iconData.slotIndex;
            int i2 = iconData.subId;
            ShadeCarrier shadeCarrier2 = shadeCarrierArr[i];
            ModernShadeCarrierGroupMobileView modernShadeCarrierGroupMobileViewConstructAndBind = ModernShadeCarrierGroupMobileView.constructAndBind(this.mMobileContextProvider.getMobileContextForSub(i2, this.mContext), ((MobileIconsViewModel) lazy.get()).getLogger(), "mobile_carrier_shade_group", (ShadeCarrierGroupMobileIconViewModel) ((MobileIconsViewModel) lazy.get()).viewModelForSub(i2, StatusBarLocation.SHADE_CARRIER_GROUP));
            shadeCarrier2.mModernMobileView = modernShadeCarrierGroupMobileViewConstructAndBind;
            shadeCarrier2.mMobileGroup.setVisibility(8);
            shadeCarrier2.mSpacer.setVisibility(8);
            shadeCarrier2.mCarrierText.setVisibility(8);
            shadeCarrier2.addView(modernShadeCarrierGroupMobileViewConstructAndBind);
        }
    }
}
