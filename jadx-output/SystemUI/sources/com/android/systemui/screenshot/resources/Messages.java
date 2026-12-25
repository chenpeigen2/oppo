package com.android.systemui.screenshot.resources;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class Messages {
    private final Context context;
    private final Lazy savingScreenshotAnnouncement$delegate;
    private final Lazy savingToPrivateProfileAnnouncement$delegate;
    private final Lazy savingToWorkProfileAnnouncement$delegate;

    /* renamed from: $r8$lambda$-bItOGJR5tRru49B8Vy6p8kLxo4, reason: not valid java name */
    public static String m6643$r8$lambda$bItOGJR5tRru49B8Vy6p8kLxo4(Messages messages) throws Resources.NotFoundException {
        String string = messages.context.getResources().getString(R.string.screenshot_saving_private_profile);
        if (string != null) {
            return string;
        }
        Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
        return null;
    }

    public static String $r8$lambda$moBf3hBsH5MJrspr_FevT92zGZQ(Messages messages) throws Resources.NotFoundException {
        String string = messages.context.getResources().getString(R.string.screenshot_saving_work_profile_title);
        if (string != null) {
            return string;
        }
        Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
        return null;
    }

    public static String $r8$lambda$qTtH3cazVND_MXaZ2adMSYAEt0k(Messages messages) throws Resources.NotFoundException {
        String string = messages.context.getResources().getString(R.string.screenshot_saving_title);
        if (string != null) {
            return string;
        }
        Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
        return null;
    }

    public Messages(Context context) {
        this.context = context;
        Messages$$ExternalSyntheticLambda0 messages$$ExternalSyntheticLambda0 = new Messages$$ExternalSyntheticLambda0(0);
        messages$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.savingScreenshotAnnouncement$delegate = LazyKt__LazyJVMKt.lazy(messages$$ExternalSyntheticLambda0);
        Messages$$ExternalSyntheticLambda0 messages$$ExternalSyntheticLambda02 = new Messages$$ExternalSyntheticLambda0(1);
        messages$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.savingToWorkProfileAnnouncement$delegate = LazyKt__LazyJVMKt.lazy(messages$$ExternalSyntheticLambda02);
        Messages$$ExternalSyntheticLambda0 messages$$ExternalSyntheticLambda03 = new Messages$$ExternalSyntheticLambda0(2);
        messages$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.savingToPrivateProfileAnnouncement$delegate = LazyKt__LazyJVMKt.lazy(messages$$ExternalSyntheticLambda03);
    }

    public String getSavingScreenshotAnnouncement() {
        return (String) this.savingScreenshotAnnouncement$delegate.getValue();
    }

    public String getSavingToPrivateProfileAnnouncement() {
        return (String) this.savingToPrivateProfileAnnouncement$delegate.getValue();
    }

    public String getSavingToWorkProfileAnnouncement() {
        return (String) this.savingToWorkProfileAnnouncement$delegate.getValue();
    }
}
