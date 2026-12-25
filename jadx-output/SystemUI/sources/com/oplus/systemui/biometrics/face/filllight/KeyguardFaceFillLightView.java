package com.oplus.systemui.biometrics.face.filllight;

import android.content.Context;
import android.content.res.OplusBaseConfigurationAddon;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardFaceFillLightView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardFaceFillLightView";
    public int lastFont;
    private String lastFontVariation;
    private TextView mContent;
    private final Context mContext;
    private TextView mDismiss;
    private ImageView mFaceView;
    private String mLanguageTags;
    private TextView mTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ KeyguardFaceFillLightView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        Log.d(TAG, "onAttachedToWindow");
        IDreamPolicy iDreamPolicy = DreamHelper.getInstance().mDreamPolicy;
        if (iDreamPolicy != null) {
            iDreamPolicy.removeDream();
        }
        String languageTags = this.mContext.getResources().getConfiguration().getLocales().toLanguageTags();
        Context context = this.mContext;
        String str = this.mLanguageTags;
        StringBuilder sb = new StringBuilder("mContext: ");
        sb.append(context);
        sb.append(", newLanguageTags: ");
        sb.append(languageTags);
        sb.append(", mLanguageTags: ");
        ExifInterface$$ExternalSyntheticOutline1.m(sb, str, TAG);
        if (!Intrinsics.areEqual(languageTags, this.mLanguageTags)) {
            this.mLanguageTags = languageTags;
            TextView textView = this.mTitle;
            textView.getClass();
            textView.setText(this.mContext.getResources().getString(R.string.keyguard_fill_light_title));
            TextView textView2 = this.mContent;
            textView2.getClass();
            textView2.setText(this.mContext.getResources().getString(R.string.keyguard_fill_light_content));
            TextView textView3 = this.mDismiss;
            textView3.getClass();
            textView3.setText(this.mContext.getResources().getString(R.string.keyguard_fill_light_button));
        }
        int flipFont = OplusBaseConfigurationAddon.getFlipFont(getContext().getResources().getConfiguration());
        if (flipFont != this.lastFont) {
            this.lastFont = flipFont;
            TextView textView4 = this.mTitle;
            if (textView4 != null) {
                textView4.setTypeface(Typeface.DEFAULT);
            }
            TextView textView5 = this.mContent;
            if (textView5 != null) {
                textView5.setTypeface(Typeface.DEFAULT);
            }
            TextView textView6 = this.mDismiss;
            if (textView6 != null) {
                textView6.setTypeface(Typeface.DEFAULT);
            }
        }
        String fontVariationSettings = new Paint().getFontVariationSettings();
        if (!Intrinsics.areEqual(fontVariationSettings, this.lastFontVariation)) {
            this.lastFontVariation = fontVariationSettings;
            TextView textView7 = this.mTitle;
            if (textView7 != null) {
                textView7.setFontVariationSettings(fontVariationSettings == null ? "'wght' 550" : fontVariationSettings);
            }
            TextView textView8 = this.mContent;
            if (textView8 != null) {
                textView8.setFontVariationSettings(fontVariationSettings == null ? "'wght' 550" : fontVariationSettings);
            }
            TextView textView9 = this.mDismiss;
            if (textView9 != null) {
                if (fontVariationSettings == null) {
                    fontVariationSettings = "'wght' 550";
                }
                textView9.setFontVariationSettings(fontVariationSettings);
            }
        }
        Trace.traceBegin(8L, "KeyguardFaceFillLightView#updateDisplaySize");
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, this.mContext, false, 6);
        if (contextUpdateDisplayConfiguration$default != null) {
            int dimensionPixelSize = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_fill_light_title_font_size);
            TextView textView10 = this.mTitle;
            textView10.getClass();
            textView10.setTextSize(0, dimensionPixelSize);
            TextView textView11 = this.mTitle;
            textView11.getClass();
            ScreenResolutionHelper.Companion companion = ScreenResolutionHelper.Companion;
            textView11.setMaxWidth((int) (companion.getInstance(this.mContext).getBaseDisplayWidth() * 0.8888889f));
            TextView textView12 = this.mTitle;
            textView12.getClass();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView12.getLayoutParams();
            layoutParams.topMargin = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_fill_light_title_margintop);
            TextView textView13 = this.mTitle;
            textView13.getClass();
            textView13.setLayoutParams(layoutParams);
            int dimensionPixelSize2 = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_fill_light_content_font_size);
            TextView textView14 = this.mContent;
            textView14.getClass();
            textView14.setTextSize(0, dimensionPixelSize2);
            TextView textView15 = this.mContent;
            textView15.getClass();
            textView15.setMaxWidth((int) (companion.getInstance(this.mContext).getBaseDisplayWidth() * 0.8888889f));
            TextView textView16 = this.mContent;
            textView16.getClass();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView16.getLayoutParams();
            layoutParams2.topMargin = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_fill_light_content_margintop);
            TextView textView17 = this.mContent;
            textView17.getClass();
            textView17.setLayoutParams(layoutParams2);
            ImageView imageView = this.mFaceView;
            imageView.getClass();
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams3.width = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_fill_light_view_width);
            layoutParams3.height = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_fill_light_view_height);
            layoutParams3.topMargin = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_fill_light_view_margintop);
            ImageView imageView2 = this.mFaceView;
            imageView2.getClass();
            imageView2.setLayoutParams(layoutParams3);
            int dimensionPixelSize3 = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_fill_light_button_font_size);
            TextView textView18 = this.mDismiss;
            textView18.getClass();
            textView18.setTextSize(0, dimensionPixelSize3);
            TextView textView19 = this.mDismiss;
            KeyguardFeatureOption.INSTANCE.getClass();
            int iconLocationProp = KeyguardFeatureOption.isSupportUdfps() ? KeyguardFingerprintUtils.getIconLocationProp() : -1;
            textView19.getClass();
            ViewGroup.LayoutParams layoutParams4 = textView19.getLayoutParams();
            if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                Resources resources = contextUpdateDisplayConfiguration$default.getResources();
                if (iconLocationProp >= 375) {
                    ((FrameLayout.LayoutParams) layoutParams4).topMargin = resources.getDimensionPixelSize(R.dimen.keyguard_fill_light_button_marginbottom_offset) + resources.getDimensionPixelSize(R.dimen.keyguard_fill_light_button_margintop);
                } else {
                    ((FrameLayout.LayoutParams) layoutParams4).topMargin = resources.getDimensionPixelSize(R.dimen.keyguard_fill_light_button_margintop);
                }
                textView19.setLayoutParams(layoutParams4);
            }
        }
        Trace.traceEnd(8L);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mTitle = (TextView) findViewById(R.id.keyguard_fill_light_title);
        this.mContent = (TextView) findViewById(R.id.keyguard_fill_light_content);
        this.mFaceView = (ImageView) findViewById(R.id.keyguard_fill_light_face);
        this.mDismiss = (TextView) findViewById(R.id.keyguard_fill_light_dismiss);
    }

    public KeyguardFaceFillLightView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public KeyguardFaceFillLightView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public KeyguardFaceFillLightView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public KeyguardFaceFillLightView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.lastFontVariation = "";
        this.mContext = context;
        this.mLanguageTags = "";
    }
}
