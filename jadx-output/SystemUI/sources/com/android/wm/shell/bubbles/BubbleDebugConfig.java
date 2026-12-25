package com.android.wm.shell.bubbles;

import android.content.Context;
import android.provider.Settings;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleDebugConfig {
    public static final boolean DEBUG_USER_EDUCATION = false;
    private static final String FORCE_HIDE_USER_EDUCATION_SETTING = "force_hide_bubbles_user_education";
    private static final boolean FORCE_SHOW_USER_EDUCATION = false;
    private static final String FORCE_SHOW_USER_EDUCATION_SETTING = "force_show_bubbles_user_education";
    public static final String TAG_BUBBLES = "Bubbles";
    public static final boolean TAG_WITH_CLASS_NAME = false;

    public static boolean forceShowUserEducation(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), FORCE_SHOW_USER_EDUCATION_SETTING, 0) != 0;
    }

    public static String formatBubblesString(List<Bubble> list, BubbleViewProvider bubbleViewProvider) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            Bubble bubble = list.get(i);
            if (bubble == null) {
                sb.append("   <null> !!!!!");
            } else {
                String str = (bubbleViewProvider == null || BubbleOverflow.KEY.equals(bubbleViewProvider.getKey()) || bubble != bubbleViewProvider) ? "  " : "=>";
                BadgedImageView iconView = bubble.getIconView();
                if (iconView != null) {
                    sb.append(String.format("%s Bubble{act=%12d, showInShade=%d, key=%s, vis=%d, alpha=%f}", str, Long.valueOf(bubble.getLastActivity()), Integer.valueOf(bubble.showInShade() ? 1 : 0), bubble.getKey(), Integer.valueOf(iconView.getVisibility()), Float.valueOf(iconView.getAlpha())));
                } else {
                    sb.append(String.format("%s Bubble{act=%12d, showInShade=%d, key=%s, icon=null}", str, Long.valueOf(bubble.getLastActivity()), Integer.valueOf(bubble.showInShade() ? 1 : 0), bubble.getKey()));
                }
            }
            if (i != list.size() - 1) {
                sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            }
        }
        return sb.toString();
    }

    public static boolean neverShowUserEducation(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), FORCE_HIDE_USER_EDUCATION_SETTING, 0) != 0;
    }
}
