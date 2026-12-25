package com.android.systemui.screencapture.common.data.repository;

import android.media.projection.IAppContentProjectionCallback;
import android.media.projection.MediaProjectionAppContent;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RawAppContent {
    private final List<MediaProjectionAppContent> contents;
    private final WeakReference<IAppContentProjectionCallback> projectionCallback;

    public RawAppContent(List<MediaProjectionAppContent> list, WeakReference<IAppContentProjectionCallback> weakReference) {
        this.contents = list;
        this.projectionCallback = weakReference;
    }

    public final List<MediaProjectionAppContent> component1() {
        return this.contents;
    }

    public final WeakReference<IAppContentProjectionCallback> component2() {
        return this.projectionCallback;
    }

    public final RawAppContent copy(List<MediaProjectionAppContent> list, WeakReference<IAppContentProjectionCallback> weakReference) {
        return new RawAppContent(list, weakReference);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RawAppContent)) {
            return false;
        }
        RawAppContent rawAppContent = (RawAppContent) obj;
        return Intrinsics.areEqual(this.contents, rawAppContent.contents) && Intrinsics.areEqual(this.projectionCallback, rawAppContent.projectionCallback);
    }

    public final List<MediaProjectionAppContent> getContents() {
        return this.contents;
    }

    public final WeakReference<IAppContentProjectionCallback> getProjectionCallback() {
        return this.projectionCallback;
    }

    public final int hashCode() {
        return this.projectionCallback.hashCode() + (this.contents.hashCode() * 31);
    }

    public String toString() {
        return "RawAppContent(contents=" + this.contents + ", projectionCallback=" + this.projectionCallback + ")";
    }
}
