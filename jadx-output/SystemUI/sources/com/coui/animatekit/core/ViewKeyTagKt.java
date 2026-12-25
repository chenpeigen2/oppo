package com.coui.animatekit.core;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ViewKeyTagKt {
    public static final int COUI_ANIMATION_KEY_TAG = "coui_animation_key_tag".hashCode();

    public static final String getAnimationKeyTag(View view) {
        Object tag = view.getTag(COUI_ANIMATION_KEY_TAG);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public static final int getCOUI_ANIMATION_KEY_TAG() {
        return COUI_ANIMATION_KEY_TAG;
    }

    public static final void setAnimationKeyTag(View view, String str) {
        view.setTag(COUI_ANIMATION_KEY_TAG, str);
    }
}
