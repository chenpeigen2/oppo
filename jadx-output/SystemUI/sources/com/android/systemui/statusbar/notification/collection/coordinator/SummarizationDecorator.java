package com.android.systemui.statusbar.notification.collection.coordinator;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SummarizationDecorator {
    private final Context context;

    public SummarizationDecorator(Context context) {
        this.context = context;
    }

    public final Drawable decorateSummarization(NotificationEntry notificationEntry, Drawable drawable) {
        Drawable drawable2 = this.context.getDrawable(R.drawable.ic_star_half_black_48dp);
        CenterAlignedImageSpan centerAlignedImageSpan = null;
        if (drawable == null) {
            drawable = drawable2 != null ? drawable2.mutate() : null;
        }
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            centerAlignedImageSpan = new CenterAlignedImageSpan(drawable);
        }
        notificationEntry.getSbn().getNotification().extras.putCharSequence("android.summarization", new SpannableStringBuilder().append("  ", centerAlignedImageSpan, 0).append((CharSequence) " ").append((CharSequence) new SpannableString(notificationEntry.getSummarization())));
        return drawable;
    }
}
