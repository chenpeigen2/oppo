package com.android.systemui.screenshot;

import android.net.Uri;
import android.os.UserHandle;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotSavedResult {
    public static final Companion Companion = new Companion();
    private static final String SCREENSHOT_SHARE_SUBJECT_TEMPLATE = "Screenshot (%s)";
    public final long imageTime;
    private final String subject;
    private final Uri uri;
    private final UserHandle user;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScreenshotSavedResult(Uri uri, UserHandle userHandle, long j) {
        this.uri = uri;
        this.user = userHandle;
        this.imageTime = j;
        this.subject = String.format(SCREENSHOT_SHARE_SUBJECT_TEMPLATE, Arrays.copyOf(new Object[]{DateFormat.getDateTimeInstance().format(new Date(j))}, 1));
    }

    public final Uri component1() {
        return this.uri;
    }

    public final UserHandle component2() {
        return this.user;
    }

    public final ScreenshotSavedResult copy(Uri uri, UserHandle userHandle, long j) {
        return new ScreenshotSavedResult(uri, userHandle, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenshotSavedResult)) {
            return false;
        }
        ScreenshotSavedResult screenshotSavedResult = (ScreenshotSavedResult) obj;
        return Intrinsics.areEqual(this.uri, screenshotSavedResult.uri) && Intrinsics.areEqual(this.user, screenshotSavedResult.user) && this.imageTime == screenshotSavedResult.imageTime;
    }

    public final long getImageTime() {
        return this.imageTime;
    }

    public final String getSubject() {
        return this.subject;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public final int hashCode() {
        return Long.hashCode(this.imageTime) + ((this.user.hashCode() + (this.uri.hashCode() * 31)) * 31);
    }

    public String toString() {
        Uri uri = this.uri;
        UserHandle userHandle = this.user;
        StringBuilder sb = new StringBuilder("ScreenshotSavedResult(uri=");
        sb.append(uri);
        sb.append(", user=");
        sb.append(userHandle);
        sb.append(", imageTime=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.imageTime, ")", sb);
    }
}
