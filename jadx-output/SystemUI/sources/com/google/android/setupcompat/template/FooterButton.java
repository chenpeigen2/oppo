package com.google.android.setupcompat.template;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.google.android.setupcompat.R$styleable;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.LoggingObserver;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.template.FooterBarMixin;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Locale;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FooterButton implements View.OnClickListener {
    static final String KEY_BUTTON_ON_CLICK_COUNT = "_onClickCount";
    static final String KEY_BUTTON_TEXT = "_text";
    static final String KEY_BUTTON_TEXT_RESOURCE_NAME = "_textResName";
    static final String KEY_BUTTON_TYPE = "_type";
    public OnButtonEventListener buttonListener;
    public int buttonType;
    public int direction;
    public Locale locale;
    public View.OnClickListener onClickListener;
    public View.OnClickListener onClickListenerWhenDisabled;
    public CharSequence text;
    public String textResourceName;
    public int theme;
    public boolean enabled = true;
    public int visibility = 0;
    public int clickCount = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnButtonEventListener {
    }

    public FooterButton(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SucFooterButton);
        this.text = typedArrayObtainStyledAttributes.getString(1);
        this.onClickListener = null;
        int i = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (i < 0 || i > 8) {
            Path$$ExternalSyntheticBUOutline0.m("Not a ButtonType");
            throw null;
        }
        this.buttonType = i;
        this.theme = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private String getButtonTypeName() {
        switch (this.buttonType) {
            case 1:
                return "ADD_ANOTHER";
            case 2:
                return "CANCEL";
            case 3:
                return "CLEAR";
            case 4:
                return "DONE";
            case 5:
                return "NEXT";
            case 6:
                return "OPT_IN";
            case 7:
                return "SKIP";
            case 8:
                return "STOP";
            default:
                return "OTHER";
        }
    }

    public static String getTextResourceName(Context context, int i) {
        return (context == null || context.getResources() == null || i == 0) ? "" : context.getResources().getResourceEntryName(i);
    }

    public int getButtonType() {
        return this.buttonType;
    }

    public int getLayoutDirection() {
        return this.direction;
    }

    public final PersistableBundle getMetrics(String str) {
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(str.concat(KEY_BUTTON_TEXT), CustomEvent.trimsStringOverMaxLength(getText().toString()));
        persistableBundle.putString(str.concat(KEY_BUTTON_TYPE), getButtonTypeName());
        persistableBundle.putInt(str.concat(KEY_BUTTON_ON_CLICK_COUNT), this.clickCount);
        String str2 = this.textResourceName;
        if (str2 != null && !str2.equals("")) {
            persistableBundle.putString(str.concat(KEY_BUTTON_TEXT_RESOURCE_NAME), CustomEvent.trimsStringOverMaxLength(this.textResourceName));
        }
        return persistableBundle;
    }

    public View.OnClickListener getOnClickListenerWhenDisabled() {
        return this.onClickListenerWhenDisabled;
    }

    public CharSequence getText() {
        return this.text;
    }

    public Locale getTextLocale() {
        return this.locale;
    }

    public int getTheme() {
        return this.theme;
    }

    public int getVisibility() {
        return this.visibility;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            this.clickCount++;
            onClickListener.onClick(view);
        }
    }

    public void setEnabled(boolean z) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        Button button;
        this.enabled = z;
        OnButtonEventListener onButtonEventListener = this.buttonListener;
        if (onButtonEventListener != null) {
            FooterBarMixin.AnonymousClass1 anonymousClass1 = (FooterBarMixin.AnonymousClass1) onButtonEventListener;
            int i = anonymousClass1.val$id;
            FooterBarMixin footerBarMixin = anonymousClass1.this$0;
            LinearLayout linearLayout = footerBarMixin.buttonContainer;
            if (linearLayout == null || (button = (Button) linearLayout.findViewById(i)) == null) {
                return;
            }
            button.setEnabled(z);
            if (PartnerConfigHelper.isGlifExpressiveEnabled(footerBarMixin.context)) {
                if (i == footerBarMixin.primaryButtonId) {
                    FooterBarMixin.updateTextColorForButton(button, z, z ? footerBarMixin.footerBarPrimaryButtonEnabledTextColor : footerBarMixin.footerBarPrimaryButtonDisabledTextColor);
                } else if (i == footerBarMixin.secondaryButtonId) {
                    FooterBarMixin.updateTextColorForButton(button, z, z ? footerBarMixin.footerBarSecondaryButtonEnabledTextColor : footerBarMixin.footerBarSecondaryButtonDisabledTextColor);
                }
            }
            if (!footerBarMixin.applyPartnerResources || footerBarMixin.applyDynamicColor) {
                return;
            }
            int i2 = footerBarMixin.primaryButtonId;
            PartnerConfig partnerConfig = i != i2 ? PartnerConfig.CONFIG_FOOTER_SECONDARY_BUTTON_TEXT_COLOR : PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_TEXT_COLOR;
            PartnerConfig partnerConfig2 = i != i2 ? PartnerConfig.CONFIG_FOOTER_SECONDARY_BUTTON_DISABLED_TEXT_COLOR : PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_DISABLED_TEXT_COLOR;
            boolean zIsEnabled = button.isEnabled();
            Context context = footerBarMixin.context;
            if (!zIsEnabled) {
                FooterButtonStyleUtils.updateButtonTextDisabledColorWithPartnerConfig(context, button, partnerConfig2);
                return;
            }
            HashMap map = FooterButtonStyleUtils.defaultTextColor;
            int color = PartnerConfigHelper.get(context).getColor(context, partnerConfig);
            if (color != 0) {
                button.setTextColor(ColorStateList.valueOf(color));
            }
        }
    }

    public void setLayoutDirection(int i) {
        LinearLayout linearLayout;
        this.direction = i;
        OnButtonEventListener onButtonEventListener = this.buttonListener;
        if (onButtonEventListener == null || (linearLayout = ((FooterBarMixin.AnonymousClass1) onButtonEventListener).this$0.buttonContainer) == null || i == -1) {
            return;
        }
        linearLayout.setLayoutDirection(i);
    }

    public void setLoggingObserver(LoggingObserver loggingObserver) {
    }

    public void setOnButtonEventListener(OnButtonEventListener onButtonEventListener) {
        if (onButtonEventListener != null) {
            this.buttonListener = onButtonEventListener;
        } else {
            ViewKt$$ExternalSyntheticBUOutline0.m("Event listener of footer button may not be null.");
        }
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setOnClickListenerWhenDisabled(View.OnClickListener onClickListener) {
        this.onClickListenerWhenDisabled = onClickListener;
    }

    public void setText(CharSequence charSequence) {
        FooterBarMixin.AnonymousClass1 anonymousClass1;
        FooterBarMixin footerBarMixin;
        LinearLayout linearLayout;
        Button button;
        this.text = charSequence;
        OnButtonEventListener onButtonEventListener = this.buttonListener;
        if (onButtonEventListener == null || (linearLayout = (footerBarMixin = (anonymousClass1 = (FooterBarMixin.AnonymousClass1) onButtonEventListener).this$0).buttonContainer) == null || (button = (Button) linearLayout.findViewById(anonymousClass1.val$id)) == null) {
            return;
        }
        button.setText(charSequence);
        if (PartnerConfigHelper.isGlifExpressiveEnabled(footerBarMixin.context)) {
            LinearLayout linearLayout2 = footerBarMixin.buttonContainer;
            FooterBarMixin$$ExternalSyntheticLambda7 footerBarMixin$$ExternalSyntheticLambda7 = new FooterBarMixin$$ExternalSyntheticLambda7();
            footerBarMixin$$ExternalSyntheticLambda7.f$0 = footerBarMixin;
            VarHandle.storeStoreFence();
            linearLayout2.post(footerBarMixin$$ExternalSyntheticLambda7);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
            button.setLayoutParams(layoutParams);
        }
    }

    public void setTextLocale(Locale locale) {
        Button button;
        this.locale = locale;
        OnButtonEventListener onButtonEventListener = this.buttonListener;
        if (onButtonEventListener != null) {
            FooterBarMixin.AnonymousClass1 anonymousClass1 = (FooterBarMixin.AnonymousClass1) onButtonEventListener;
            LinearLayout linearLayout = anonymousClass1.this$0.buttonContainer;
            if (linearLayout == null || (button = (Button) linearLayout.findViewById(anonymousClass1.val$id)) == null || locale == null) {
                return;
            }
            button.setTextLocale(locale);
        }
    }

    public void setVisibility(int i) {
        FooterBarMixin.AnonymousClass1 anonymousClass1;
        FooterBarMixin footerBarMixin;
        LinearLayout linearLayout;
        this.visibility = i;
        OnButtonEventListener onButtonEventListener = this.buttonListener;
        if (onButtonEventListener == null || (linearLayout = (footerBarMixin = (anonymousClass1 = (FooterBarMixin.AnonymousClass1) onButtonEventListener).this$0).buttonContainer) == null) {
            return;
        }
        Button button = (Button) linearLayout.findViewById(anonymousClass1.val$id);
        if (button == null) {
            FooterBarMixin.LOG.atDebug("onVisibilityChanged: button is null, skiped.");
            return;
        }
        if (button.getVisibility() == i) {
            FooterBarMixin.LOG.atDebug("onVisibilityChanged: button visibility is not changed, skiped.");
            return;
        }
        button.setVisibility(i);
        footerBarMixin.autoSetButtonBarVisibility();
        if (PartnerConfigHelper.isGlifExpressiveEnabled(footerBarMixin.context)) {
            footerBarMixin.repopulateButtons();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        public final Context context;
        public String text = "";
        public Locale locale = null;
        public int direction = -1;
        public View.OnClickListener onClickListener = null;
        public int buttonType = 0;
        public int theme = 0;
        public int visibility = 0;
        public String textResourceName = "";

        public Builder(Context context) {
            this.context = context;
        }

        public final FooterButton build() {
            String str = this.text;
            View.OnClickListener onClickListener = this.onClickListener;
            int i = this.buttonType;
            int i2 = this.theme;
            Locale locale = this.locale;
            int i3 = this.direction;
            int i4 = this.visibility;
            String str2 = this.textResourceName;
            FooterButton footerButton = new FooterButton();
            footerButton.enabled = true;
            footerButton.clickCount = 0;
            footerButton.text = str;
            footerButton.onClickListener = onClickListener;
            footerButton.buttonType = i;
            footerButton.theme = i2;
            footerButton.locale = locale;
            footerButton.direction = i3;
            footerButton.visibility = i4;
            footerButton.textResourceName = str2;
            VarHandle.storeStoreFence();
            return footerButton;
        }

        public Builder setButtonType(int i) {
            this.buttonType = i;
            return this;
        }

        public Builder setLayoutDirection(int i) {
            this.direction = i;
            return this;
        }

        public Builder setListener(View.OnClickListener onClickListener) {
            this.onClickListener = onClickListener;
            return this;
        }

        public Builder setText(int i) {
            this.textResourceName = FooterButton.getTextResourceName(this.context, i);
            this.text = this.context.getString(i);
            return this;
        }

        public Builder setTextLocale(Locale locale) {
            this.locale = locale;
            return this;
        }

        public Builder setTheme(int i) {
            this.theme = i;
            return this;
        }

        public Builder setVisibility(int i) {
            this.visibility = i;
            return this;
        }

        public Builder setText(String str) {
            this.text = str;
            return this;
        }
    }
}
