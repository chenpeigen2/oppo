package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SmartReplyConstants {
    public final boolean mEditChoicesBeforeSending;
    public final int mMaxNumActions;
    public final int mMaxSqueezeRemeasureAttempts;
    public final int mMinNumSystemGeneratedReplies;
    public final long mOnClickInitDelay;

    public SmartReplyConstants(Context context) {
        Resources resources = context.getResources();
        this.mMaxSqueezeRemeasureAttempts = resources.getInteger(R.integer.config_smart_replies_in_notifications_max_squeeze_remeasure_attempts);
        this.mEditChoicesBeforeSending = resources.getBoolean(R.bool.config_smart_replies_in_notifications_edit_choices_before_sending);
        this.mMinNumSystemGeneratedReplies = resources.getInteger(R.integer.config_smart_replies_in_notifications_min_num_system_generated_replies);
        this.mMaxNumActions = resources.getInteger(R.integer.config_smart_replies_in_notifications_max_num_actions);
        this.mOnClickInitDelay = resources.getInteger(R.integer.config_smart_replies_in_notifications_onclick_init_delay);
    }

    public int getMaxNumActions() {
        return this.mMaxNumActions;
    }

    public int getMaxSqueezeRemeasureAttempts() {
        return this.mMaxSqueezeRemeasureAttempts;
    }

    public int getMinNumSystemGeneratedReplies() {
        return this.mMinNumSystemGeneratedReplies;
    }

    public long getOnClickInitDelay() {
        return this.mOnClickInitDelay;
    }

    public boolean getShowInHeadsUp() {
        return true;
    }
}
