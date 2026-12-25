package com.oplus.systemui.keyguard.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;
import android.content.res.Resources;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.clock.ClockExtraTextController;
import com.oplusos.systemui.common.feature.ChargingFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockExtraTextView extends NumberFontVariationTextView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ClockExtraTextView";
    private final ClockExtraTextController.ClockExtraTextCallback mCallback;
    private final ClockExtraTextController mClockExtraTextController;
    public int mLastFont;
    private String mLastLocale;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CarrierTextTransformationMethod extends SingleLineTransformationMethod {
        public final boolean mAllCaps;
        private final Locale mLocale;

        public CarrierTextTransformationMethod(ClockExtraTextView clockExtraTextView, Context context, boolean z) {
            this.mLocale = context.getResources().getConfiguration().locale;
            this.mAllCaps = z;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            return this.mAllCaps ? transformation.toString().toUpperCase(this.mLocale) : transformation;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ClockExtraTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        ClockExtraTextView$mCallback$1 clockExtraTextView$mCallback$1 = new ClockExtraTextView$mCallback$1();
        clockExtraTextView$mCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = clockExtraTextView$mCallback$1;
        this.mLastLocale = ((TextView) this).mContext.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags();
        this.mLastFont = OplusBaseConfigurationAddon.getFlipFont(getResources().getConfiguration());
        this.mClockExtraTextController = new ClockExtraTextController(((TextView) this).mContext);
        setTransformationMethod(new CarrierTextTransformationMethod(this, ((TextView) this).mContext, false));
        ChargingFeatureOption.INSTANCE.getClass();
    }

    @Override // com.oplus.systemui.keyguard.view.NumberFontVariationTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ClockExtraTextController clockExtraTextController = this.mClockExtraTextController;
        if (clockExtraTextController != null) {
            clockExtraTextController.setListening(this.mCallback);
        }
    }

    @Override // com.oplus.systemui.keyguard.view.NumberFontVariationTextView, android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        boolean z;
        super.onConfigurationChanged(configuration);
        int flipFont = OplusBaseConfigurationAddon.getFlipFont(configuration);
        String languageTags = configuration.getLocales().toLanguageTags();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("mLastFont = ", this.mLastFont, flipFont, " newFont = ", "ClockExtraTextView-->"));
        }
        boolean z2 = true;
        if (flipFont != this.mLastFont) {
            this.mLastFont = flipFont;
            z = true;
        } else {
            z = false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("mLastLocale = ", this.mLastLocale, " newLocale = ", languageTags, "ClockExtraTextView-->"));
        }
        if (Intrinsics.areEqual(languageTags, this.mLastLocale)) {
            z2 = z;
        } else {
            this.mLastLocale = languageTags;
        }
        ClockExtraTextController clockExtraTextController = this.mClockExtraTextController;
        if (clockExtraTextController == null || !z2) {
            return;
        }
        clockExtraTextController.updateExtraText();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ClockExtraTextController clockExtraTextController = this.mClockExtraTextController;
        if (clockExtraTextController != null) {
            clockExtraTextController.setListening(null);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setSelected(((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mDeviceInteractive);
    }

    public final void setCurrentLevel(String str) {
        Context applicationContext;
        Resources resources;
        Context context = getContext();
        setText((context == null || (applicationContext = context.getApplicationContext()) == null || (resources = applicationContext.getResources()) == null) ? null : resources.getString(R.string.keyguard_battery_level_current, str));
    }
}
