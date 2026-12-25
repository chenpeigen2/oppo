package com.oplus.systemui.keyguard.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.LocaleList;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import oplus.content.res.OplusFontUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NumberFontVariationTextView extends AppCompatTextView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NumberFontVariationTextView";
    private SystemTypefaceHelper mSystemTypefaceHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ NumberFontVariationTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? -1 : i);
    }

    public final SystemTypefaceHelper getMSystemTypefaceHelper() {
        return this.mSystemTypefaceHelper;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        LocaleList locales;
        Locale locale;
        super.onAttachedToWindow();
        Configuration configuration = getContext().getResources().getConfiguration();
        updateConfigurationChanged((configuration == null || (locales = configuration.getLocales()) == null || (locale = locales.get(0)) == null) ? null : locale.getLanguage());
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        Locale locale;
        super.onConfigurationChanged(configuration);
        LocaleList locales = configuration.getLocales();
        updateConfigurationChanged((locales == null || (locale = locales.get(0)) == null) ? null : locale.getLanguage());
    }

    public final void setMSystemTypefaceHelper(SystemTypefaceHelper systemTypefaceHelper) {
        this.mSystemTypefaceHelper = systemTypefaceHelper;
    }

    public void updateConfigurationChanged(String str) {
        this.mSystemTypefaceHelper.getClass();
        if (OplusFontUtils.isFlipFontUsed) {
            setTypeface(Typeface.DEFAULT);
        } else {
            KgdLogUtil.i(TAG, "updateConfigurationChanged default type face");
            setTypeface(this.mSystemTypefaceHelper.getSansTypeface(str));
        }
        KgdLogUtil.i(TAG, "updateConfigurationChanged typeface: " + getTypeface() + ", fontVariationSettings: " + getFontVariationSettings());
    }

    public NumberFontVariationTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public NumberFontVariationTextView(Context context) {
        this(context, null, 0, 6, null);
    }

    public NumberFontVariationTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSystemTypefaceHelper = SystemTypefaceHelper.Companion.getInstance(context);
    }
}
