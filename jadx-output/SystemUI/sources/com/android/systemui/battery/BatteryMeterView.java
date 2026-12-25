package com.android.systemui.battery;

import android.animation.Animator;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.systemui.DejankUtils;
import com.android.systemui.DualToneHandler;
import com.android.systemui.R;
import com.android.systemui.battery.unified.BatteryColors;
import com.android.systemui.battery.unified.BatteryDrawableState;
import com.android.systemui.battery.unified.BatteryLayersDrawable;
import com.android.systemui.battery.unified.ColorProfile;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.res.R$styleable;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.BatteryControllerImpl$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BatteryMeterView extends LinearLayout implements DarkIconDispatcher.DarkReceiver {
    public static final /* synthetic */ int $r8$clinit = 0;
    public BatteryEstimateFetcher mBatteryEstimateFetcher;
    public final ImageView mBatteryIconView;
    public TextView mBatteryPercentView;
    public boolean mBatteryStateUnknown;
    public final AccessorizedBatteryDrawable mDrawable;
    public final DualToneHandler mDualToneHandler;
    public String mEstimateText;
    public boolean mIsBatteryDefender;
    public boolean mIsIncompatibleCharging;
    public boolean mIsStaticColor;
    public int mLevel;
    public final int mPercentageStyleId;
    public boolean mPluggedIn;
    public boolean mPowerSaveEnabled;
    public final boolean mShowPercentAvailable;
    public int mShowPercentMode;
    public final BatteryLayersDrawable mUnifiedBattery;
    public BatteryColors mUnifiedBatteryColors;
    public BatteryDrawableState mUnifiedBatteryState;
    public Drawable mUnknownStateDrawable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BatteryEstimateFetcher {
    }

    public BatteryMeterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mShowPercentMode = 0;
        this.mEstimateText = null;
        this.mIsStaticColor = false;
        this.mUnifiedBatteryColors = BatteryColors.LIGHT_THEME_COLORS;
        this.mUnifiedBatteryState = BatteryDrawableState.Companion.getDefaultInitialState();
        setOrientation(0);
        setGravity(8388627);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BatteryMeterView, i, 0);
        int color = typedArrayObtainStyledAttributes.getColor(0, context.getColor(R.color.meter_background_color));
        this.mPercentageStyleId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        this.mDrawable = new AccessorizedBatteryDrawable(context, color);
        typedArrayObtainStyledAttributes.recycle();
        this.mShowPercentAvailable = context.getResources().getBoolean(android.R.bool.config_bg_current_drain_monitor_enabled);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(200L);
        layoutTransition.setAnimator(2, ObjectAnimator.ofFloat((Object) null, "alpha", 0.0f, 1.0f));
        layoutTransition.setInterpolator(2, Interpolators.ALPHA_IN);
        Animator animatorOfFloat = ObjectAnimator.ofFloat((Object) null, "alpha", 1.0f, 0.0f);
        layoutTransition.setInterpolator(3, Interpolators.ALPHA_OUT);
        layoutTransition.setAnimator(3, animatorOfFloat);
        layoutTransition.setAnimator(0, null);
        layoutTransition.setAnimator(1, null);
        layoutTransition.setAnimator(4, null);
        setLayoutTransition(layoutTransition);
        ImageView imageView = new ImageView(context);
        this.mBatteryIconView = imageView;
        BatteryLayersDrawable batteryLayersDrawableNewBatteryDrawable = BatteryLayersDrawable.Companion.newBatteryDrawable(context, this.mUnifiedBatteryState);
        this.mUnifiedBattery = batteryLayersDrawableNewBatteryDrawable;
        imageView.setImageDrawable(batteryLayersDrawableNewBatteryDrawable);
        addView(imageView, new ViewGroup.MarginLayoutParams(getResources().getDimensionPixelSize(R.dimen.status_bar_battery_unified_icon_width), getResources().getDimensionPixelSize(R.dimen.status_bar_battery_unified_icon_height)));
        updateShowPercent();
        this.mDualToneHandler = new DualToneHandler(context);
        onDarkChanged(new ArrayList(), 0.0f, DarkIconDispatcher.DEFAULT_ICON_TINT);
        setClipChildren(false);
        setClipToPadding(false);
    }

    private ColorProfile getCurrentColorProfile() {
        boolean z = this.mPowerSaveEnabled;
        boolean z2 = this.mIsBatteryDefender;
        boolean z3 = this.mPluggedIn;
        boolean z4 = this.mLevel <= 20;
        if (z3) {
            return ColorProfile.Active;
        }
        if (z) {
            return ColorProfile.Warning;
        }
        if (!z2 && z4) {
            return ColorProfile.Error;
        }
        return ColorProfile.None;
    }

    private Drawable getUnknownStateDrawable() {
        if (this.mUnknownStateDrawable == null) {
            Drawable drawable = ((LinearLayout) this).mContext.getDrawable(R.drawable.ic_battery_unknown);
            this.mUnknownStateDrawable = drawable;
            drawable.setTint(0);
        }
        return this.mUnknownStateDrawable;
    }

    private void setBatteryDrawableState(BatteryDrawableState batteryDrawableState) {
        this.mUnifiedBatteryState = batteryDrawableState;
        this.mUnifiedBattery.setBatteryState(batteryDrawableState);
    }

    public final Drawable getBatteryAttribution(boolean z) {
        int i = this.mPowerSaveEnabled ? R.drawable.battery_unified_attr_powersave : this.mIsBatteryDefender ? R.drawable.battery_unified_attr_defend : z ? R.drawable.battery_unified_attr_charging : 0;
        if (i > 0) {
            return ((LinearLayout) this).mContext.getDrawable(i);
        }
        return null;
    }

    public TextView getBatteryPercentView() {
        return this.mBatteryPercentView;
    }

    public CharSequence getBatteryPercentViewText() {
        return this.mBatteryPercentView.getText();
    }

    public BatteryDrawableState getUnifiedBatteryState() {
        return this.mUnifiedBatteryState;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public boolean isCharging() {
        return this.mPluggedIn && !this.mIsIncompatibleCharging;
    }

    public final void onBatteryLevelChanged(int i, boolean z) {
        boolean zIsCharging = isCharging();
        this.mPluggedIn = z;
        this.mLevel = i;
        boolean zIsCharging2 = isCharging();
        this.mDrawable.setCharging(zIsCharging2);
        this.mDrawable.setBatteryLevel(i);
        updatePercentText();
        Drawable attribution = this.mUnifiedBatteryState.getAttribution();
        if (zIsCharging2 != zIsCharging) {
            attribution = getBatteryAttribution(zIsCharging2);
        }
        setBatteryDrawableState(new BatteryDrawableState(i, this.mUnifiedBatteryState.getShowPercent(), getCurrentColorProfile(), attribution));
    }

    public final void onBatteryUnknownStateChanged(boolean z) {
        if (this.mBatteryStateUnknown == z) {
            return;
        }
        this.mBatteryStateUnknown = z;
        updateContentDescription();
        boolean z2 = this.mBatteryStateUnknown;
        ImageView imageView = this.mBatteryIconView;
        if (z2) {
            imageView.setImageDrawable(getUnknownStateDrawable());
        } else {
            imageView.setImageDrawable(this.mDrawable);
        }
        updateShowPercent();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TextView textView = this.mBatteryPercentView;
        if (textView != null) {
            removeView(textView);
            this.mBatteryPercentView = null;
        }
        updateShowPercent();
        this.mDrawable.notifyDensityChanged();
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public final void onDarkChanged(ArrayList arrayList, float f, int i) {
        if (this.mIsStaticColor || this.mUnifiedBattery == null) {
            return;
        }
        if (!DarkIconDispatcher.isInAreas(arrayList, this)) {
            BatteryColors.DarkThemeColors darkThemeColors = BatteryColors.DARK_THEME_COLORS;
            this.mUnifiedBatteryColors = darkThemeColors;
            this.mUnifiedBattery.setColors(darkThemeColors);
        } else {
            if (f < 0.5d) {
                this.mUnifiedBatteryColors = BatteryColors.DARK_THEME_COLORS;
            } else {
                this.mUnifiedBatteryColors = BatteryColors.LIGHT_THEME_COLORS;
            }
            this.mUnifiedBattery.setColors(this.mUnifiedBatteryColors);
        }
    }

    public final void onIsBatteryDefenderChanged(boolean z) {
        boolean z2 = this.mIsBatteryDefender != z;
        this.mIsBatteryDefender = z;
        if (z2) {
            updateContentDescription();
            setBatteryDrawableState(new BatteryDrawableState(this.mUnifiedBatteryState.getLevel(), this.mUnifiedBatteryState.getShowPercent(), getCurrentColorProfile(), getBatteryAttribution(isCharging())));
        }
    }

    public final void onIsIncompatibleChargingChanged(boolean z) {
        boolean z2 = this.mIsIncompatibleCharging != z;
        this.mIsIncompatibleCharging = z;
        if (z2) {
            setBatteryDrawableState(new BatteryDrawableState(this.mUnifiedBatteryState.getLevel(), this.mUnifiedBatteryState.getShowPercent(), getCurrentColorProfile(), getBatteryAttribution(isCharging())));
            updateContentDescription();
        }
    }

    public final void onPowerSaveChanged(boolean z) {
        if (z == this.mPowerSaveEnabled) {
            return;
        }
        this.mPowerSaveEnabled = z;
        setBatteryDrawableState(new BatteryDrawableState(this.mUnifiedBatteryState.getLevel(), this.mUnifiedBatteryState.getShowPercent(), getCurrentColorProfile(), getBatteryAttribution(isCharging())));
    }

    public void setBatteryEstimateFetcher(BatteryEstimateFetcher batteryEstimateFetcher) {
        this.mBatteryEstimateFetcher = batteryEstimateFetcher;
    }

    public void setColorsFromContext(Context context) {
        if (context == null) {
            return;
        }
        this.mDualToneHandler.setColorsFromContext(context);
    }

    public void setForceShowPercent(boolean z) {
        setPercentShowMode(z ? 1 : 0);
    }

    public void setPercentShowMode(int i) {
        if (i == this.mShowPercentMode) {
            return;
        }
        this.mShowPercentMode = i;
        updateShowPercent();
        updatePercentText();
    }

    public void setStaticColor(boolean z) {
        this.mIsStaticColor = z;
    }

    public void setUnifiedBatteryColors(BatteryColors batteryColors) {
        this.mUnifiedBatteryColors = batteryColors;
        this.mUnifiedBattery.setColors(batteryColors);
    }

    public final void updateContentDescription() {
        String string;
        Context context = getContext();
        if (this.mBatteryStateUnknown) {
            string = context.getString(R.string.accessibility_battery_unknown);
        } else if (this.mShowPercentMode == 3 && !TextUtils.isEmpty(this.mEstimateText)) {
            string = context.getString(this.mIsBatteryDefender ? R.string.accessibility_battery_level_charging_paused_with_estimate : R.string.accessibility_battery_level_with_estimate, Integer.valueOf(this.mLevel), this.mEstimateText);
        } else if (this.mIsBatteryDefender) {
            string = context.getString(R.string.accessibility_battery_level_charging_paused, Integer.valueOf(this.mLevel));
        } else {
            boolean zIsCharging = isCharging();
            int i = this.mLevel;
            string = zIsCharging ? context.getString(R.string.accessibility_battery_level_charging, Integer.valueOf(i)) : context.getString(R.string.accessibility_battery_level, Integer.valueOf(i));
        }
        setContentDescription(string);
    }

    public final void updatePercentText() {
        if (this.mShowPercentMode != 3 || this.mBatteryEstimateFetcher == null || isCharging()) {
            TextView textView = this.mBatteryPercentView;
            if (textView != null) {
                this.mEstimateText = null;
                textView.setText((CharSequence) null);
            }
            updateContentDescription();
            return;
        }
        BatteryEstimateFetcher batteryEstimateFetcher = this.mBatteryEstimateFetcher;
        BatteryMeterView$$ExternalSyntheticLambda1 batteryMeterView$$ExternalSyntheticLambda1 = new BatteryMeterView$$ExternalSyntheticLambda1();
        batteryMeterView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        BatteryControllerImpl batteryControllerImpl = (BatteryControllerImpl) ((BatteryMeterViewController$$ExternalSyntheticLambda0) batteryEstimateFetcher).f$0;
        synchronized (batteryControllerImpl.mFetchCallbacks) {
            batteryControllerImpl.mFetchCallbacks.add(batteryMeterView$$ExternalSyntheticLambda1);
        }
        if (batteryControllerImpl.mFetchingEstimate) {
            return;
        }
        batteryControllerImpl.mFetchingEstimate = true;
        Handler handler = batteryControllerImpl.mBgHandler;
        BatteryControllerImpl$$ExternalSyntheticLambda0 batteryControllerImpl$$ExternalSyntheticLambda0 = new BatteryControllerImpl$$ExternalSyntheticLambda0(0);
        batteryControllerImpl$$ExternalSyntheticLambda0.f$0 = batteryControllerImpl;
        VarHandle.storeStoreFence();
        handler.post(batteryControllerImpl$$ExternalSyntheticLambda0);
    }

    public final void updateShowPercent() {
        if (!this.mShowPercentAvailable || this.mUnifiedBattery == null) {
            return;
        }
        int i = this.mShowPercentMode;
        boolean z = i == 1 || i == 3;
        if (!this.mBatteryStateUnknown && !z && i != 2) {
            BatteryMeterView$$ExternalSyntheticLambda0 batteryMeterView$$ExternalSyntheticLambda0 = new BatteryMeterView$$ExternalSyntheticLambda0();
            batteryMeterView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            z = ((Integer) DejankUtils.whitelistIpcs(batteryMeterView$$ExternalSyntheticLambda0)).intValue() != 0;
        }
        setBatteryDrawableState(new BatteryDrawableState(this.mUnifiedBatteryState.getLevel(), z, this.mUnifiedBatteryState.getColor(), this.mUnifiedBatteryState.getAttribution()));
        if (this.mShowPercentMode != 3) {
            removeView(this.mBatteryPercentView);
            this.mBatteryPercentView = null;
        }
    }

    public BatteryMeterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
