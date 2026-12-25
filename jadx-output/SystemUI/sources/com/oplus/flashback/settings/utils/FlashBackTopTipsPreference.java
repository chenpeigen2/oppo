package com.oplus.flashback.settings.utils;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.preference.COUIPreference;
import com.oplus.compatui.FantasyWindowDBConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashBackTopTipsPreference extends COUIPreference {
    public boolean firstLaunch;
    public Context mContext;
    public String mCosaTipsLink;
    public String mFinalString;
    public TextView mTextView;

    public FlashBackTopTipsPreference(Context context) {
        super(context);
        this.firstLaunch = true;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        setLayoutResource(R.layout.flashback_setting_top_tips);
        if (this.firstLaunch) {
            this.mContext = preferenceViewHolder.itemView.getContext();
            TextView textView = (TextView) preferenceViewHolder.itemView.findViewById(R.id.top_tips_textview);
            this.mTextView = textView;
            textView.setHighlightColor(0);
            String string = this.mContext.getString(R.string.flashback_cosa_tips_link);
            this.mCosaTipsLink = string;
            this.mFinalString = this.mContext.getString(R.string.flashback_cosa_tips, string);
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.oplus.flashback.settings.utils.FlashBackTopTipsPreference.1
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    FlashBackTopTipsPreference flashBackTopTipsPreference = FlashBackTopTipsPreference.this;
                    try {
                        Intent intent = new Intent();
                        intent.setAction("oplus.intent.action.settings.STRENGTHEN_SERVICE");
                        intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
                        intent.putExtra(":settings:fragment_args_key", "key_com_oplus_cosa");
                        flashBackTopTipsPreference.mContext.startActivity(intent);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    textPaint.setColor(FlashBackTopTipsPreference.this.mContext.getColor(R.color.flash_top_tips_high_link));
                    textPaint.setUnderlineText(false);
                }
            };
            SpannableString spannableString = new SpannableString(this.mFinalString);
            int iIndexOf = this.mFinalString.indexOf(this.mCosaTipsLink);
            spannableString.setSpan(clickableSpan, iIndexOf, this.mCosaTipsLink.length() + iIndexOf, 33);
            this.mTextView.setText(spannableString);
            this.mTextView.setMovementMethod(LinkMovementMethod.getInstance());
            this.firstLaunch = false;
        }
    }

    public FlashBackTopTipsPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.firstLaunch = true;
    }

    public FlashBackTopTipsPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.firstLaunch = true;
    }

    public FlashBackTopTipsPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.firstLaunch = true;
    }
}
