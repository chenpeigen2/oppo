package com.oplus.systemui.subdisplay.security;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConfigChangeHelper {
    public final Context context;
    public int lastFlipFont;
    public int lastLayoutDirection;
    private final TextView textView;

    public ConfigChangeHelper(TextView textView) {
        this.textView = textView;
        Context context = textView.getContext();
        this.context = context;
        this.lastFlipFont = OplusBaseConfigurationAddon.getFlipFont(context.getResources().getConfiguration());
        this.lastLayoutDirection = ListPopupWindow$$ExternalSyntheticOutline0.m(context);
    }

    public final void onAttachedToWindow() {
        int iM = ListPopupWindow$$ExternalSyntheticOutline0.m(this.context);
        this.lastLayoutDirection = iM;
        this.textView.setTextDirection(iM == 0 ? 3 : 4);
        TextView textView = this.textView;
        textView.setTypeface(textView.getTypeface());
    }

    public final void onConfigurationChanged(Configuration configuration) {
        if (configuration != null) {
            if (this.lastFlipFont != OplusBaseConfigurationAddon.getFlipFont(configuration)) {
                this.lastFlipFont = OplusBaseConfigurationAddon.getFlipFont(configuration);
                TextView textView = this.textView;
                textView.setTypeface(textView.getTypeface());
            }
            if (this.lastLayoutDirection != configuration.getLayoutDirection()) {
                this.lastLayoutDirection = configuration.getLayoutDirection();
                this.textView.setTextDirection(configuration.getLayoutDirection() == 0 ? 3 : 4);
            }
        }
    }
}
