package com.oplus.systemui.qs.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.R;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BrightnessHighPowerConsumptionTextView extends TextView {
    public static final Companion Companion = new Companion();
    private static final String DRAINING_TEXT_CONTENT = "draining";
    private static final String ENGLISH_TEXT_CONTENT = "Battery\ndraining";
    private static final String TAG = "BrightnessHighPowerConsumptionTextView";
    private String lastLocale;
    public int orientation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BrightnessHighPowerConsumptionTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Configuration configuration = ((TextView) this).mContext.getApplicationContext().getResources().getConfiguration();
        configuration.fontScale = 1.0f;
        Context contextCreateConfigurationContext = ((TextView) this).mContext.createConfigurationContext(configuration);
        ((TextView) this).mContext = contextCreateConfigurationContext;
        this.lastLocale = contextCreateConfigurationContext.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags();
    }

    public static boolean isEnglish() {
        return Intrinsics.areEqual(Locale.getDefault().getLanguage(), Locale.ENGLISH.getLanguage());
    }

    public final String getLastLocale() {
        return this.lastLocale;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final boolean getShouldShow() {
        return isEnglish() || Intrinsics.areEqual(Locale.getDefault().getLanguage(), Locale.CHINESE.getLanguage());
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        boolean z;
        super.onConfigurationChanged(configuration);
        String languageTags = configuration.getLocales().toLanguageTags();
        int i = configuration.orientation;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", NotificationPanelViewController$$ExternalSyntheticOutline0.m(this.orientation, i, ",newOrientation=", "BrightnessHighPowerConsumptionTextView-->", ExifInterface$$ExternalSyntheticOutline1.m("onConfigurationChanged: newLocale=", languageTags, ",lastLocale=", this.lastLocale, ",orientation=")));
        }
        boolean z2 = true;
        if (Intrinsics.areEqual(languageTags, this.lastLocale)) {
            z = false;
        } else {
            this.lastLocale = languageTags;
            configuration.fontScale = 1.0f;
            z = true;
        }
        if (this.orientation != i) {
            this.orientation = i;
            configuration.fontScale = 1.0f;
        } else {
            z2 = z;
        }
        if (z2) {
            ((TextView) this).mContext = ((TextView) this).mContext.createConfigurationContext(configuration);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (isEnglish()) {
            i = View.MeasureSpec.makeMeasureSpec(((int) getPaint().measureText(DRAINING_TEXT_CONTENT)) + 1, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public final void setLastLocale(String str) {
        this.lastLocale = str;
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void updateText(boolean z) {
        float f;
        if (!getShouldShow()) {
            setVisibility(8);
            return;
        }
        if (!z) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        getPaint().setFakeBoldText(true);
        if (Intrinsics.areEqual(Locale.getDefault().getLanguage(), Locale.CHINESE.getLanguage())) {
            if (getMaxEms() != 1) {
                setMaxEms(1);
            }
            if (!TextUtils.equals(getText(), ((TextView) this).mContext.getResources().getString(R.string.brightness_high_power_consumption))) {
                setText(R.string.brightness_high_power_consumption);
            }
        } else if (isEnglish()) {
            if (getMaxEms() != Integer.MAX_VALUE) {
                setMaxEms(Integer.MAX_VALUE);
            }
            if (!TextUtils.equals(ENGLISH_TEXT_CONTENT, getText())) {
                setText(ENGLISH_TEXT_CONTENT);
            }
        }
        if (StringsKt__StringsJVMKt.startsWith(((TextView) this).mContext.getResources().getConfiguration().locale.toString(), "zh_CN", false)) {
            f = 14.0f;
        } else {
            String string = ((TextView) this).mContext.getResources().getConfiguration().locale.toString();
            f = (StringsKt__StringsJVMKt.startsWith(string, "zh_TW", false) || StringsKt__StringsJVMKt.startsWith(string, "zh_HK", false)) ? 12.0f : 11.0f;
        }
        setTextSize(f);
        setMaxLines(isEnglish() ? 2 : 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateTextViewMargin(boolean r6) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            boolean r0 = r5.getShouldShow()
            if (r0 != 0) goto L7
            goto L5d
        L7:
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            boolean r1 = r0 instanceof android.widget.FrameLayout.LayoutParams
            if (r1 == 0) goto L12
            android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
            goto L13
        L12:
            r0 = 0
        L13:
            if (r0 != 0) goto L16
            goto L5d
        L16:
            int r1 = r0.topMargin
            android.content.Context r2 = r5.mContext
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131172260(0x7f071ba4, float:1.795893E38)
            int r2 = r2.getDimensionPixelSize(r3)
            android.content.Context r3 = r5.mContext
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131172259(0x7f071ba3, float:1.7958928E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r4 = 1
            if (r6 == 0) goto L3a
            if (r1 == r3) goto L3f
            r0.topMargin = r3
            goto L40
        L3a:
            if (r1 == r2) goto L3f
            r0.topMargin = r2
            goto L40
        L3f:
            r4 = 0
        L40:
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r6 == 0) goto L58
            java.lang.String r6 = "QuickSettings"
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)
            if (r6 == 0) goto L58
            java.lang.String r6 = "updateTextViewMargin: changed="
            java.lang.String r1 = "BrightnessHighPowerConsumptionTextView-->"
            java.lang.String r2 = "SystemUi--QuickSettings"
            com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r6, r1, r2, r4)
        L58:
            if (r4 == 0) goto L5d
            r5.setLayoutParams(r0)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.widget.BrightnessHighPowerConsumptionTextView.updateTextViewMargin(boolean):void");
    }

    public BrightnessHighPowerConsumptionTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ BrightnessHighPowerConsumptionTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public BrightnessHighPowerConsumptionTextView(Context context) {
        this(context, null, 0, 6, null);
    }
}
