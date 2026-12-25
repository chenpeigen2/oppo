package com.android.systemui.shade.carrier;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.settingslib.Utils;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernShadeCarrierGroupMobileView;
import com.android.systemui.util.LargeScreenUtils;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ShadeCarrier extends LinearLayout {
    public TextView mCarrierText;
    public boolean mIsSingleCarrier;
    public CellSignalState mLastSignalState;
    public View mMobileGroup;
    public ImageView mMobileRoaming;
    public ImageView mMobileSignal;
    public boolean mMobileSignalInitialized;
    public ModernShadeCarrierGroupMobileView mModernMobileView;
    public View mSpacer;

    public ShadeCarrier(Context context) {
        super(context);
        this.mMobileSignalInitialized = false;
    }

    public View getRSSIView() {
        return this.mMobileGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mCarrierText.setMaxEms(LargeScreenUtils.shouldUseLargeScreenShadeHeader(getResources()) ? Integer.MAX_VALUE : getResources().getInteger(R.integer.shade_carrier_max_em));
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mMobileGroup = findViewById(R.id.mobile_combo);
        this.mMobileRoaming = (ImageView) findViewById(R.id.mobile_roaming);
        this.mMobileSignal = (ImageView) findViewById(R.id.mobile_signal);
        this.mCarrierText = (TextView) findViewById(R.id.shade_carrier_text);
        this.mSpacer = findViewById(R.id.spacer);
        this.mCarrierText.setMaxEms(LargeScreenUtils.shouldUseLargeScreenShadeHeader(getResources()) ? Integer.MAX_VALUE : getResources().getInteger(R.integer.shade_carrier_max_em));
    }

    public void setCarrierText(CharSequence charSequence) {
        this.mCarrierText.setText(charSequence);
    }

    public final void updateState(CellSignalState cellSignalState, boolean z) {
        if (Objects.equals(cellSignalState, this.mLastSignalState) && z == this.mIsSingleCarrier) {
            return;
        }
        this.mLastSignalState = cellSignalState;
        this.mIsSingleCarrier = z;
        boolean z2 = cellSignalState.visible;
        boolean z3 = cellSignalState.roaming;
        boolean z4 = z2 && !z;
        this.mMobileGroup.setVisibility(z4 ? 0 : 8);
        this.mSpacer.setVisibility(z ? 0 : 8);
        if (z4) {
            this.mMobileRoaming.setVisibility(z3 ? 0 : 8);
            ColorStateList colorAttr = Utils.getColorAttr(android.R.attr.textColorPrimary, ((LinearLayout) this).mContext);
            this.mMobileRoaming.setImageTintList(colorAttr);
            this.mMobileSignal.setImageTintList(colorAttr);
            if (!this.mMobileSignalInitialized) {
                this.mMobileSignalInitialized = true;
                this.mMobileSignal.setImageDrawable(new SignalDrawable(((LinearLayout) this).mContext));
            }
            this.mMobileSignal.setImageLevel(cellSignalState.mobileSignalIconId);
            StringBuilder sb = new StringBuilder();
            String str = cellSignalState.contentDescription;
            if (str != null) {
                sb.append(str);
                sb.append(", ");
            }
            if (z3) {
                sb.append(((LinearLayout) this).mContext.getString(R.string.data_connection_roaming));
                sb.append(", ");
            }
            String str2 = cellSignalState.typeContentDescription;
            if (TextUtils.equals(str2, ((LinearLayout) this).mContext.getString(R.string.data_connection_no_internet)) || TextUtils.equals(str2, ((LinearLayout) this).mContext.getString(R.string.cell_data_off_content_description)) || TextUtils.equals(str2, ((LinearLayout) this).mContext.getString(R.string.not_default_data_content_description))) {
                sb.append(cellSignalState.typeContentDescription);
            }
            this.mMobileSignal.setContentDescription(sb);
        }
    }

    public ShadeCarrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMobileSignalInitialized = false;
    }

    public ShadeCarrier(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMobileSignalInitialized = false;
    }

    public ShadeCarrier(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mMobileSignalInitialized = false;
    }
}
