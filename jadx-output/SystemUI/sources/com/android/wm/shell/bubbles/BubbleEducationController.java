package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.SharedPreferences;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleEducationController {
    public static final String PREF_MANAGED_EDUCATION = "HasSeenBubblesManageOnboarding";
    public static final String PREF_STACK_EDUCATION = "HasSeenBubblesOnboarding";
    private final Context context;
    private final SharedPreferences prefs;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "Bubbles";

    public BubbleEducationController(Context context) {
        this.context = context;
        this.prefs = context.getSharedPreferences(context.getPackageName(), 0);
    }

    private final void logDebug(String str) {
    }

    public final boolean hasSeenManageEducation() {
        return this.prefs.getBoolean("HasSeenBubblesManageOnboarding", false);
    }

    public final boolean hasSeenStackEducation() {
        return this.prefs.getBoolean("HasSeenBubblesOnboarding", false);
    }

    public final void setHasSeenManageEducation(boolean z) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean("HasSeenBubblesManageOnboarding", z);
        editorEdit.apply();
    }

    public final void setHasSeenStackEducation(boolean z) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean("HasSeenBubblesOnboarding", z);
        editorEdit.apply();
    }

    public final boolean shouldShowManageEducation(BubbleViewProvider bubbleViewProvider) {
        boolean z = false;
        if (BubbleDebugConfig.neverShowUserEducation(this.context)) {
            logDebug("Show manage edu: never");
            return false;
        }
        if (bubbleViewProvider != null && BubbleEducationControllerKt.isConversationBubble(bubbleViewProvider) && (!hasSeenManageEducation() || BubbleDebugConfig.forceShowUserEducation(this.context))) {
            z = true;
        }
        logDebug(KeyguardLogger$$ExternalSyntheticOutline0.m("Show manage edu: ", z));
        return z;
    }

    public final boolean shouldShowStackEducation(BubbleViewProvider bubbleViewProvider) {
        boolean z = false;
        if (BubbleDebugConfig.neverShowUserEducation(this.context)) {
            logDebug("Show stack edu: never");
            return false;
        }
        if (bubbleViewProvider != null && BubbleEducationControllerKt.isConversationBubble(bubbleViewProvider) && (!hasSeenStackEducation() || BubbleDebugConfig.forceShowUserEducation(this.context))) {
            z = true;
        }
        logDebug(KeyguardLogger$$ExternalSyntheticOutline0.m("Show stack edu: ", z));
        return z;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
