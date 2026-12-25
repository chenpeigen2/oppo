package com.android.systemui.battery;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.ViewController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BatteryMeterViewController extends ViewController {
    public final BatteryController mBatteryController;
    public final AnonymousClass3 mBatteryStateChangeCallback;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass1 mConfigurationListener;
    public final ContentResolver mContentResolver;
    public final FeatureFlags mFeatureFlags;
    public boolean mIsSubscribedForTunerUpdates;
    public final StatusBarLocation mLocation;
    public final Handler mMainHandler;
    public final SettingObserver mSettingObserver;
    public final String mSlotBattery;
    public final AnonymousClass2 mTunable;
    public final TunerService mTunerService;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.battery.BatteryMeterViewController$1, reason: invalid class name */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ BatteryMeterViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() throws Resources.NotFoundException {
            BatteryMeterView batteryMeterView = (BatteryMeterView) this.this$0.mView;
            Resources resources = batteryMeterView.getContext().getResources();
            TypedValue typedValue = new TypedValue();
            resources.getValue(R.dimen.status_bar_icon_scale_factor, typedValue, true);
            float f = typedValue.getFloat();
            batteryMeterView.mBatteryIconView.setLayoutParams(new LinearLayout.LayoutParams(Math.round(resources.getDimensionPixelSize(R.dimen.status_bar_battery_unified_icon_width) * f), Math.round(resources.getDimensionPixelSize(R.dimen.status_bar_battery_unified_icon_height) * f)));
            batteryMeterView.mBatteryIconView.invalidateDrawable(batteryMeterView.mUnifiedBattery);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.battery.BatteryMeterViewController$2, reason: invalid class name */
    public final class AnonymousClass2 implements TunerService.Tunable {
        public /* synthetic */ BatteryMeterViewController this$0;

        @Override // com.android.systemui.tuner.TunerService.Tunable
        public final void onTuningChanged(String str, String str2) {
            BatteryMeterViewController batteryMeterViewController = this.this$0;
            if (ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY.equals(str)) {
                ((BatteryMeterView) batteryMeterViewController.mView).setVisibility(StatusBarIconController.getIconHideList(batteryMeterViewController.getContext(), str2).contains(batteryMeterViewController.mSlotBattery) ? 8 : 0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.battery.BatteryMeterViewController$3, reason: invalid class name */
    public final class AnonymousClass3 implements BatteryController.BatteryStateChangeCallback {
        public /* synthetic */ BatteryMeterViewController this$0;

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback, com.android.systemui.Dumpable
        public final void dump(PrintWriter printWriter, String[] strArr) {
            String str;
            String str2;
            String str3;
            printWriter.print(toString());
            StringBuilder sb = new StringBuilder(" location=");
            BatteryMeterViewController batteryMeterViewController = this.this$0;
            sb.append(batteryMeterViewController.mLocation);
            printWriter.println(sb.toString());
            BatteryMeterView batteryMeterView = (BatteryMeterView) batteryMeterViewController.mView;
            if (batteryMeterView.mDrawable == null) {
                str = null;
            } else {
                str = batteryMeterView.mDrawable.getPowerSaveEnabled() + "";
            }
            if (batteryMeterView.mDrawable == null) {
                str2 = null;
            } else {
                str2 = batteryMeterView.mDrawable.getDisplayShield() + "";
            }
            if (batteryMeterView.mDrawable == null) {
                str3 = null;
            } else {
                str3 = batteryMeterView.mDrawable.getCharging() + "";
            }
            TextView textView = batteryMeterView.mBatteryPercentView;
            CharSequence text = textView != null ? textView.getText() : null;
            printWriter.println("  BatteryMeterView:");
            printWriter.println("    mDrawable.getPowerSave: " + str);
            printWriter.println("    mDrawable.getDisplayShield: " + str2);
            printWriter.println("    mDrawable.getCharging: " + str3);
            printWriter.println("    mBatteryPercentView.getText(): " + ((Object) text));
            printWriter.println("    mTextColor: #" + Integer.toHexString(0));
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    mBatteryStateUnknown: "), batteryMeterView.mBatteryStateUnknown, printWriter, "    mIsIncompatibleCharging: "), batteryMeterView.mIsIncompatibleCharging, printWriter, "    mPluggedIn: "), batteryMeterView.mPluggedIn, printWriter, "    mLevel: "), batteryMeterView.mLevel, printWriter, "    mMode: "), batteryMeterView.mShowPercentMode, printWriter, "    mUnifiedBatteryState: ");
            sbM.append(batteryMeterView.mUnifiedBatteryState);
            printWriter.println(sbM.toString());
        }

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
            ((BatteryMeterView) this.this$0.mView).onBatteryLevelChanged(i, z);
        }

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onBatteryUnknownStateChanged(boolean z) {
            ((BatteryMeterView) this.this$0.mView).onBatteryUnknownStateChanged(z);
        }

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onIsBatteryDefenderChanged(boolean z) {
            ((BatteryMeterView) this.this$0.mView).onIsBatteryDefenderChanged(z);
        }

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onIsIncompatibleChargingChanged(boolean z) {
            BatteryMeterViewController batteryMeterViewController = this.this$0;
            if (batteryMeterViewController.mFeatureFlags.isEnabled(Flags.INCOMPATIBLE_CHARGING_BATTERY_ICON)) {
                ((BatteryMeterView) batteryMeterViewController.mView).onIsIncompatibleChargingChanged(z);
            }
        }

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onPowerSaveChanged(boolean z) {
            ((BatteryMeterView) this.this$0.mView).onPowerSaveChanged(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Factory {
        public final BatteryController mBatteryController;
        public final ConfigurationController mConfigurationController;
        public final ContentResolver mContentResolver;
        public final FeatureFlags mFeatureFlags;
        public final Handler mMainHandler;
        public final TunerService mTunerService;
        public final UserTracker mUserTracker;

        public Factory(UserTracker userTracker, ConfigurationController configurationController, TunerService tunerService, Handler handler, ContentResolver contentResolver, FeatureFlags featureFlags, BatteryController batteryController) {
            this.mUserTracker = userTracker;
            this.mConfigurationController = configurationController;
            this.mTunerService = tunerService;
            this.mMainHandler = handler;
            this.mContentResolver = contentResolver;
            this.mFeatureFlags = featureFlags;
            this.mBatteryController = batteryController;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingObserver extends ContentObserver {
        public SettingObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            ((BatteryMeterView) BatteryMeterViewController.this.mView).updateShowPercent();
            if (TextUtils.equals(uri.getLastPathSegment(), "battery_estimates_last_update_time")) {
                ((BatteryMeterView) BatteryMeterViewController.this.mView).updatePercentText();
            }
        }
    }

    public BatteryMeterViewController(BatteryMeterView batteryMeterView, StatusBarLocation statusBarLocation, UserTracker userTracker, ConfigurationController configurationController, TunerService tunerService, Handler handler, ContentResolver contentResolver, FeatureFlags featureFlags, BatteryController batteryController) {
        super(batteryMeterView);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTunable = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryStateChangeCallback = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass4;
        this.mLocation = statusBarLocation;
        this.mUserTracker = userTracker;
        this.mConfigurationController = configurationController;
        this.mTunerService = tunerService;
        this.mMainHandler = handler;
        this.mContentResolver = contentResolver;
        this.mFeatureFlags = featureFlags;
        this.mBatteryController = batteryController;
        Objects.requireNonNull(batteryController);
        BatteryMeterViewController$$ExternalSyntheticLambda0 batteryMeterViewController$$ExternalSyntheticLambda0 = new BatteryMeterViewController$$ExternalSyntheticLambda0();
        batteryMeterViewController$$ExternalSyntheticLambda0.f$0 = batteryController;
        VarHandle.storeStoreFence();
        batteryMeterView.setBatteryEstimateFetcher(batteryMeterViewController$$ExternalSyntheticLambda0);
        this.mSlotBattery = getResources().getString(17042135);
        this.mSettingObserver = new SettingObserver(handler);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        if (!this.mIsSubscribedForTunerUpdates) {
            this.mTunerService.addTunable(this.mTunable, ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY);
            this.mIsSubscribedForTunerUpdates = true;
        }
        ((BatteryControllerImpl) this.mBatteryController).addCallback(this.mBatteryStateChangeCallback);
        UserTracker userTracker = this.mUserTracker;
        int userId = userTracker.getUserId();
        ContentResolver contentResolver = this.mContentResolver;
        Uri uriFor = Settings.System.getUriFor("status_bar_show_battery_percent");
        SettingObserver settingObserver = this.mSettingObserver;
        contentResolver.registerContentObserver(uriFor, false, settingObserver, userId);
        this.mContentResolver.registerContentObserver(Settings.Global.getUriFor("battery_estimates_last_update_time"), false, settingObserver);
        userTracker.addCallback(this.mUserChangedCallback, new HandlerExecutor(this.mMainHandler));
        ((BatteryMeterView) this.mView).updateShowPercent();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        if (this.mIsSubscribedForTunerUpdates) {
            this.mTunerService.removeTunable(this.mTunable);
            this.mIsSubscribedForTunerUpdates = false;
        }
        ((BatteryControllerImpl) this.mBatteryController).removeCallback(this.mBatteryStateChangeCallback);
        this.mUserTracker.removeCallback(this.mUserChangedCallback);
        this.mContentResolver.unregisterContentObserver(this.mSettingObserver);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.battery.BatteryMeterViewController$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass4 implements UserTracker.Callback {
        public /* synthetic */ BatteryMeterViewController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            BatteryMeterViewController batteryMeterViewController = this.this$0;
            ContentResolver contentResolver = batteryMeterViewController.mContentResolver;
            SettingObserver settingObserver = batteryMeterViewController.mSettingObserver;
            contentResolver.unregisterContentObserver(settingObserver);
            batteryMeterViewController.mContentResolver.registerContentObserver(Settings.System.getUriFor("status_bar_show_battery_percent"), false, settingObserver, i);
            ((BatteryMeterView) batteryMeterViewController.mView).updateShowPercent();
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
