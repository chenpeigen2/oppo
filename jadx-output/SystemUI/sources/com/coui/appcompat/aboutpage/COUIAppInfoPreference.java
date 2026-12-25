package com.coui.appcompat.aboutpage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.res.ResourcesCompat;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.coui.appcompat.preference.COUIPreference;
import com.support.component.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIAppInfoPreference extends COUIPreference {
    private Drawable appIcon;
    private String appName;
    private String appVersion;
    private String copyFinishText;
    private String copyText;
    private COUIPopupWindow popupWindow;
    private Toast toast;

    public static void $r8$lambda$5ORbYmcJWYgLUZFJ29RfEwdcIcs(TextView textView, COUIAppInfoPreference cOUIAppInfoPreference, COUIPopupWindow cOUIPopupWindow) {
        ((ClipboardManager) textView.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, cOUIAppInfoPreference.appVersion));
        Toast toast = cOUIAppInfoPreference.toast;
        if (toast != null) {
            toast.cancel();
        }
        String str = cOUIAppInfoPreference.copyFinishText;
        if (str != null) {
            Toast toastMakeText = Toast.makeText(textView.getContext().getApplicationContext(), str, 0);
            toastMakeText.show();
            cOUIAppInfoPreference.toast = toastMakeText;
        }
        cOUIPopupWindow.dismiss();
    }

    /* renamed from: $r8$lambda$ECHr5IV-C7lGvrlIzpFa4C6-lrc, reason: not valid java name */
    public static void m8890$r8$lambda$ECHr5IVC7lGvrlIzpFa4C6lrc(COUIAppInfoPreference cOUIAppInfoPreference, Rect rect, TextView textView) throws Resources.NotFoundException {
        TextPaint paint;
        View contentView;
        if (cOUIAppInfoPreference.copyText == null) {
            return;
        }
        if (cOUIAppInfoPreference.popupWindow == null) {
            COUIPopupWindow cOUIPopupWindow = new COUIPopupWindow(cOUIAppInfoPreference.getContext());
            cOUIPopupWindow.setContentView(LayoutInflater.from(cOUIAppInfoPreference.getContext()).inflate(R.layout.coui_component_popup_window_layout, (ViewGroup) null, false));
            Resources resources = cOUIAppInfoPreference.getContext().getResources();
            ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
            Drawable drawable = resources.getDrawable(R.drawable.coui_popup_window_bg, null);
            if (drawable != null) {
                drawable.getPadding(rect);
                cOUIPopupWindow.setBackgroundDrawable(drawable);
            }
            TextView textView2 = (TextView) cOUIPopupWindow.getContentView().findViewById(R.id.popup_window_copy_body);
            textView2.setText(cOUIAppInfoPreference.copyText);
            COUIAppInfoPreference$$ExternalSyntheticLambda1 cOUIAppInfoPreference$$ExternalSyntheticLambda1 = new COUIAppInfoPreference$$ExternalSyntheticLambda1();
            cOUIAppInfoPreference$$ExternalSyntheticLambda1.f$0 = textView2;
            cOUIAppInfoPreference$$ExternalSyntheticLambda1.f$1 = cOUIAppInfoPreference;
            cOUIAppInfoPreference$$ExternalSyntheticLambda1.f$2 = cOUIPopupWindow;
            VarHandle.storeStoreFence();
            textView2.setOnClickListener(cOUIAppInfoPreference$$ExternalSyntheticLambda1);
            cOUIPopupWindow.setDismissTouchOutside(true);
            cOUIAppInfoPreference.popupWindow = cOUIPopupWindow;
        }
        COUIPopupWindow cOUIPopupWindow2 = cOUIAppInfoPreference.popupWindow;
        TextView textView3 = (cOUIPopupWindow2 == null || (contentView = cOUIPopupWindow2.getContentView()) == null) ? null : (TextView) contentView.findViewById(R.id.popup_window_copy_body);
        Integer numValueOf = textView3 != null ? Integer.valueOf(textView3.getPaddingStart()) : null;
        Integer numValueOf2 = textView3 != null ? Integer.valueOf(textView3.getPaddingEnd()) : null;
        int iIntValue = (((((rect.left + rect.right) + (numValueOf != null ? numValueOf.intValue() : 0)) + (numValueOf2 != null ? numValueOf2.intValue() : 0)) + ((int) ((textView3 == null || (paint = textView3.getPaint()) == null) ? 0.0f : paint.measureText(cOUIAppInfoPreference.copyText)))) - textView.getMeasuredWidth()) / 2;
        int dimensionPixelOffset = cOUIAppInfoPreference.getContext().getResources().getDimensionPixelOffset(R.dimen.coui_component_copy_window_margin_bottom) + cOUIAppInfoPreference.getContext().getResources().getDimensionPixelOffset(R.dimen.coui_component_copy_window_height) + textView.getMeasuredHeight() + rect.top;
        int i = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? (-textView.getMeasuredWidth()) - iIntValue : -iIntValue;
        COUIPopupWindow cOUIPopupWindow3 = cOUIAppInfoPreference.popupWindow;
        if (cOUIPopupWindow3 != null) {
            cOUIPopupWindow3.showAsDropDown(textView, i, -dimensionPixelOffset);
        }
    }

    public COUIAppInfoPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setLayoutResource(R.layout.coui_component_preference_application_info);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAppInfoPreference, 0, 0);
        this.appName = typedArrayObtainStyledAttributes.getString(1);
        this.appIcon = typedArrayObtainStyledAttributes.getDrawable(0);
        this.appVersion = typedArrayObtainStyledAttributes.getString(2);
        this.copyText = typedArrayObtainStyledAttributes.getString(4);
        this.copyFinishText = typedArrayObtainStyledAttributes.getString(3);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final Drawable getAppIcon() {
        return this.appIcon;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getCopyFinishText() {
        return this.copyFinishText;
    }

    public final String getCopyText() {
        return this.copyText;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        ImageView imageView = (ImageView) preferenceViewHolder.findViewById(R.id.about_app_icon);
        if (imageView != null) {
            if (imageView.getParent() != null) {
                imageView.setOnClickListener(null);
                imageView.setBackground(null);
            }
            imageView.setImageDrawable(this.appIcon);
            imageView.setContentDescription(this.appName);
        }
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.about_app_name);
        if (textView != null) {
            textView.setText(this.appName);
        }
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(R.id.about_app_version);
        if (textView2 != null) {
            textView2.setText(this.appVersion);
            Rect rect = new Rect();
            COUIAppInfoPreference$$ExternalSyntheticLambda0 cOUIAppInfoPreference$$ExternalSyntheticLambda0 = new COUIAppInfoPreference$$ExternalSyntheticLambda0();
            cOUIAppInfoPreference$$ExternalSyntheticLambda0.f$0 = this;
            cOUIAppInfoPreference$$ExternalSyntheticLambda0.f$1 = rect;
            cOUIAppInfoPreference$$ExternalSyntheticLambda0.f$2 = textView2;
            VarHandle.storeStoreFence();
            textView2.setOnLongClickListener(cOUIAppInfoPreference$$ExternalSyntheticLambda0);
        }
    }

    public final void setAppIcon(Drawable drawable) {
        this.appIcon = drawable;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final void setCopyFinishText(String str) {
        this.copyFinishText = str;
    }

    public final void setCopyText(String str) {
        this.copyText = str;
    }

    public COUIAppInfoPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.preferenceStyle);
    }

    public COUIAppInfoPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIAppInfoPreference(Context context) {
        this(context, null);
    }
}
